package X;

import kotlin.jvm.functions.Function3;

/* renamed from: X.0wK2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780390wK2 {
    public static float LIZ(float f, float f2) {
        int i;
        double d = f;
        double dPow = Math.pow(Math.abs(Math.cos(d)), 2.0f / f2) * 1.0f;
        double dCos = Math.cos(d);
        if (dCos < 0.0d) {
            i = -1;
        } else if (dCos > 0.0d) {
            i = 1;
        } else {
            i = 0;
        }
        return (float) (dPow * i);
    }

    public static float LIZIZ(float f, float f2, float f3) {
        int i;
        double d = f;
        double dPow = Math.pow(Math.abs(Math.sin(d)), 2.0f / f2) * f3;
        double dSin = Math.sin(d);
        if (dSin < 0.0d) {
            i = -1;
        } else if (dSin > 0.0d) {
            i = 1;
        } else {
            i = 0;
        }
        return (float) (dPow * i);
    }

    public static void LIZJ(float f, float f2, Function3 function3) {
        int iIntValue = 180;
        do {
            float f3 = (float) ((iIntValue / 180.0f) * 3.141592653589793d);
            iIntValue = ((Number) function3.invoke(Integer.valueOf(iIntValue), Float.valueOf(LIZ(f3, f)), Float.valueOf(LIZIZ(f3, f, f2)))).intValue();
        } while (iIntValue <= 270);
    }
}
