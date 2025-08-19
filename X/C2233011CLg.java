package X;

import android.view.ViewPropertyAnimator;

/* renamed from: X.1CLg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2233011CLg {
    public static ViewPropertyAnimator LIZIZ(ViewPropertyAnimator viewPropertyAnimator) {
        return viewPropertyAnimator.withLayer();
    }

    public static ViewPropertyAnimator LIZ(ViewPropertyAnimator viewPropertyAnimator, Runnable runnable) {
        return viewPropertyAnimator.withEndAction(runnable);
    }

    public static ViewPropertyAnimator LIZJ(ViewPropertyAnimator viewPropertyAnimator, Runnable runnable) {
        return viewPropertyAnimator.withStartAction(runnable);
    }
}
