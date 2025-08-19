package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import com.bytedance.android.livesdk.overscroll.OverScrollBounceEffectDecoratorBase;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.1IHW, reason: invalid class name */
/* loaded from: classes49.dex */
public class C1IHW implements InterfaceC2384821IHd, Animator.AnimatorListener, ValueAnimator.AnimatorUpdateListener {
    public DelegateAnimatorListener _d_p;
    public final Interpolator a = new DecelerateInterpolator();
    public final float b = -2.0f;
    public final float c = -4.0f;
    public final C1IHD d;
    public final /* synthetic */ OverScrollBounceEffectDecoratorBase e;

    @Override // X.InterfaceC2384821IHd
    public final boolean LIZ(MotionEvent motionEvent) {
        return true;
    }

    @Override // X.InterfaceC2384821IHd
    public final int LIZIZ() {
        return 3;
    }

    @Override // X.InterfaceC2384821IHd
    public final boolean LJ() {
        return true;
    }

    @Override // X.InterfaceC2384821IHd
    public final boolean LJFF(float f) {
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
        OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase = this.e;
        overScrollBounceEffectDecoratorBase.LJFF(overScrollBounceEffectDecoratorBase.c);
        this.e.n.onBounceBackAnimationEnd();
    }

    public C1IHW(OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase) {
        this.e = overScrollBounceEffectDecoratorBase;
        this.d = overScrollBounceEffectDecoratorBase.LIZJ();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase = this.e;
        overScrollBounceEffectDecoratorBase.n.onOverScrollUpdate(overScrollBounceEffectDecoratorBase, 3, ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2384821IHd
    public final void LIZLLL(InterfaceC2384821IHd interfaceC2384821IHd) {
        ObjectAnimator objectAnimatorLJI;
        ObjectAnimator objectAnimatorLJII;
        OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase = this.e;
        overScrollBounceEffectDecoratorBase.f6884m.onOverScrollStateChange(overScrollBounceEffectDecoratorBase, interfaceC2384821IHd.LIZIZ(), 3);
        OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase2 = this.e;
        if (overScrollBounceEffectDecoratorBase2.j) {
            View view = overScrollBounceEffectDecoratorBase2.b.getView();
            this.d.LIZ(view);
            ObjectAnimator objectAnimatorLJII2 = LJII(view, this.e.a.LIZIZ, 400);
            OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase3 = this.e;
            View view2 = overScrollBounceEffectDecoratorBase3.z;
            if (view2 != null && overScrollBounceEffectDecoratorBase3.a.LIZJ) {
                objectAnimatorLJII = LJII(view2, -view2.getHeight(), 400);
            } else {
                objectAnimatorLJII = null;
            }
            OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase4 = this.e;
            View view3 = overScrollBounceEffectDecoratorBase4.A;
            if (view3 != null && !overScrollBounceEffectDecoratorBase4.a.LIZJ) {
                objectAnimatorLJII = LJII(view3, view.getBottom(), 400);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorLJII2);
            objectAnimatorLJI = animatorSet;
            if (objectAnimatorLJII != null) {
                animatorSet.play(objectAnimatorLJII).with(objectAnimatorLJII2);
                objectAnimatorLJI = animatorSet;
            }
        } else {
            View view4 = overScrollBounceEffectDecoratorBase2.b.getView();
            this.d.LIZ(view4);
            OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase5 = this.e;
            float f = overScrollBounceEffectDecoratorBase5.q;
            float f2 = 0.0f;
            if (f == 0.0f || ((f < 0.0f && overScrollBounceEffectDecoratorBase5.a.LIZJ) || (f > 0.0f && !overScrollBounceEffectDecoratorBase5.a.LIZJ))) {
                objectAnimatorLJI = LJI(this.d.LIZIZ, view4);
            } else {
                float f3 = -f;
                float f4 = f3 / this.b;
                if (f4 >= 0.0f) {
                    f2 = f4;
                }
                float f5 = (f3 * f) / this.c;
                C1IHD c1ihd = this.d;
                float f6 = c1ihd.LIZIZ + f5;
                int i = (int) f2;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view4, c1ihd.LIZ, f6);
                objectAnimatorOfFloat.setDuration(i);
                objectAnimatorOfFloat.setInterpolator(this.a);
                objectAnimatorOfFloat.addUpdateListener(this);
                ObjectAnimator objectAnimatorLJI2 = LJI(f6, view4);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playSequentially(objectAnimatorOfFloat, objectAnimatorLJI2);
                objectAnimatorLJI = animatorSet2;
            }
        }
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorLJI, this);
        objectAnimatorLJI.start();
    }

    public final ObjectAnimator LJI(float f, View view) {
        float fAbs = Math.abs(f);
        C1IHD c1ihd = this.d;
        float f2 = (fAbs / c1ihd.LIZJ) * 800.0f;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, c1ihd.LIZ, this.e.a.LIZIZ);
        objectAnimatorOfFloat.setDuration(Math.max((int) f2, CameraPositionSearchWaitTime.DEFAULT));
        objectAnimatorOfFloat.setInterpolator(this.a);
        objectAnimatorOfFloat.addUpdateListener(this);
        return objectAnimatorOfFloat;
    }

    public final ObjectAnimator LJII(View view, float f, int i) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, this.d.LIZ, f);
        objectAnimatorOfFloat.setDuration(Math.max(400, CameraPositionSearchWaitTime.DEFAULT));
        objectAnimatorOfFloat.setInterpolator(this.a);
        objectAnimatorOfFloat.addUpdateListener(this);
        return objectAnimatorOfFloat;
    }
}
