package X;

import android.graphics.Rect;

/* renamed from: X.0wBQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775050wBQ extends AbstractC1775090wBU {
    @Override // X.AbstractC1775090wBU
    public final Rect LIZIZ(C1775060wBR c1775060wBR, C1775060wBR c1775060wBR2) {
        C1775060wBR c1775060wBRLIZJ = c1775060wBR.LIZJ(c1775060wBR2);
        int i = (c1775060wBRLIZJ.a - c1775060wBR2.a) / 2;
        int i2 = (c1775060wBRLIZJ.b - c1775060wBR2.b) / 2;
        return new Rect(-i, -i2, c1775060wBRLIZJ.a - i, c1775060wBRLIZJ.b - i2);
    }

    @Override // X.AbstractC1775090wBU
    public final float LIZ(C1775060wBR c1775060wBR, C1775060wBR c1775060wBR2) {
        if (c1775060wBR.a > 0 && c1775060wBR.b > 0) {
            C1775060wBR c1775060wBRLIZJ = c1775060wBR.LIZJ(c1775060wBR2);
            float fPow = (c1775060wBRLIZJ.a * 1.0f) / c1775060wBR.a;
            if (fPow > 1.0f) {
                fPow = (float) Math.pow(1.0f / fPow, 1.1d);
            }
            float f = ((c1775060wBR2.a * 1.0f) / c1775060wBRLIZJ.a) * ((c1775060wBR2.b * 1.0f) / c1775060wBRLIZJ.b);
            return fPow * (((1.0f / f) / f) / f);
        }
        return 0.0f;
    }
}
