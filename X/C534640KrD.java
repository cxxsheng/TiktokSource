package X;

/* renamed from: X.0KrD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534640KrD {
    public static final /* synthetic */ int LIZ = 0;

    public static double[] LIZ(double d, double d2) {
        boolean z;
        if (d >= 72.004d && d <= 137.8347d && d2 >= 0.8293d && d2 <= 55.8271d) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new double[]{d, d2};
        }
        double d3 = d - 105.0d;
        double d4 = d2 - 35.0d;
        double d5 = d3 * 2.0d;
        double d6 = d3 * 0.1d;
        double d7 = d6 * d4;
        double dSqrt = (-100.0d) + d5 + (d4 * 3.0d) + (d4 * 0.2d * d4) + d7 + (Math.sqrt(Math.abs(d3)) * 0.2d);
        double d8 = 6.0d * d3 * 3.141592653589793d;
        double d9 = d5 * 3.141592653589793d;
        double d10 = d4 * 3.141592653589793d;
        double dSin = dSqrt + ((((Math.sin(d8) * 20.0d) + (Math.sin(d9) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(d10) * 20.0d) + (Math.sin((d4 / 3.0d) * 3.141592653589793d) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d4 / 12.0d) * 3.141592653589793d) * 160.0d) + (320 * Math.sin(d10 / 30.0d))) * 2.0d) / 3.0d);
        double dSqrt2 = d3 + 300.0d + (d4 * 2.0d) + (d6 * d3) + d7 + (Math.sqrt(Math.abs(d3)) * 0.1d) + ((((Math.sin(d8) * 20.0d) + (Math.sin(d9) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(d3 * 3.141592653589793d) * 20.0d) + (Math.sin((d3 / 3.0d) * 3.141592653589793d) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d3 / 12.0d) * 3.141592653589793d) * 150.0d) + (Math.sin((d3 / 30.0d) * 3.141592653589793d) * 300.0d)) * 2.0d) / 3.0d);
        double d11 = (d2 / 180.0d) * 3.141592653589793d;
        double dSin2 = Math.sin(d11);
        double d12 = 1;
        double d13 = d12 - ((dSin2 * 0.006693421622965943d) * dSin2);
        double dSqrt3 = Math.sqrt(d13);
        return new double[]{d + ((dSqrt2 * 180.0d) / (((6378245.0d / dSqrt3) * Math.cos(d11)) * 3.141592653589793d)), d2 + ((dSin * 180.0d) / ((((d12 - 0.006693421622965943d) * 6378245.0d) / (d13 * dSqrt3)) * 3.141592653589793d))};
    }
}
