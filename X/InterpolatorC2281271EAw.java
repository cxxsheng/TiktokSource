package X;

import android.view.animation.Interpolator;

/* renamed from: X.1EAw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class InterpolatorC2281271EAw implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return 1 - ((float) Math.pow(0.4f, f * 2));
    }
}
