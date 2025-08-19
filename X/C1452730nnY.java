package X;

import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.floatwindow.AbsFloatView;
import com.bytedance.android.livesdk.floatwindow.LiveFloatView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0nnY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1452730nnY extends LiveFloatView {
    public final int LJFF;
    public final int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public Animator LJIIIZ;
    public boolean LJIIJ;
    public Boolean LJIIJJI;

    public final void LIZ() {
        if (getX() >= (-this.LJFF) - this.LJII) {
            LIZIZ(this, getX(), (-this.LJFF) - this.LJII, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1452730nnY(Context ctx, View contentView) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        int iLIZJ = C1621630sBy.LIZJ(40.0f);
        this.LJFF = iLIZJ;
        this.LJI = iLIZJ;
        this.LJIIIIZZ = UtilityKotlinExtentionsKt.LJIIJ(2);
        contentView(contentView);
        size(iLIZJ, iLIZJ);
        gravity(8388659, -iLIZJ, iLIZJ);
        setFlag(C1458730nxE.LIZIZ());
        setTitle(C1458730nxE.LIZJ());
        init();
    }

    public final void LIZIZ(AbsFloatView absFloatView, int i, int i2, boolean z) {
        ValueAnimator valueAnimatorOfFloat;
        if (this.LJIIJ) {
            if (Intrinsics.areEqual(this.LJIIJJI, Boolean.valueOf(z))) {
                return;
            }
            Animator animator = this.LJIIIZ;
            if (animator != null) {
                animator.cancel();
            }
        }
        this.LJIIJJI = Boolean.valueOf(z);
        ValueAnimator valueAnimatorOfInt = ObjectAnimator.ofInt(i, i2);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new AUListenerS213S0100000_29(absFloatView, 3));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0nnZ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJIIJ = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJIIJ = true;
            }
        });
        if (z) {
            valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
        } else {
            valueAnimatorOfFloat = ObjectAnimator.ofFloat(1.0f, 0.0f);
        }
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(absFloatView, 4));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(200L);
        animatorSet.playTogether(valueAnimatorOfInt, valueAnimatorOfFloat);
        animatorSet.start();
        this.LJIIIZ = animatorSet;
    }
}
