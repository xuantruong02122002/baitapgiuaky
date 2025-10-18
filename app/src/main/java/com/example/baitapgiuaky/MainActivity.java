package com.example.baitapgiuaky;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText txtk, txmk;
    Button btdn;
    private final String CORRECT_tk="admin";
    private final String CORRECT_mk="123";
    @SuppressLint({"WrongViewCast", "MissingInflatedId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        txtk= findViewById(R.id.txtk);
        txmk= findViewById(R.id.txmk);
        btdn= findViewById(R.id.btdn);
        btdn.setOnClickListener(v ->{
            String tk = txtk.getText().toString().trim();
            String mk = txmk.getText().toString().trim();
            if(tk.equals(CORRECT_tk)&& mk.equals(CORRECT_mk)){
                Toast.makeText(MainActivity.this,"Dang nhap thanh cong",Toast.LENGTH_LONG).show();
                Intent intent = new Intent(MainActivity.this, manhinh2.class);
                startActivity(intent);
            }
            else{
                Toast.makeText(MainActivity.this,"Dang nhap that bai",Toast.LENGTH_LONG).show();
            }
        } );
    }
}