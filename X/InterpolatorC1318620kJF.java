package X;

import android.graphics.PointF;
import android.view.animation.Interpolator;

/* renamed from: X.0kJF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class InterpolatorC1318620kJF implements Interpolator {
    public int LIZ;
    public final PointF LIZIZ = new PointF();
    public final PointF LIZJ = new PointF();

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        int i = this.LIZ;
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
            if ((d4 * d2 * 0.0d) + (d4 * d5 * d * this.LIZIZ.x) + (d5 * d2 * d3 * this.LIZJ.x) + (d3 * d * 1.0d) >= f) {
                this.LIZ = i;
                break;
            }
            i++;
        }
        double d6 = f2;
        double d7 = 1 - d6;
        double d8 = d6 * d6;
        double d9 = d7 * d7;
        double d10 = 3;
        double d11 = (d9 * d7 * 0.0d) + (d9 * d10 * d6 * this.LIZIZ.y) + (d10 * d7 * d8 * this.LIZJ.y) + (d8 * d6 * 1.0d);
        if (d11 > 0.999d) {
            this.LIZ = 0;
            d11 = 1.0d;
        }
        return (float) d11;
    }
}
