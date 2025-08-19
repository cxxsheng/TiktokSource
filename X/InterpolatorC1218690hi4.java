package X;

import android.graphics.PointF;
import android.view.animation.Interpolator;

/* renamed from: X.0hi4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class InterpolatorC1218690hi4 implements Interpolator {
    public final PointF LIZ;
    public final PointF LIZIZ;
    public int LIZJ;

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        int i = this.LIZJ;
        float f2 = f;
        while (true) {
            if (i >= 4096) {
                break;
            }
            f2 = (i * 1.0f) / 4096;
            double d = f2;
            double d2 = 1 - d;
            double d3 = d * d;
            double d4 = d2 * d2;
            double d5 = 3;
            if ((d4 * d2 * 0.0d) + (d4 * d5 * d * this.LIZ.x) + (d5 * d2 * d3 * this.LIZIZ.x) + (d3 * d * 1.0d) >= f) {
                this.LIZJ = i;
                break;
            }
            i++;
        }
        double d6 = f2;
        double d7 = 1 - d6;
        double d8 = d6 * d6;
        double d9 = d7 * d7;
        double d10 = 3;
        double d11 = (d9 * d7 * 0.0d) + (d9 * d10 * d6 * this.LIZ.y) + (d10 * d7 * d8 * this.LIZIZ.y) + (d8 * d6 * 1.0d);
        if (d11 > 0.999d) {
            this.LIZJ = 0;
            d11 = 1.0d;
        }
        return (float) d11;
    }

    public InterpolatorC1218690hi4(float f, float f2, float f3, float f4) {
        PointF pointF = new PointF();
        this.LIZ = pointF;
        PointF pointF2 = new PointF();
        this.LIZIZ = pointF2;
        pointF.x = f;
        pointF.y = f2;
        pointF2.x = f3;
        pointF2.y = f4;
    }
}
