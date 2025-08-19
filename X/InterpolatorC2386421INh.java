package X;

import android.view.animation.Interpolator;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1INh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class InterpolatorC2386421INh implements Interpolator {
    public final Interpolator LIZ;
    public final int LIZIZ;
    public final float[] LIZJ;

    public InterpolatorC2386421INh(InterpolatorC836940Wld originalInterpolator) {
        Intrinsics.checkNotNullParameter(originalInterpolator, "originalInterpolator");
        this.LIZ = originalInterpolator;
        this.LIZIZ = 100;
        this.LIZJ = new float[101];
        C1339440kqp.LJ(new ALambdaS883S0100000_52(this, 130));
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        return this.LIZJ[(int) (f * this.LIZIZ)];
    }
}
