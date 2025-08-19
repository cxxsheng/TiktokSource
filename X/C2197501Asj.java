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

/* renamed from: X.1Asj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2197501Asj {
    public final long LIZ = -1;
    public final AnimatorSet LIZIZ = new AnimatorSet();
    public final ArrayList<Animator> LIZJ = new ArrayList<>();
    public Function0<Unit> LIZLLL;
    public Function0<Unit> LJ;

    public final void LIZ(Function1<? super C2199911Awc, Unit> anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        C2199911Awc c2199911Awc = new C2199911Awc();
        anim.invoke(c2199911Awc);
        AnimatorSet animatorSet = c2199911Awc.LIZ;
        animatorSet.setDuration(c2199911Awc.LIZLLL);
        animatorSet.setInterpolator(c2199911Awc.LJ);
        animatorSet.playTogether(c2199911Awc.LIZIZ);
        long j = this.LIZ;
        if (j >= 0) {
            animatorSet.setDuration(j);
        }
        this.LIZJ.add(animatorSet);
    }

    public final void LIZIZ(Function1<? super C2197501Asj, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        final C2197501Asj c2197501Asj = new C2197501Asj();
        init.invoke(c2197501Asj);
        AnimatorSet animatorSet = c2197501Asj.LIZIZ;
        if (animatorSet.getDuration() >= 0) {
            animatorSet.setDuration(c2197501Asj.LIZ);
        }
        if (c2197501Asj.LIZLLL != null || c2197501Asj.LJ != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1ArP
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
        animatorSet.playTogether(c2197501Asj.LIZJ);
        this.LIZJ.add(animatorSet);
    }
}
