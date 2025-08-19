package X;

import android.view.animation.Interpolator;

/* renamed from: X.03m9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class InterpolatorC983403m9 implements Interpolator {
    public static final /* synthetic */ int LIZ = 0;

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return (float) ((Math.pow(2.0d, (-10) * f) * Math.sin(((f - (0.9f / 4)) * 6.283185307179586d) / 0.9f)) + 1);
    }
}
