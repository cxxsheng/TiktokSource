package X;

import android.view.animation.Interpolator;

/* renamed from: X.1EfN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class InterpolatorC2291141EfN implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        float f2 = f - 1.0f;
        return (f2 * f2 * f2 * f2 * f2) + 1.0f;
    }
}
