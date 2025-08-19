package X;

import android.view.animation.AccelerateDecelerateInterpolator;

/* renamed from: X.1EPP, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EPP extends AccelerateDecelerateInterpolator {
    @Override // android.view.animation.AccelerateDecelerateInterpolator, android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return super.getInterpolation(Math.max(0.0f, (f - 0.5f) * 2.0f));
    }
}
