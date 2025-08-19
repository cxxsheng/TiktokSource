package X;

import Y.AUListenerS189S0100000_1;
import Y.AUListenerS232S0100000_50;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1FIV, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FIV {
    public boolean LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public User LJFF;
    public ValueAnimator LJI;
    public ValueAnimator LJII;
    public AnimatorSet LJIIIIZZ;
    public float LJIIIZ;
    public final int LJIIJ;
    public final C1FIW LJIIJJI;

    public final void LIZLLL() {
        LIZIZ(0);
        boolean zLIZJ = LIZJ(this.LJFF);
        this.LIZ = zLIZJ;
        if (!zLIZJ) {
            AnimatorSet animatorSet = this.LJIIIIZZ;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.LJIIIIZZ = null;
            }
            LIZIZ(8);
        }
        if (this.LJI == null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 800);
            valueAnimatorOfInt.setRepeatCount(this.LJIIJ);
            valueAnimatorOfInt.setRepeatMode(1);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS232S0100000_50(this, 0));
            this.LJI = valueAnimatorOfInt;
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.1FIT
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    this.a.LIZIZ.setScaleX(1.0f);
                    this.a.LIZIZ.setScaleY(1.0f);
                    ValueAnimator valueAnimator = this.a.LJII;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
            });
        }
        if (this.LJII == null) {
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, 800);
            valueAnimatorOfInt2.setRepeatCount(this.LJIIJ);
            valueAnimatorOfInt2.setRepeatMode(1);
            valueAnimatorOfInt2.setDuration(800L);
            valueAnimatorOfInt2.addUpdateListener(new AUListenerS189S0100000_1(this, 6));
            this.LJII = valueAnimatorOfInt2;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(800L);
        this.LJIIIIZZ = animatorSet2;
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.1FIU
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ValueAnimator valueAnimator = this.a.LJII;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = this.a.LJI;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                this.a.getClass();
            }
        });
        AnimatorSet animatorSet3 = this.LJIIIIZZ;
        if (animatorSet3 != null) {
            animatorSet3.playTogether(this.LJI, this.LJII);
        }
        AnimatorSet animatorSet4 = this.LJIIIIZZ;
        if (animatorSet4 != null) {
            animatorSet4.start();
        }
    }

    public final void LIZ(User user) {
        this.LJFF = user;
        this.LIZ = LIZJ(user);
        this.LIZIZ.removeOnAttachStateChangeListener(this.LJIIJJI);
        this.LIZIZ.addOnAttachStateChangeListener(this.LJIIJJI);
        if (this.LIZ) {
            LIZLLL();
            return;
        }
        AnimatorSet animatorSet = this.LJIIIIZZ;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.LJIIIIZZ = null;
        }
        LIZIZ(8);
    }

    public final void LIZIZ(int i) {
        if (i == 0) {
            this.LIZLLL.setVisibility(0);
            View view = this.LJ;
            if (view != null) {
                view.setVisibility(0);
            }
            this.LIZIZ.setVisibility(0);
            View view2 = this.LIZIZ;
            View view3 = this.LIZJ;
            if (view2 != view3 && view3 != null) {
                view3.setVisibility(8);
                return;
            }
            return;
        }
        this.LIZLLL.setVisibility(8);
        View view4 = this.LJ;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        View view5 = this.LIZIZ;
        if (view5 != this.LIZJ) {
            view5.setVisibility(8);
        }
        View view6 = this.LIZJ;
        if (view6 == null) {
            return;
        }
        view6.setVisibility(0);
    }

    public final boolean LIZJ(User user) {
        if (!LiveOuterService.LLLLLLIL().isLiveAvailable()) {
            return false;
        }
        if (user == null) {
            return this.LIZ;
        }
        if (!user.isLive() || C10W6.LJIIIZ() || ((user.isSecret() && !C10W6.LJIILIIL(user)) || !C939240aRL.LIZ() || user.isBlock())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1FIW, android.view.View$OnAttachStateChangeListener] */
    public C1FIV(boolean z, SmartAvatarImageView liveAvatarView, SmartAvatarImageView smartAvatarImageView, LiveCircleView avatarCircleView, View view) {
        int i;
        Intrinsics.checkNotNullParameter(liveAvatarView, "liveAvatarView");
        Intrinsics.checkNotNullParameter(avatarCircleView, "avatarCircleView");
        this.LIZ = z;
        this.LIZIZ = liveAvatarView;
        this.LIZJ = smartAvatarImageView;
        this.LIZLLL = avatarCircleView;
        this.LJ = view;
        this.LJIIIZ = 0.05f;
        this.LJIIJ = -1;
        ?? r1 = new View.OnAttachStateChangeListener() { // from class: X.1FIW
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C1FIV c1fiv = this.a;
                if (c1fiv.LIZ) {
                    c1fiv.LIZLLL();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C1FIV c1fiv = this.a;
                AnimatorSet animatorSet = c1fiv.LJIIIIZZ;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    c1fiv.LJIIIIZZ = null;
                }
                c1fiv.LIZIZ(8);
            }
        };
        this.LJIIJJI = r1;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        avatarCircleView.setVisibility(i);
        liveAvatarView.addOnAttachStateChangeListener(r1);
    }
}
