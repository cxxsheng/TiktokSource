package X;

import android.animation.TimeInterpolator;
import android.graphics.PointF;

/* renamed from: X.0WkR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C836200WkR implements TimeInterpolator {
    public final PointF LIZ;
    public final PointF LIZIZ;
    public final C836100WkH LIZJ;

    public C836200WkR() {
        PointF pointF = new PointF(0.15f, 0.0f);
        PointF pointF2 = new PointF(0.85f, 1.0f);
        this.LIZ = new PointF(0.0f, 0.0f);
        this.LIZIZ = new PointF(1.0f, 1.0f);
        this.LIZJ = new C836100WkH(pointF, pointF2);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (Math.abs(f - 0.0f) < 1.0E-6f) {
            return 1.0f;
        }
        if (f < 0.4f) {
            return 1 - (this.LIZJ.evaluate(this.LIZ, this.LIZIZ, f / 0.4f).y * 0.14999998f);
        }
        if (f > 0.6f) {
            return (this.LIZJ.evaluate(this.LIZ, this.LIZIZ, (f - 0.6f) / 0.39999998f).y * 0.14999998f) + 0.85f;
        }
        return 0.85f;
    }
}
