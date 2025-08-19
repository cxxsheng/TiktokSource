package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.overscroll.IOverScrollRefreshListener;
import com.bytedance.android.livesdk.overscroll.OverScrollBounceEffectDecoratorBase;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.1IHY, reason: invalid class name */
/* loaded from: classes49.dex */
public class C1IHY implements InterfaceC2384821IHd, Animator.AnimatorListener, ValueAnimator.AnimatorUpdateListener {
    public DelegateAnimatorListener _d_p;
    public final C1IHD a;
    public final /* synthetic */ OverScrollBounceEffectDecoratorBase b;

    @Override // X.InterfaceC2384821IHd
    public final int LIZIZ() {
        return 4;
    }

    @Override // X.InterfaceC2384821IHd
    public final boolean LJFF(float f) {
        return false;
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

    @Override // X.InterfaceC2384821IHd
    public final boolean LJ() {
        LJII();
        return true;
    }

    public final void LJII() {
        ObjectAnimator objectAnimatorLJI;
        ALogger.i("OverScrollDecor", "onTouchEvent, stop refresh, back to top anim start");
        View view = this.b.b.getView();
        this.a.LIZ(view);
        ObjectAnimator objectAnimatorLJI2 = LJI(view, this.b.a.LIZIZ, 100);
        OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase = this.b;
        View view2 = overScrollBounceEffectDecoratorBase.z;
        if (view2 != null && overScrollBounceEffectDecoratorBase.a.LIZJ) {
            objectAnimatorLJI = LJI(view2, -view2.getHeight(), 100);
        } else {
            objectAnimatorLJI = null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorLJI2);
        if (objectAnimatorLJI != null) {
            animatorSet.play(objectAnimatorLJI).with(objectAnimatorLJI2);
        }
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1IHc
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                ALogger.i("OverScrollDecor", "back to top anim end");
                View view3 = this.a.b.z;
                if (view3 != null && (view3 instanceof C10878047d)) {
                    ((C10878047d) view3).setRefreshing(false);
                }
                OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase2 = this.a.b;
                overScrollBounceEffectDecoratorBase2.LJFF(overScrollBounceEffectDecoratorBase2.c);
            }
        });
        animatorSet.start();
    }

    @Override // X.InterfaceC2384821IHd
    public final boolean LIZ(MotionEvent motionEvent) {
        LJII();
        return true;
    }

    public C1IHY(OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase) {
        this.b = overScrollBounceEffectDecoratorBase;
        this.a = overScrollBounceEffectDecoratorBase.LIZJ();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase = this.b;
        overScrollBounceEffectDecoratorBase.n.onOverScrollUpdate(overScrollBounceEffectDecoratorBase, 4, ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ALogger.i("OverScrollDecor", "back to refresh anim end, start refreshing");
        View view = this.b.z;
        if (view != null && (view instanceof C10878047d)) {
            ((C10878047d) view).setRefreshing(true);
        }
        IOverScrollRefreshListener iOverScrollRefreshListener = this.b.o;
        if (iOverScrollRefreshListener != null) {
            iOverScrollRefreshListener.onRefresh();
        }
    }

    @Override // X.InterfaceC2384821IHd
    public final void LIZLLL(InterfaceC2384821IHd interfaceC2384821IHd) {
        ObjectAnimator objectAnimatorLJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleEntryTransition from state: ");
        sb.append(interfaceC2384821IHd);
        ALogger.i("OverScrollDecor", StringBuilderCache.release(sb));
        OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase = this.b;
        overScrollBounceEffectDecoratorBase.f6884m.onOverScrollStateChange(overScrollBounceEffectDecoratorBase, interfaceC2384821IHd.LIZIZ(), 4);
        View view = this.b.b.getView();
        this.a.LIZ(view);
        float f = OverScrollBounceEffectDecoratorBase.B;
        ObjectAnimator objectAnimatorLJI2 = LJI(view, f, CameraPositionSearchWaitTime.DEFAULT);
        OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase2 = this.b;
        View view2 = overScrollBounceEffectDecoratorBase2.z;
        if (view2 != null && overScrollBounceEffectDecoratorBase2.a.LIZJ) {
            objectAnimatorLJI = LJI(view2, (-view2.getHeight()) + f, CameraPositionSearchWaitTime.DEFAULT);
        } else {
            objectAnimatorLJI = null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorLJI2);
        if (objectAnimatorLJI != null) {
            animatorSet.play(objectAnimatorLJI).with(objectAnimatorLJI2);
        }
        TimonTransmit.android_animation_Animator_addListener(animatorSet, this);
        animatorSet.start();
    }

    public final ObjectAnimator LJI(View view, float f, int i) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, this.a.LIZ, f);
        objectAnimatorOfFloat.setDuration(Math.max(i, CameraPositionSearchWaitTime.DEFAULT));
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.addUpdateListener(this);
        return objectAnimatorOfFloat;
    }
}
