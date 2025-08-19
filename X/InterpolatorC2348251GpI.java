package X;

import android.view.animation.Interpolator;

/* renamed from: X.1GpI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class InterpolatorC2348251GpI implements Interpolator {
    public static final InterpolatorC2348251GpI LIZ = new InterpolatorC2348251GpI();

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        float f2 = f - 1.0f;
        return (f2 * f2 * f2 * f2 * f2) + 1.0f;
    }
}
