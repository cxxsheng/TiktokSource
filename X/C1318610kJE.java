package X;

import android.graphics.PointF;

/* renamed from: X.0kJE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1318610kJE extends InterpolatorC1318620kJF {
    public boolean LIZLLL;

    public C1318610kJE() {
        PointF pointF = this.LIZIZ;
        pointF.x = 0.25f;
        pointF.y = 0.1f;
        PointF pointF2 = this.LIZJ;
        pointF2.x = 0.18f;
        pointF2.y = 1.0f;
    }

    @Override // X.InterpolatorC1318620kJF, android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (this.LIZLLL) {
            return super.getInterpolation(f);
        }
        float f2 = f - 1.0f;
        return (f2 * f2 * f2 * f2 * f2) + 1.0f;
    }
}
