package X;

import Y.AUListenerS210S0100000_25;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0fa0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1136810fa0 extends AbstractC1130440fPj implements InterfaceC1132160fSV {
    public RemoteImageView c;
    public View d;
    public Animator e;

    @Override // X.AbstractC1130440fPj
    public final View LIZLLL(ViewGroup parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.c = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.pw2);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.pyl);
        return null;
    }

    @Override // X.InterfaceC1132160fSV
    public final void LLILII(Function0 function0) {
        RemoteImageView remoteImageView = this.c;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(8);
        }
        View view = this.d;
        if (view != null) {
            view.setVisibility(0);
        }
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1136810fa0(ViewGroup container, C1126410fJE bCtx) {
        super(container, bCtx);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(bCtx, "bCtx");
    }

    @Override // X.InterfaceC1132160fSV
    public final void LLLL(final Function0 function0, boolean z) {
        RemoteImageView remoteImageView;
        if (!z || ((remoteImageView = this.c) != null && remoteImageView.getVisibility() == 0)) {
            RemoteImageView remoteImageView2 = this.c;
            if (remoteImageView2 != null) {
                remoteImageView2.setVisibility(0);
            }
            View view = this.d;
            if (view != null) {
                view.setVisibility(8);
            }
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        Animator animator = this.e;
        if (animator != null) {
            animator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(167L);
        valueAnimatorOfFloat.setStartDelay(0L);
        valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.83f, 0.83f));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS210S0100000_25(this, 26));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0fa3
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view2 = this.a.d;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view2 = this.a.d;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                View view3 = this.a.d;
                if (view3 != null) {
                    view3.setScaleX(1.0f);
                }
                View view4 = this.a.d;
                if (view4 != null) {
                    view4.setScaleY(1.0f);
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.05f);
        valueAnimatorOfFloat2.setDuration(167L);
        valueAnimatorOfFloat2.setStartDelay(167L);
        valueAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.83f, 1.0f));
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS210S0100000_25(this, 24));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0fa2
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                RemoteImageView remoteImageView3 = this.a.c;
                if (remoteImageView3 != null) {
                    remoteImageView3.setVisibility(0);
                }
                RemoteImageView remoteImageView4 = this.a.c;
                if (remoteImageView4 != null) {
                    remoteImageView4.setScaleX(0.0f);
                }
                RemoteImageView remoteImageView5 = this.a.c;
                if (remoteImageView5 != null) {
                    remoteImageView5.setScaleY(0.0f);
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.05f, 1.0f);
        valueAnimatorOfFloat3.setDuration(167L);
        valueAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.25f, 0.0f, 0.59f, 1.0f));
        valueAnimatorOfFloat3.addUpdateListener(new AUListenerS210S0100000_25(this, 25));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorOfFloat2, valueAnimatorOfFloat3);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(valueAnimatorOfFloat, animatorSet);
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0fa1
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                RemoteImageView remoteImageView3 = this.a.c;
                if (remoteImageView3 != null) {
                    remoteImageView3.setVisibility(0);
                }
                RemoteImageView remoteImageView4 = this.a.c;
                if (remoteImageView4 != null) {
                    remoteImageView4.setScaleX(1.0f);
                }
                RemoteImageView remoteImageView5 = this.a.c;
                if (remoteImageView5 != null) {
                    remoteImageView5.setScaleY(1.0f);
                }
                View view2 = this.a.d;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                View view3 = this.a.d;
                if (view3 != null) {
                    view3.setScaleX(1.0f);
                }
                View view4 = this.a.d;
                if (view4 != null) {
                    view4.setScaleY(1.0f);
                }
                this.a.e = null;
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        animatorSet2.start();
        this.e = animatorSet2;
    }
}
