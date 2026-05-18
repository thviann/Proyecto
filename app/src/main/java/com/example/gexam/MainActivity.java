package com.example.gexam;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText txtNom;
    EditText txtPass;
    Button btn1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.sesion);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtNom = findViewById(R.id.editTextText);
        txtPass = findViewById(R.id.editTextTextPassword);

        btn1 = findViewById(R.id.button); // Registrarse

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String user = txtNom.getText().toString();
                String pass = txtPass.getText().toString();


                if(user.equals("root") && pass.equals("toor"))
                {
                    Intent i = new Intent(MainActivity.this, MainActivity2.class);
                    startActivity(i);

                    txtNom.setText("");
                    txtPass.setText("");
                }
                else
                {
                    txtNom.setText("");
                    txtPass.setText("");
                    txtNom.requestFocus();

                    android.widget.Toast.makeText(MainActivity.this,
                            "Usuario o contraseña incorrectos",
                            android.widget.Toast.LENGTH_SHORT).show();
                }

            }
        });
    }
}