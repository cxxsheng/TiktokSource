package com.bytedance.android.live.liveinteract.animator;

import X.C086P;
import Y.AUListenerS211S0200000_4;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class AnimatorBuilder {
    public final LiveAnimator LIZ;
    public final View[] LIZIZ;
    public final List<Animator> LIZJ = new ArrayList();

    public LiveAnimator build() {
        return this.LIZ;
    }

    public final LiveAnimator LJ() {
        this.LIZ.start();
        return this.LIZ;
    }

    public final void LIZ() {
        LIZJ("alpha", 0.0f, 0.25f, 0.5f, 0.75f, 1.0f);
    }

    public final void LIZIZ() {
        LIZJ("alpha", 1.0f, 0.75f, 0.5f, 0.25f, 0.0f);
    }

    public AnimatorBuilder onStart(AnimationListener$Start animationListener$Start) {
        this.LIZ.LJII = animationListener$Start;
        return this;
    }

    public AnimatorBuilder repeatCount(int i) {
        this.LIZ.LJ = i;
        return this;
    }

    public AnimatorBuilder repeatMode(int i) {
        this.LIZ.LJFF = i;
        return this;
    }

    public AnimatorBuilder rotation(float... fArr) {
        LIZJ("rotation", fArr);
        return this;
    }

    public AnimatorBuilder startDelay(long j) {
        this.LIZ.LIZJ = j;
        return this;
    }

    public final void LIZLLL(float... fArr) {
        LIZJ("scaleX", fArr);
        LIZJ("scaleY", fArr);
    }

    public final void LJFF(float... fArr) {
        C086P c086p = new C086P() { // from class: X.086Q
        };
        for (View view : this.LIZIZ) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS211S0200000_4(c086p, view, 27));
            ((ArrayList) this.LIZJ).add(valueAnimatorOfFloat);
        }
    }

    public AnimatorBuilder(LiveAnimator liveAnimator, View... viewArr) {
        this.LIZ = liveAnimator;
        this.LIZIZ = viewArr;
    }

    public final void LIZJ(String str, float... fArr) {
        for (View view : this.LIZIZ) {
            ((ArrayList) this.LIZJ).add(ObjectAnimator.ofFloat(view, str, fArr));
        }
    }
}
