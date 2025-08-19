package X;

import android.view.animation.Interpolator;

/* renamed from: X.0lWl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class InterpolatorC1365440lWl implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return f > 0.42857143f ? 1.03f - (((f - 0.42857143f) * 1.03f) / (1 - 0.42857143f)) : 1 + ((f * 0.03f) / 0.42857143f);
    }
}
