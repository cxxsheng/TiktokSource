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

/* renamed from: X.1ESr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2285901ESr {
    public final long LIZ = -1;
    public final AnimatorSet LIZIZ = new AnimatorSet();
    public final ArrayList<Animator> LIZJ = new ArrayList<>();
    public Function0<Unit> LIZLLL;
    public Function0<Unit> LJ;

    public final void LIZ(Function1<? super C959903iM, Unit> anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        C959903iM c959903iM = new C959903iM();
        anim.invoke(c959903iM);
        AnimatorSet animatorSet = c959903iM.LIZ;
        animatorSet.setDuration(c959903iM.LIZLLL);
        animatorSet.setInterpolator(c959903iM.LJ);
        animatorSet.playTogether(c959903iM.LIZIZ);
        long j = this.LIZ;
        if (j >= 0) {
            animatorSet.setDuration(j);
        }
        this.LIZJ.add(animatorSet);
    }

    public final void LIZIZ(Function1<? super C2285901ESr, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        final C2285901ESr c2285901ESr = new C2285901ESr();
        init.invoke(c2285901ESr);
        AnimatorSet animatorSet = c2285901ESr.LIZIZ;
        if (animatorSet.getDuration() >= 0) {
            animatorSet.setDuration(c2285901ESr.LIZ);
        }
        if (c2285901ESr.LIZLLL != null || c2285901ESr.LJ != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1ESp
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> function0 = this.a.LJ;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> function0 = this.a.LIZLLL;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
        }
        animatorSet.playSequentially(c2285901ESr.LIZJ);
        this.LIZJ.add(animatorSet);
    }

    public final void LIZJ(Function1<? super C2285901ESr, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        final C2285901ESr c2285901ESr = new C2285901ESr();
        init.invoke(c2285901ESr);
        AnimatorSet animatorSet = c2285901ESr.LIZIZ;
        if (animatorSet.getDuration() >= 0) {
            animatorSet.setDuration(c2285901ESr.LIZ);
        }
        if (c2285901ESr.LIZLLL != null || c2285901ESr.LJ != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1ESq
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> function0 = this.a.LJ;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> function0 = this.a.LIZLLL;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
        }
        animatorSet.playTogether(c2285901ESr.LIZJ);
        this.LIZJ.add(animatorSet);
    }
}
