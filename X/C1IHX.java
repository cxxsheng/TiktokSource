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
import com.bytedance.android.livesdk.overscroll.IOverScrollLoadMoreListener;
import com.bytedance.android.livesdk.overscroll.OverScrollBounceEffectDecoratorBase;
import com.bytedance.android.livesdk.overscroll.view.OverScrollFooterView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.1IHX, reason: invalid class name */
/* loaded from: classes49.dex */
public class C1IHX implements InterfaceC2384821IHd, Animator.AnimatorListener, ValueAnimator.AnimatorUpdateListener {
    public DelegateAnimatorListener _d_p;
    public final C1IHD a;
    public boolean b;
    public final /* synthetic */ OverScrollBounceEffectDecoratorBase c;

    @Override // X.InterfaceC2384821IHd
    public final int LIZIZ() {
        return 5;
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
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadMoreLoadingState onTouchEvent, stop loadmore, back to bottom anim start offset = ");
        sb.append(this.c.a.LIZIZ);
        ALogger.i("OverScrollDecor", StringBuilderCache.release(sb));
        View view = this.c.b.getView();
        this.a.LIZ(view);
        ObjectAnimator objectAnimatorLJI2 = LJI(view, 0.0f, 100);
        OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase = this.c;
        View view2 = overScrollBounceEffectDecoratorBase.A;
        if (view2 != null && !overScrollBounceEffectDecoratorBase.a.LIZJ) {
            objectAnimatorLJI = LJI(view2, view.getBottom(), 100);
        } else {
            objectAnimatorLJI = null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorLJI2);
        if (objectAnimatorLJI != null) {
            animatorSet.play(objectAnimatorLJI).with(objectAnimatorLJI2);
        }
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1IHb
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                ALogger.i("OverScrollDecor", "LoadMoreLoadingState back to bottom anim end");
                View view3 = this.a.c.A;
                if (view3 != null && (view3 instanceof OverScrollFooterView)) {
                    ((OverScrollFooterView) view3).setLoading(false);
                }
                OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase2 = this.a.c;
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

    public C1IHX(OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase) {
        this.c = overScrollBounceEffectDecoratorBase;
        this.a = overScrollBounceEffectDecoratorBase.LIZJ();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase = this.c;
        overScrollBounceEffectDecoratorBase.n.onOverScrollUpdate(overScrollBounceEffectDecoratorBase, 5, ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ALogger.i("OverScrollDecor", "back to loadmore anim end, start loadmore ");
        View view = this.c.A;
        if (view != null && (view instanceof OverScrollFooterView)) {
            ((OverScrollFooterView) view).setLoading(true);
        }
        OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase = this.c;
        overScrollBounceEffectDecoratorBase.h = overScrollBounceEffectDecoratorBase.g;
        IOverScrollLoadMoreListener iOverScrollLoadMoreListener = overScrollBounceEffectDecoratorBase.p;
        if (iOverScrollLoadMoreListener != null) {
            iOverScrollLoadMoreListener.LIZ(overScrollBounceEffectDecoratorBase.l);
        }
    }

    @Override // X.InterfaceC2384821IHd
    public final void LIZLLL(InterfaceC2384821IHd interfaceC2384821IHd) {
        ObjectAnimator objectAnimatorLJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadMoreLoadingState handleEntryTransition from state: ");
        sb.append(interfaceC2384821IHd);
        sb.append("offset = ");
        sb.append(this.c.a.LIZIZ);
        ALogger.i("OverScrollDecor", StringBuilderCache.release(sb));
        OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase = this.c;
        overScrollBounceEffectDecoratorBase.i = overScrollBounceEffectDecoratorBase.g;
        overScrollBounceEffectDecoratorBase.f6884m.onOverScrollStateChange(overScrollBounceEffectDecoratorBase, interfaceC2384821IHd.LIZIZ(), 5);
        View view = this.c.b.getView();
        this.a.LIZ(view);
        float f = OverScrollBounceEffectDecoratorBase.C;
        ObjectAnimator objectAnimatorLJI2 = LJI(view, -f, 100);
        OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase2 = this.c;
        View view2 = overScrollBounceEffectDecoratorBase2.A;
        if (view2 != null && !overScrollBounceEffectDecoratorBase2.a.LIZJ) {
            objectAnimatorLJI = LJI(view2, view.getBottom() - f, 100);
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
        objectAnimatorOfFloat.setDuration(Math.max(100, CameraPositionSearchWaitTime.DEFAULT));
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.addUpdateListener(this);
        return objectAnimatorOfFloat;
    }
}
