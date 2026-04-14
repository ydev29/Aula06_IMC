// Yuri Gabriel Carajá de Assunção
// Matrícula: 1261944881

import java.util.Scanner;

public class App {

public static double calcularPeso (double calculop, double calculoa){
  return calculop / (calculoa * calculoa);   
 }
 
public static void classificarIMC (double imc) {
    if (imc < 18.5) {
    System.out.println("Diagnóstico com base no IMC: Abaixo do peso normal.");
    } else if (imc >= 18.5 && imc <= 24.9) {
    System.out.println("Diagnóstico com base no IMC: Peso normal.");
    } else if (imc >= 25.0 && imc <= 29.9) {
    System.out.println("Diagnóstico com base no IMC: Sobrepeso.");
    } else if (imc > 30.0) {
    System.out.println("Diagnóstico com base no IMC: Obesidade.");   
        
    }
 }
public static void main(String[] args) throws Exception {
    Scanner scan = new Scanner(System.in);

    System.out.println("Digite seu peso: ");
    double peso = scan.nextDouble();
    System.out.println("Digite sua altura: ");
    double altura = scan.nextDouble();
    double resultadoIMC = calcularPeso(peso, altura);
    classificarIMC(resultadoIMC);
    scan.close();

    }
 }