package X;

import android.animation.TimeInterpolator;
import android.graphics.PointF;

/* renamed from: X.0w8L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1773140w8L implements TimeInterpolator {
    public int LIZ;
    public final PointF LIZIZ = new PointF(0.75f, 0.0f);
    public final PointF LIZJ = new PointF(0.65f, 1.0f);

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        float f2;
        double d = f;
        float f3 = 1.0f;
        if (d > 0.2d) {
            f2 = 1.0f;
        } else {
            f2 = (float) (d / 0.2d);
        }
        int i = this.LIZ;
        float f4 = f2;
        while (true) {
            if (i >= 4096) {
                break;
            }
            f4 = (i * f3) / 4096;
            double d2 = f4;
            double d3 = 1 - d2;
            double d4 = d2 * d2;
            double d5 = d3 * d3;
            double d6 = 3;
            if ((d5 * d3 * 0.0d) + (d5 * d6 * d2 * this.LIZIZ.x) + (d6 * d3 * d4 * this.LIZJ.x) + (d4 * d2 * 1.0d) >= f2) {
                this.LIZ = i;
                break;
            }
            i++;
            f3 = 1.0f;
        }
        double d7 = f4;
        double d8 = 1 - d7;
        double d9 = d7 * d7;
        double d10 = d8 * d8;
        double d11 = 3;
        double d12 = (d10 * d8 * 0.0d) + (d10 * d11 * d7 * this.LIZIZ.y) + (d11 * d8 * d9 * this.LIZJ.y) + (d9 * d7 * 1.0d);
        if (d12 > 0.999d) {
            this.LIZ = 0;
            d12 = 1.0d;
        }
        return (float) d12;
    }
}
