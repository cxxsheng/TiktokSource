package X;

import Y.AObjectS286S0100000_16;
import Y.AUListenerS201S0100000_16;
import Y.AUListenerS216S0200000_16;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0RDH, reason: invalid class name */
/* loaded from: classes9.dex */
public abstract class C0RDH {
    public AnimatorSet LIZ;
    public int LIZIZ;
    public boolean LIZJ = true;
    public final AObjectS286S0100000_16 LIZLLL = new AObjectS286S0100000_16(this, 619);

    public abstract void LIZ(AnimatorSet.Builder builder, List<? extends C0RDL> list);

    public void LJ(int i) {
    }

    public void LJFF() {
    }

    public abstract float LJII(C0RDL c0rdl);

    public abstract void LJIIIIZZ(C0RDL c0rdl, boolean z);

    public abstract void LJIIIZ(C0RDL c0rdl, float f);

    public List<C0RDL> LJI() {
        return new ArrayList();
    }

    public static ValueAnimator LIZJ(List iUpdateViewList) {
        Intrinsics.checkNotNullParameter(iUpdateViewList, "iUpdateViewList");
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        duration.addUpdateListener(new AUListenerS201S0100000_16(iUpdateViewList, 23));
        return duration;
    }

    public static ValueAnimator LIZLLL(List iUpdateViewList) {
        Intrinsics.checkNotNullParameter(iUpdateViewList, "iUpdateViewList");
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(100L);
        duration.addUpdateListener(new AUListenerS201S0100000_16(iUpdateViewList, 24));
        return duration;
    }

    public final AnimatorSet LIZIZ(float f, float f2) {
        final List<C0RDL> listLJI = LJI();
        if (listLJI.isEmpty()) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration(300L);
        duration.addUpdateListener(new AUListenerS216S0200000_16(listLJI, this, 3));
        AnimatorSet.Builder builderPlay = animatorSet.play(duration);
        Intrinsics.checkNotNull(builderPlay);
        LIZ(builderPlay, listLJI);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0RDI
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                List<C0RDL> list = listLJI;
                C0RDH c0rdh = this;
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    c0rdh.LJIIIIZZ((C0RDL) it.next(), false);
                }
                super.onAnimationCancel(animation);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                List<C0RDL> list = listLJI;
                C0RDH c0rdh = this;
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    c0rdh.LJIIIIZZ((C0RDL) it.next(), false);
                }
                super.onAnimationStart(animation);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                C0RDH c0rdh = this;
                if (c0rdh.LIZIZ == 0 && c0rdh.LJII(listLJI.get(0)) == 90.0f) {
                    C0RDH c0rdh2 = this;
                    c0rdh2.LIZ = c0rdh2.LIZIZ(90.0f, 0.0f);
                    AnimatorSet animatorSet2 = this.LIZ;
                    if (animatorSet2 != null) {
                        animatorSet2.start();
                        return;
                    }
                    return;
                }
                C0RDH c0rdh3 = this;
                if (c0rdh3.LIZIZ == 270 && c0rdh3.LJII(listLJI.get(0)) == 0.0f) {
                    C0RDH c0rdh4 = this;
                    c0rdh4.LIZ = c0rdh4.LIZIZ(0.0f, 90.0f);
                    AnimatorSet animatorSet3 = this.LIZ;
                    if (animatorSet3 == null) {
                        return;
                    }
                    animatorSet3.start();
                    return;
                }
                this.LJFF();
                List<C0RDL> list = listLJI;
                C0RDH c0rdh5 = this;
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    c0rdh5.LJIIIIZZ((C0RDL) it.next(), true);
                }
            }
        });
        return animatorSet;
    }
}
