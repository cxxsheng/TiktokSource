package X;

import Y.AUListenerS199S0100000_14;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.bytedance.android.shopping.store.home.entity.CartCtrlInfo;
import com.bytedance.android.shopping.store.home.entity.ECShopCartInfo;
import com.bytedance.android.shopping.store.home.presenter.AnimationStatus;
import com.bytedance.android.shopping.store.home.presenter.ECShopFloatCartEntryPresenterV2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0NdK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC602470NdK implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ECShopFloatCartEntryPresenterV2 a;
    public final /* synthetic */ ECShopCartInfo b;

    public RunnableC602470NdK(ECShopFloatCartEntryPresenterV2 eCShopFloatCartEntryPresenterV2, ECShopCartInfo eCShopCartInfo) {
        this.a = eCShopFloatCartEntryPresenterV2;
        this.b = eCShopCartInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer latencySeconds;
        final ECShopFloatCartEntryPresenterV2 eCShopFloatCartEntryPresenterV2 = this.a;
        eCShopFloatCartEntryPresenterV2.r = AnimationStatus.RUNNING;
        final CartCtrlInfo cartCtrlInfo = this.b.getCartCtrlInfo();
        View view = eCShopFloatCartEntryPresenterV2.getView();
        Runnable runnable = new Runnable() { // from class: X.0NdL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Integer remainMilliseconds;
                eCShopFloatCartEntryPresenterV2.d0().setVisibility(0);
                eCShopFloatCartEntryPresenterV2.d0().setPivotX(eCShopFloatCartEntryPresenterV2.d0().getWidth());
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(eCShopFloatCartEntryPresenterV2.h);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS199S0100000_14(eCShopFloatCartEntryPresenterV2, 14));
                valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.83f, 0.83f));
                valueAnimatorOfFloat.start();
                View view2 = eCShopFloatCartEntryPresenterV2.getView();
                final ECShopFloatCartEntryPresenterV2 eCShopFloatCartEntryPresenterV22 = eCShopFloatCartEntryPresenterV2;
                Runnable runnable2 = new Runnable() { // from class: X.0NdM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final ECShopFloatCartEntryPresenterV2 eCShopFloatCartEntryPresenterV23 = eCShopFloatCartEntryPresenterV22;
                        eCShopFloatCartEntryPresenterV23.getClass();
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                        valueAnimatorOfFloat2.setDuration(eCShopFloatCartEntryPresenterV23.h);
                        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS199S0100000_14(eCShopFloatCartEntryPresenterV23, 13));
                        valueAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.83f, 0.83f));
                        valueAnimatorOfFloat2.start();
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0NdO
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator p0) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator p0) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator p0) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                                eCShopFloatCartEntryPresenterV23.d0().setVisibility(8);
                                eCShopFloatCartEntryPresenterV23.b0();
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator p0) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                                eCShopFloatCartEntryPresenterV23.d0().setVisibility(8);
                                eCShopFloatCartEntryPresenterV23.b0();
                            }
                        });
                    }
                };
                CartCtrlInfo cartCtrlInfo2 = cartCtrlInfo;
                if (cartCtrlInfo2 != null) {
                    remainMilliseconds = cartCtrlInfo2.getRemainMilliseconds();
                } else {
                    remainMilliseconds = null;
                }
                TimonTransmit.android_view_View_postDelayed(view2, runnable2, C326940Ckz.LIZ(1000L, remainMilliseconds));
                eCShopFloatCartEntryPresenterV2.r = AnimationStatus.FINISHED;
            }
        };
        if (cartCtrlInfo != null) {
            latencySeconds = cartCtrlInfo.getLatencySeconds();
        } else {
            latencySeconds = null;
        }
        TimonTransmit.android_view_View_postDelayed(view, runnable, C326940Ckz.LIZ(1000L, latencySeconds));
    }
}
