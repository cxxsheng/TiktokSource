package X;

import android.view.animation.Interpolator;

/* renamed from: X.1GFH, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GFH implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return f > 0.75f ? 1.02f - (((f - 0.75f) * 0.02f) / (1 - 0.75f)) : (f * 1.02f) / 0.75f;
    }
}
