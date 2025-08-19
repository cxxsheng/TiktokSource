package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.1IHM, reason: invalid class name */
/* loaded from: classes49.dex */
public class C1IHM implements C1IHR, Animator.AnimatorListener, ValueAnimator.AnimatorUpdateListener {
    public DelegateAnimatorListener _d_p;
    public final Interpolator a = new DecelerateInterpolator();
    public final float b = -2.0f;
    public final float c = -4.0f;
    public final C1IHL d;
    public final /* synthetic */ C1IHO e;

    @Override // X.C1IHR
    public final boolean LIZ(MotionEvent motionEvent) {
        return true;
    }

    @Override // X.C1IHR
    public final int LIZIZ() {
        return 3;
    }

    @Override // X.C1IHR
    public final boolean LIZLLL() {
        return true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C1IHO c1iho = this.e;
        C1IHP c1ihp = c1iho.c;
        C1IHR c1ihr = c1iho.f;
        c1iho.f = c1ihp;
        c1ihp.LIZJ(c1ihr);
    }

    public C1IHM(C1IHO c1iho) {
        this.e = c1iho;
        this.d = c1iho.LIZIZ();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.e.h.LIZ(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final ObjectAnimator LJ(float f) {
        View view = this.e.b.getView();
        float fAbs = Math.abs(f);
        C1IHL c1ihl = this.d;
        float f2 = (fAbs / c1ihl.LIZJ) * 800.0f;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, c1ihl.LIZ, this.e.a.LIZIZ);
        objectAnimatorOfFloat.setDuration(Math.max((int) f2, CameraPositionSearchWaitTime.DEFAULT));
        objectAnimatorOfFloat.setInterpolator(this.a);
        objectAnimatorOfFloat.addUpdateListener(this);
        return objectAnimatorOfFloat;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF(C1IHR c1ihr) {
        ObjectAnimator objectAnimatorLJ;
        this.e.g.LIZ(c1ihr.LIZIZ(), 3);
        View view = this.e.b.getView();
        this.d.LIZ(view);
        C1IHO c1iho = this.e;
        float f = c1iho.i;
        float f2 = 0.0f;
        if (f == 0.0f || ((f < 0.0f && c1iho.a.LIZJ) || (f > 0.0f && !c1iho.a.LIZJ))) {
            objectAnimatorLJ = LJ(this.d.LIZIZ);
        } else {
            float f3 = -f;
            float f4 = f3 / this.b;
            if (f4 >= 0.0f) {
                f2 = f4;
            }
            float f5 = (f3 * f) / this.c;
            C1IHL c1ihl = this.d;
            float f6 = c1ihl.LIZIZ + f5;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, c1ihl.LIZ, f6);
            objectAnimatorOfFloat.setDuration((int) f2);
            objectAnimatorOfFloat.setInterpolator(this.a);
            objectAnimatorOfFloat.addUpdateListener(this);
            ObjectAnimator objectAnimatorLJ2 = LJ(f6);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorLJ2);
            objectAnimatorLJ = animatorSet;
        }
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorLJ, this);
        objectAnimatorLJ.start();
    }
}
