package X;

import Y.AUListenerS231S0100000_49;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.view.LiveCircleView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.1ELP, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ELP {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public final LiveCircleView LJFF;
    public ValueAnimator LJI;
    public ValueAnimator LJII;
    public AnimatorSet LJIIIIZZ;
    public boolean LJIIIZ;
    public final ViewOnAttachStateChangeListenerC285750B1u LJIIJ;

    public final void LIZ() {
        AnimatorSet animatorSet = this.LJIIIIZZ;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.LIZIZ = false;
            this.LIZ = false;
        }
        ValueAnimator valueAnimator = this.LJII;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public final void LIZLLL() {
        boolean z;
        if (LiveInfraSettingKeys.LIVE_AVATAR_BORDER_ANIM_OPTIMIZE.getValue().booleanValue() && !LIZIZ(this.LIZLLL) && !LIZIZ(this.LJ)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            ALogger.d("AvatarBorderViewController", "isAvatarBorderViewVisible return not");
            return;
        }
        if (this.LJIIIZ) {
            ALogger.d("AvatarBorderViewController", "not to show anim by degrade");
            return;
        }
        if (this.LJI == null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 800);
            this.LJI = valueAnimatorOfInt;
            valueAnimatorOfInt.setRepeatCount(-1);
            this.LJI.setRepeatMode(1);
            this.LJI.addUpdateListener(new AUListenerS231S0100000_49(this, 4));
        }
        if (this.LJII == null) {
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, 800);
            this.LJII = valueAnimatorOfInt2;
            valueAnimatorOfInt2.setRepeatCount(-1);
            this.LJII.setRepeatMode(1);
            this.LJII.setDuration(800L);
            this.LJII.addUpdateListener(new AUListenerS231S0100000_49(this, 5));
            TimonTransmit.android_animation_Animator_addListener(this.LJII, new AnimatorListenerAdapter() { // from class: X.0lHU
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }
            });
        }
        if (this.LJIIIIZZ == null) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.LJIIIIZZ = animatorSet;
            animatorSet.setDuration(800L);
            TimonTransmit.android_animation_Animator_addListener(this.LJIIIIZZ, new AnimatorListenerAdapter() { // from class: X.1ELQ
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    ValueAnimator valueAnimator = this.a.LJII;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator valueAnimator2 = this.a.LJI;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    C1ELP c1elp = this.a;
                    c1elp.LIZIZ = false;
                    c1elp.LIZ = false;
                }
            });
        }
        this.LJIIIIZZ.play(this.LJI);
        this.LIZIZ = true;
        this.LJIIIIZZ.start();
    }

    public static boolean LIZIZ(View view) {
        if (view != null && view.getVisibility() == 0 && view.getParent() != null && (view.getParent() instanceof View) && ((View) view.getParent()).getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void LIZJ(int i) {
        if (i == 0) {
            LiveCircleView liveCircleView = this.LJFF;
            if (liveCircleView != null) {
                liveCircleView.setVisibility(0);
            }
            View view = this.LIZLLL;
            if (view != null) {
                view.setVisibility(0);
                View view2 = this.LJ;
                if (view2 != null && this.LIZLLL != view2) {
                    view2.setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        LiveCircleView liveCircleView2 = this.LJFF;
        if (liveCircleView2 != null) {
            liveCircleView2.setVisibility(8);
        }
        View view3 = this.LIZLLL;
        if (view3 != null && view3 != this.LJ) {
            view3.setVisibility(8);
        }
        View view4 = this.LJ;
        if (view4 == null) {
            return;
        }
        view4.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0B1u, android.view.View$OnAttachStateChangeListener] */
    public C1ELP(SimpleDraweeView simpleDraweeView, LiveCircleView liveCircleView) {
        this.LIZJ = true;
        ?? r1 = new View.OnAttachStateChangeListener() { // from class: X.0B1u
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
                C1ELP c1elp = this.a;
                if (c1elp.LIZJ) {
                    c1elp.LIZJ(0);
                    c1elp.LIZLLL();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                C1ELP c1elp = this.a;
                c1elp.LIZ();
                c1elp.LIZJ(8);
            }
        };
        this.LJIIJ = r1;
        this.LIZLLL = simpleDraweeView;
        this.LJ = simpleDraweeView;
        this.LJFF = liveCircleView;
        liveCircleView.setVisibility(0);
        simpleDraweeView.addOnAttachStateChangeListener(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0B1u, android.view.View$OnAttachStateChangeListener] */
    public C1ELP(View view, LiveCircleView liveCircleView, Boolean bool) {
        int i;
        this.LIZJ = true;
        ?? r1 = new View.OnAttachStateChangeListener() { // from class: X.0B1u
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view2) {
                C1ELP c1elp = this.a;
                if (c1elp.LIZJ) {
                    c1elp.LIZJ(0);
                    c1elp.LIZLLL();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view2) {
                C1ELP c1elp = this.a;
                c1elp.LIZ();
                c1elp.LIZJ(8);
            }
        };
        this.LJIIJ = r1;
        this.LIZJ = bool.booleanValue();
        this.LIZLLL = view;
        this.LJ = view;
        this.LJFF = liveCircleView;
        if (bool.booleanValue()) {
            i = 0;
        } else {
            i = 8;
        }
        liveCircleView.setVisibility(i);
        view.addOnAttachStateChangeListener(r1);
    }
}
