package X;

import android.view.ViewPropertyAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L5a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C541390L5a {
    public static final /* synthetic */ int LIZ = 0;

    public static ViewPropertyAnimator LIZ(C541520L5n view, int i, final Function0 withEndCallback) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(withEndCallback, "withEndCallback");
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                    Intrinsics.checkNotNull(viewPropertyAnimatorAnimate);
                    return viewPropertyAnimatorAnimate;
                }
                view.setVisibility(0);
                ViewPropertyAnimator viewPropertyAnimatorWithEndAction = view.animate().setStartDelay(420L).setDuration(240L).alpha(1.0f).translationY(0.0f).withEndAction(new Runnable() { // from class: X.0Jak
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        withEndCallback.invoke();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorWithEndAction, "withEndAction(...)");
                return viewPropertyAnimatorWithEndAction;
            }
            view.setVisibility(0);
            ViewPropertyAnimator viewPropertyAnimatorWithEndAction2 = view.animate().setStartDelay(330L).setDuration(240L).alpha(1.0f).translationY(0.0f).withEndAction(new Runnable() { // from class: X.0Jaj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    withEndCallback.invoke();
                }
            });
            Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorWithEndAction2, "withEndAction(...)");
            return viewPropertyAnimatorWithEndAction2;
        }
        view.setVisibility(0);
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction3 = view.animate().setStartDelay(240L).setDuration(240L).alpha(1.0f).translationY(0.0f).withEndAction(new Runnable() { // from class: X.0Jai
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                withEndCallback.invoke();
            }
        });
        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorWithEndAction3, "withEndAction(...)");
        return viewPropertyAnimatorWithEndAction3;
    }
}
