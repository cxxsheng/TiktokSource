package X;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.043C, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C043C {
    public static void LIZIZ(View view, List alphaViews) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        Intrinsics.checkNotNullParameter(alphaViews, "alphaViews");
        if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null) {
            viewPropertyAnimatorAnimate.translationY(0.0f);
            viewPropertyAnimatorAnimate.setDuration(300L);
            viewPropertyAnimatorAnimate.setInterpolator(new InterpolatorC699100RNp(0.25f, 0.1f, 0.25f, 1.0f));
            viewPropertyAnimatorAnimate.start();
        }
        Iterator it = alphaViews.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setAlpha(1.0f);
        }
    }

    public static void LIZ(List alphaViews, View view, int i) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        Intrinsics.checkNotNullParameter(alphaViews, "alphaViews");
        if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null) {
            viewPropertyAnimatorAnimate.translationY(i);
            viewPropertyAnimatorAnimate.setDuration(300L);
            viewPropertyAnimatorAnimate.setInterpolator(new InterpolatorC699100RNp(0.25f, 0.1f, 0.25f, 1.0f));
            viewPropertyAnimatorAnimate.start();
        }
        Iterator it = alphaViews.iterator();
        while (it.hasNext()) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = ((View) it.next()).animate();
            viewPropertyAnimatorAnimate2.alpha(0.0f);
            viewPropertyAnimatorAnimate2.setDuration(200L);
            viewPropertyAnimatorAnimate2.start();
        }
    }
}
