package X;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;

/* renamed from: X.1HWf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class InterpolatorC2363261HWf implements Interpolator {
    public Interpolator LIZ = new DecelerateInterpolator();

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        Interpolator interpolator = this.LIZ;
        if (interpolator != null) {
            return interpolator.getInterpolation(f);
        }
        return f;
    }
}
