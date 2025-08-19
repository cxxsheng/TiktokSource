package X;

import android.view.animation.AccelerateDecelerateInterpolator;

/* renamed from: X.1EPQ, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EPQ extends AccelerateDecelerateInterpolator {
    @Override // android.view.animation.AccelerateDecelerateInterpolator, android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return super.getInterpolation(Math.min(1.0f, f * 2.0f));
    }
}
