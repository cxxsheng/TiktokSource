package X;

import Y.AUListenerS216S0100000_32;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0rcT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1599620rcT {
    public static final /* synthetic */ int LIZ = 0;

    public static Animator LIZIZ(C1599590rcQ c1599590rcQ, final C1599740rcf c1599740rcf) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(80L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS216S0100000_32(c1599590rcQ, 17));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0rcX
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC1599780rcj interfaceC1599780rcj = c1599740rcf;
                if (interfaceC1599780rcj != null) {
                    interfaceC1599780rcj.LIZIZ();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC1599780rcj interfaceC1599780rcj = c1599740rcf;
                if (interfaceC1599780rcj != null) {
                    interfaceC1599780rcj.LIZ();
                }
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    @JvmStatic
    public static final Animator LIZ(View view, final InterfaceC1599780rcj interfaceC1599780rcj) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.35f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.35f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0rcZ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC1599780rcj interfaceC1599780rcj2 = interfaceC1599780rcj;
                if (interfaceC1599780rcj2 != null) {
                    interfaceC1599780rcj2.LIZIZ();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC1599780rcj interfaceC1599780rcj2 = interfaceC1599780rcj;
                if (interfaceC1599780rcj2 != null) {
                    interfaceC1599780rcj2.LIZ();
                }
            }
        });
        return animatorSet;
    }
}
