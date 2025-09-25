package com.akinrodoyetomidedaniel.myguessthepic;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class MainActivity extends AppCompatActivity {

    private AppCompatEditText inputName;
    private TextView textResult;
    private AppCompatButton btnGenerate, btnShare, btnCopy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputName = findViewById(R.id.inputName);
        textResult = findViewById(R.id.textResult);
        btnGenerate = findViewById(R.id.btnGenerate);
        btnShare = findViewById(R.id.btnShare);
        btnCopy = findViewById(R.id.btnCopy);

        btnGenerate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = inputName.getText().toString().trim();
                if (TextUtils.isEmpty(name)) {
                    Toast.makeText(MainActivity.this, "Please enter a name or word", Toast.LENGTH_SHORT).show();
                    return;
                }
                Set<String> anagrams = new HashSet<>();
                permute("", name, anagrams);

                // Show only up to 10 anagrams for readability
                ArrayList<String> anagramList = new ArrayList<>(anagrams);
                StringBuilder sb = new StringBuilder();
                int limit = Math.min(10, anagramList.size());
                for (int i = 0; i < limit; i++) {
                    sb.append(anagramList.get(i)).append("\n");
                }
                if (anagramList.size() > 10) sb.append("...and more!");

                textResult.setText(sb.toString().trim());
                btnShare.setVisibility(View.VISIBLE);
                btnCopy.setVisibility(View.VISIBLE);
            }
        });

        // Add share/copy logic as needed
    }

    // Recursive anagram generator
    private void permute(String prefix, String str, Set<String> results) {
        int n = str.length();
        if (n == 0) {
            results.add(prefix);
        } else {
            for (int i = 0; i < n; i++) {
                permute(prefix + str.charAt(i), str.substring(0, i) + str.substring(i + 1, n), results);
            }
        }
    }
}