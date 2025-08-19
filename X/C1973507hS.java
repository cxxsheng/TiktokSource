package X;

import android.view.View;
import android.view.ViewPropertyAnimator;

/* renamed from: X.07hS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1973507hS {
    public static final void LIZ(View view, boolean z) {
        float f;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        float f2 = 1.2f;
        if (z) {
            f = 1.2f;
        } else {
            f = 1.0f;
        }
        ViewPropertyAnimator viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(f);
        if (!z) {
            f2 = 1.0f;
        }
        viewPropertyAnimatorScaleX.scaleY(f2).setDuration(100L).start();
    }
}
