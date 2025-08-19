package com.bytedance.android.live.liveinteract.animator;

import X.C0QBB;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import com.bytedance.android.live.liveinteract.animator.AnimationListener$Start;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public class LiveAnimator {
    public final List<AnimatorBuilder> LIZ = new ArrayList();
    public long LIZIZ = PageSessionHandleDelay.DEFAULT;
    public long LIZJ = 0;
    public Interpolator LIZLLL = null;
    public int LJ = 0;
    public int LJFF = 1;
    public AnimatorSet LJI;
    public AnimationListener$Start LJII;
    public C0QBB LJIIIIZZ;

    public void cancel() {
        AnimatorSet animatorSet = this.LJI;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public void start() {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            arrayList.addAll(((AnimatorBuilder) it.next()).LIZJ);
        }
        Iterator it2 = ((ArrayList) this.LIZ).iterator();
        while (it2.hasNext()) {
            it2.next().getClass();
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Animator animator = (Animator) it3.next();
            if (animator instanceof ValueAnimator) {
                ValueAnimator valueAnimator = (ValueAnimator) animator;
                valueAnimator.setRepeatCount(this.LJ);
                valueAnimator.setRepeatMode(this.LJFF);
            }
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setDuration(this.LIZIZ);
        animatorSet.setStartDelay(this.LIZJ);
        Interpolator interpolator = this.LIZLLL;
        if (interpolator != null) {
            animatorSet.setInterpolator(interpolator);
        }
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0QAy
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                C0QBB c0qbb = this.a.LJIIIIZZ;
                if (c0qbb != null) {
                    c0qbb.onStop();
                }
                this.a.getClass();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator2) {
                AnimationListener$Start animationListener$Start = this.a.LJII;
                if (animationListener$Start != null) {
                    animationListener$Start.onStart();
                }
            }
        });
        this.LJI = animatorSet;
        animatorSet.start();
    }

    public LiveAnimator interpolator(Interpolator interpolator) {
        this.LIZLLL = interpolator;
        return this;
    }

    public static AnimatorBuilder LIZ(View... viewArr) {
        LiveAnimator liveAnimator = new LiveAnimator();
        AnimatorBuilder animatorBuilder = new AnimatorBuilder(liveAnimator, viewArr);
        ((ArrayList) liveAnimator.LIZ).add(animatorBuilder);
        return animatorBuilder;
    }
}
