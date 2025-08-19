package X;

import android.view.animation.Interpolator;

/* renamed from: X.1INV, reason: invalid class name */
/* loaded from: classes49.dex */
public class C1INV {
    public float LIZ;
    public final Interpolator LIZIZ;
    public final long LIZJ;

    public long LIZ() {
        return this.LIZJ;
    }

    public float LIZIZ() {
        return this.LIZ;
    }

    public float LIZJ() {
        Interpolator interpolator = this.LIZIZ;
        if (interpolator != null) {
            return interpolator.getInterpolation(this.LIZ);
        }
        return this.LIZ;
    }

    public void LIZLLL(float f) {
        this.LIZ = f;
    }

    public C1INV(Interpolator interpolator, long j) {
        this.LIZIZ = interpolator;
        this.LIZJ = j;
    }
}
