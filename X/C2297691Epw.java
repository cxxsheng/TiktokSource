package X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.OverScroller;

/* renamed from: X.1Epw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2297691Epw {
    public ValueAnimator LIZ;
    public final OverScroller LIZIZ;

    public C2297691Epw(Context context) {
        this.LIZIZ = new OverScroller(context, new Interpolator() { // from class: X.1Epx
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        });
    }
}
