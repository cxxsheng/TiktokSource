package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0ruI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1610670ruI {
    public final long LIZ = -1;
    public final Animator LIZIZ = new AnimatorSet();
    public final ArrayList<Animator> LIZJ = new ArrayList<>();
    public Function0<Unit> LIZLLL;
    public Function0<Unit> LJ;

    public final void LIZ(Function1<? super C1610650ruG, Unit> anim) {
        AnimatorSet animatorSet;
        Intrinsics.checkNotNullParameter(anim, "anim");
        final C1610650ruG c1610650ruG = new C1610650ruG();
        anim.invoke(c1610650ruG);
        Animator animator = c1610650ruG.LIZ;
        if (c1610650ruG.LJ != null || c1610650ruG.LJFF != null) {
            TimonTransmit.android_animation_Animator_addListener(animator, new AnimatorListenerAdapter() { // from class: X.0ruH
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    c1610650ruG.getClass();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> function0 = c1610650ruG.LJFF;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> function0 = c1610650ruG.LJ;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
        }
        animator.setDuration(c1610650ruG.LIZLLL);
        animator.setInterpolator(c1610650ruG.LJI);
        animator.setStartDelay(0L);
        if ((animator instanceof AnimatorSet) && (animatorSet = (AnimatorSet) animator) != null) {
            animatorSet.playTogether(c1610650ruG.LIZIZ);
        }
        long j = this.LIZ;
        if (j >= 0) {
            animator.setDuration(j);
        }
        this.LIZJ.add(animator);
    }
}
