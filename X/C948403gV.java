package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.03gV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C948403gV {
    public static final void LIZ(final View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() == 0) {
            return;
        }
        if (view.getHeight() == 0 && view.getWidth() == 0) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.03gX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C948403gV.LIZIZ(view);
                }
            });
        } else {
            LIZIZ(view);
        }
    }

    public static final void LIZIZ(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", view.getHeight(), 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.start();
        view.setVisibility(0);
    }

    public static final void LIZJ(final View view, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() != 8 && view.getVisibility() != 4) {
            if (view.getHeight() == 0 && view.getWidth() == 0) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.03gW
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C948403gV.LIZLLL(view, function0);
                    }
                });
            } else {
                LIZLLL(view, function0);
            }
        }
    }

    public static final void LIZLLL(final View view, final Function0<Unit> function0) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", 0.0f, view.getHeight());
        objectAnimatorOfFloat.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03aa
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                view.setVisibility(8);
            }
        });
        objectAnimatorOfFloat.start();
    }
}
