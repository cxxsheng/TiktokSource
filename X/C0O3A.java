package X;

import android.graphics.Color;

/* renamed from: X.0O3A, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O3A {
    public static int LIZ(int i, int i2) {
        float fAlpha = Color.alpha(i) / 255.0f;
        float fAlpha2 = Color.alpha(i2) / 255.0f;
        float f = (fAlpha + fAlpha2) - (fAlpha * fAlpha2);
        float f2 = 1.0f - fAlpha2;
        return Color.argb((int) (f * 255.0f), (int) ((((((Color.red(i) / 255.0f) * fAlpha) * f2) + ((Color.red(i2) / 255.0f) * fAlpha2)) / f) * 255.0f), (int) ((((((Color.green(i) / 255.0f) * fAlpha) * f2) + ((Color.green(i2) / 255.0f) * fAlpha2)) / f) * 255.0f), (int) ((((((Color.blue(i) / 255.0f) * fAlpha) * f2) + ((Color.blue(i2) / 255.0f) * fAlpha2)) / f) * 255.0f));
    }
}
