package X;

import Y.AUListenerS189S0100000_1;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.07sO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2041307sO {
    public WeakReference<AnimatorSet> LIZ;
    public WeakReference<AnimatorSet> LIZIZ;

    public final void LIZ() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        WeakReference<AnimatorSet> weakReference = this.LIZ;
        if (weakReference != null && (animatorSet2 = weakReference.get()) != null) {
            animatorSet2.cancel();
        }
        this.LIZ = null;
        WeakReference<AnimatorSet> weakReference2 = this.LIZIZ;
        if (weakReference2 != null && (animatorSet = weakReference2.get()) != null) {
            animatorSet.cancel();
        }
        this.LIZIZ = null;
    }

    public static void LIZIZ(final RemoteImageView remoteImageView, final RemoteImageView remoteImageView2, final ConstraintLayout constraintLayout, final RemoteImageView remoteImageView3) {
        float fDp2px = UnitUtils.dp2px(16);
        if (remoteImageView != null) {
            remoteImageView.setAlpha(0.0f);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fDp2px, 0.0f);
        valueAnimatorOfFloat.setDuration(167L);
        valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.33f, 0.0f, 0.31f, 1.0f));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(remoteImageView, 194));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(100L);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS192S0100000_4(remoteImageView, 193));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.07sR
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation, boolean z) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                UIUtils.setViewVisibility(remoteImageView, 0);
            }
        });
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setDuration(167L);
        valueAnimatorOfFloat3.setStartDelay(50L);
        valueAnimatorOfFloat3.addUpdateListener(new AUListenerS192S0100000_4(remoteImageView2, 192));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat3, new AnimatorListenerAdapter() { // from class: X.07sP
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                UIUtils.setViewVisibility(remoteImageView2, 8);
                View view = remoteImageView2;
                if (view != null) {
                    view.setAlpha(1.0f);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation, boolean z) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                UIUtils.setViewVisibility(remoteImageView2, 0);
            }
        });
        UIUtils.setViewVisibility(constraintLayout, 8);
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat4.setDuration(167L);
        valueAnimatorOfFloat4.setStartDelay(50L);
        valueAnimatorOfFloat4.addUpdateListener(new AUListenerS189S0100000_1((Object) constraintLayout, 314));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat4, new AnimatorListenerAdapter() { // from class: X.03bW
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation, boolean z) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                UIUtils.setViewVisibility(constraintLayout, 0);
            }
        });
        UIUtils.setViewVisibility(remoteImageView3, 8);
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat5.setDuration(83L);
        valueAnimatorOfFloat5.addUpdateListener(new AUListenerS192S0100000_4(remoteImageView3, 191));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat5, new AnimatorListenerAdapter() { // from class: X.07sQ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation, boolean z) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                UIUtils.setViewVisibility(remoteImageView3, 0);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4, valueAnimatorOfFloat5);
        animatorSet.start();
    }
}
