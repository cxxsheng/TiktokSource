package X;

import Y.AUListenerS22S0101000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.07o8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2014907o8 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z, final InterfaceC192314105l interfaceC192314105l, boolean z2, int i) {
        ValueAnimator valueAnimatorOfFloat;
        int i2;
        if (z) {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        }
        if (z2) {
            i2 = 300;
        } else {
            i2 = 0;
        }
        valueAnimatorOfFloat.setDuration(i2);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS22S0101000_4(i, interfaceC192314105l, 10));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.07o9
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                InterfaceC192314105l interfaceC192314105l2 = interfaceC192314105l;
                if (interfaceC192314105l2 != null) {
                    interfaceC192314105l2.setRecommendCardAnimationStatus(false);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public final void onAnimationPause(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationPause(animation);
                InterfaceC192314105l interfaceC192314105l2 = interfaceC192314105l;
                if (interfaceC192314105l2 != null) {
                    interfaceC192314105l2.setRecommendCardAnimationStatus(false);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public final void onAnimationResume(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationResume(animation);
                InterfaceC192314105l interfaceC192314105l2 = interfaceC192314105l;
                if (interfaceC192314105l2 != null) {
                    interfaceC192314105l2.setRecommendCardAnimationStatus(true);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                InterfaceC192314105l interfaceC192314105l2 = interfaceC192314105l;
                if (interfaceC192314105l2 != null) {
                    interfaceC192314105l2.setRecommendCardAnimationStatus(true);
                }
            }
        });
        valueAnimatorOfFloat.start();
    }
}
