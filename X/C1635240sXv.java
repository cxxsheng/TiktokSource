package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0sXv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1635240sXv implements InterfaceC1637730sbw {
    @Override // X.InterfaceC1637730sbw
    public final Animator LIZJ(View view, final InterfaceC1635130sXk interfaceC1635130sXk) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat);
        animatorSet.setDuration(250L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0sXw
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                if (interfaceC1635130sXk2 != null) {
                    interfaceC1635130sXk2.LIZIZ();
                }
            }
        });
        return animatorSet;
    }

    @Override // X.InterfaceC1637730sbw
    public final Animator LIZ(View view, final InterfaceC1635130sXk interfaceC1635130sXk) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.35f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.35f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0sXu
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                if (interfaceC1635130sXk2 != null) {
                    interfaceC1635130sXk2.LIZLLL();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                if (interfaceC1635130sXk2 != null) {
                    interfaceC1635130sXk2.LJ();
                }
            }
        });
        return animatorSet;
    }

    @Override // X.InterfaceC1637730sbw
    public final Animator LIZIZ(View view, final InterfaceC1635130sXk interfaceC1635130sXk) {
        float x;
        if (view != null) {
            x = view.getX();
        } else {
            x = 0.0f;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", x, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat);
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(new PathInterpolator(0.32f, 0.94f, 0.6f, 1.0f));
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0sXi
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                if (interfaceC1635130sXk2 != null) {
                    interfaceC1635130sXk2.LIZ();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                if (interfaceC1635130sXk2 != null) {
                    interfaceC1635130sXk2.LIZJ();
                }
            }
        });
        return animatorSet;
    }

    @Override // X.InterfaceC1637730sbw
    public final void LIZLLL(int i, int i2, View view) {
        if (view == null) {
            return;
        }
        view.setX(i);
        view.setY(i2);
    }
}
