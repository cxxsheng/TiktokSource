package X;

import android.graphics.RectF;

/* renamed from: X.1H1G, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H1G {
    public static void LIZ(RectF rectF, C1H1K c1h1k) {
        int iLIZJ = c1h1k.LIZJ();
        int iLIZ = c1h1k.LIZ();
        int i = c1h1k.LJ;
        int i2 = c1h1k.LJFF;
        float f = i;
        rectF.left /= f;
        float f2 = rectF.right / f;
        rectF.right = f2;
        float f3 = i2;
        rectF.top /= f3;
        float f4 = rectF.bottom / f3;
        rectF.bottom = f4;
        float f5 = iLIZJ / f;
        if (f2 > f5) {
            rectF.right = f5;
        }
        float f6 = iLIZ / f3;
        if (f4 > f6) {
            rectF.bottom = f6;
        }
    }
}
