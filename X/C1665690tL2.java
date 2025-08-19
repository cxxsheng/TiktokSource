package X;

import android.graphics.PointF;

/* renamed from: X.0tL2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1665690tL2 extends InterpolatorC1665660tKz {
    public boolean LIZLLL;

    public C1665690tL2() {
        PointF pointF = this.LIZIZ;
        pointF.x = 0.25f;
        pointF.y = 0.1f;
        PointF pointF2 = this.LIZJ;
        pointF2.x = 0.18f;
        pointF2.y = 1.0f;
    }

    @Override // X.InterpolatorC1665660tKz, android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (this.LIZLLL) {
            return super.getInterpolation(f);
        }
        float f2 = f - 1.0f;
        return (f2 * f2 * f2 * f2 * f2) + 1.0f;
    }
}
