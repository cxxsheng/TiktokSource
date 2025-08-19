package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1942, reason: invalid class name */
/* loaded from: classes40.dex */
public class AnonymousClass1942 extends AnonymousClass1941 {
    public Animator LIZJ;

    @Override // X.AnonymousClass1941
    public void LIZJ() {
        Animator animator = this.LIZJ;
        if (animator != null) {
            animator.pause();
        }
    }

    @Override // X.AnonymousClass1941
    public void LJ() {
        Animator animator = this.LIZJ;
        if (animator != null) {
            animator.resume();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass1942(C215201193s stateContext) {
        super(stateContext);
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
    }

    public final void LJFF(Animator animator) {
        this.LIZJ = animator;
        if (animator != null) {
            TimonTransmit.android_animation_Animator_addListener(animator, new AnimatorListenerAdapter() { // from class: X.1945
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LIZ.LIZLLL(1);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C215201193s c215201193s = this.a.LIZ;
                    if (c215201193s.LJIILLIIL) {
                        c215201193s.LJ();
                    } else {
                        c215201193s.LIZLLL(0);
                    }
                }
            });
        }
    }
}
