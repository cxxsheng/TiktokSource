package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import com.bytedance.android.livesdk.gamesticker.t01.anim.TaskState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1HPB, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HPB extends C1HP8 {
    public final Function0<Unit> LIZLLL;
    public ValueAnimator LJ;

    @Override // X.C1HP8
    public final String LIZLLL() {
        return "HideContainerTask";
    }

    @Override // X.C1HP8
    public final void LIZ() {
        ValueAnimator valueAnimator = this.LJ;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.LJ = null;
    }

    @Override // X.C1HP8
    public final void LIZJ() {
        LIZIZ(TaskState.START);
        final C1HPF c1hpf = this.LIZJ;
        if (c1hpf != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c1hpf.o1(), "translationY", 0.0f, -c1hpf.getHeight());
            this.LJ = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(500L);
            }
            ValueAnimator valueAnimator = this.LJ;
            if (valueAnimator != null) {
                TimonTransmit.android_animation_Animator_addListener(valueAnimator, new AnimatorListenerAdapter() { // from class: X.1HPC
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.LIZIZ(TaskState.END);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.LIZIZ(TaskState.END);
                        c1hpf.o1().setVisibility(8);
                        this.a.LIZLLL.invoke();
                    }
                });
            }
            ValueAnimator valueAnimator2 = this.LJ;
            if (valueAnimator2 != null) {
                valueAnimator2.start();
            }
        }
        if (this.LIZJ == null) {
            LIZIZ(TaskState.END);
        }
    }

    public C1HPB(Function0<Unit> onGone) {
        Intrinsics.checkNotNullParameter(onGone, "onGone");
        this.LIZLLL = onGone;
    }
}
