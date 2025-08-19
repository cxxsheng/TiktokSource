package X;

import android.graphics.Rect;

/* renamed from: X.0wBS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775070wBS extends AbstractC1775090wBU {
    @Override // X.AbstractC1775090wBU
    public final Rect LIZIZ(C1775060wBR c1775060wBR, C1775060wBR c1775060wBR2) {
        C1775060wBR c1775060wBRLIZIZ = c1775060wBR.LIZIZ(c1775060wBR2);
        int i = (c1775060wBRLIZIZ.a - c1775060wBR2.a) / 2;
        int i2 = (c1775060wBRLIZIZ.b - c1775060wBR2.b) / 2;
        return new Rect(-i, -i2, c1775060wBRLIZIZ.a - i, c1775060wBRLIZIZ.b - i2);
    }

    @Override // X.AbstractC1775090wBU
    public final float LIZ(C1775060wBR c1775060wBR, C1775060wBR c1775060wBR2) {
        if (c1775060wBR.a > 0 && c1775060wBR.b > 0) {
            C1775060wBR c1775060wBRLIZIZ = c1775060wBR.LIZIZ(c1775060wBR2);
            float fPow = (c1775060wBRLIZIZ.a * 1.0f) / c1775060wBR.a;
            if (fPow > 1.0f) {
                fPow = (float) Math.pow(1.0f / fPow, 1.1d);
            }
            float f = ((c1775060wBRLIZIZ.a * 1.0f) / c1775060wBR2.a) + ((c1775060wBRLIZIZ.b * 1.0f) / c1775060wBR2.b);
            return fPow * ((1.0f / f) / f);
        }
        return 0.0f;
    }
}
