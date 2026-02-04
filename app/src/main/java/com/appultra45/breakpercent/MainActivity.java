package com.appultra45.breakpercent;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextBreakTime, editTextTotalTime;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textBreakPercentResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextBreakTime = findViewById(R.id.editTextBreakTime);
        editTextTotalTime = findViewById(R.id.editTextTotalTime);
        btnCalculate = findViewById(R.id.btnCalculateBreakPercent);
        btnCopy = findViewById(R.id.btnCopyBreakPercent);
        btnShare = findViewById(R.id.btnShareBreakPercent);
        btnReset = findViewById(R.id.btnResetBreakPercent);
        resultCard = findViewById(R.id.resultCardBreakPercent);
        textBreakPercentResult = findViewById(R.id.textBreakPercentResult);

        resultCard.setVisibility(View.VISIBLE);
        textBreakPercentResult.setText("Break percent will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateBreakPercent();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateBreakPercent() {
        String breakStr = editTextBreakTime.getText().toString().trim();
        String totalStr = editTextTotalTime.getText().toString().trim();

        if (breakStr.isEmpty() || totalStr.isEmpty()) {
            Toast.makeText(this, "Enter both break time and total time.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double breakTime = Double.parseDouble(breakStr);
            double totalTime = Double.parseDouble(totalStr);

            if (breakTime < 0 || totalTime <= 0) {
                resultText = "Break and total time must be positive.";
            } else {
                double percent = (breakTime / totalTime) * 100.0;
                resultText = "Break Percent: " + String.format("%.2f", percent) + "%";
            }
            textBreakPercentResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textBreakPercentResult.setText("Break percent will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("BreakPercent Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextBreakTime.setText("");
        editTextTotalTime.setText("");
        resultText = "";
        textBreakPercentResult.setText("Break percent will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}