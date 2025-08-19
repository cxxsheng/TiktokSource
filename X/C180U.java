package X;

import Y.AObjectS180S0100000_43;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.view.combo.ComboBottomAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.180U, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C180U extends LiveRecyclableWidget {
    public ComboBottomAnimationView a;
    public int b;
    public C1652010syy c;
    public LottieAnimationView d;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3815;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C1652010syy Ig() {
        if (!isInitialized()) {
            return null;
        }
        if (this.c == null) {
            C1652010syy c1652010syy = new C1652010syy(this.context);
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                viewGroup.addView(c1652010syy, new FrameLayout.LayoutParams(-2, -2));
            }
            ViewGroup viewGroup2 = this.containerView;
            if (viewGroup2 != null) {
                viewGroup2.requestLayout();
            }
            this.c = c1652010syy;
        }
        return this.c;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.c = null;
        this.d = null;
        ComboBottomAnimationView comboBottomAnimationView = this.a;
        if (comboBottomAnimationView != null) {
            Disposable disposable = comboBottomAnimationView.b;
            if (disposable != null) {
                disposable.dispose();
            }
            ViewGroup viewGroup = (ViewGroup) comboBottomAnimationView.LIZ(R.id.d81);
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
            comboBottomAnimationView.c = false;
            comboBottomAnimationView.d = false;
            View viewLIZ = comboBottomAnimationView.LIZ(R.id.d80);
            if (viewLIZ != null) {
                viewLIZ.setVisibility(4);
            }
            View viewLIZ2 = comboBottomAnimationView.LIZ(R.id.d80);
            if (viewLIZ2 != null) {
                viewLIZ2.setTranslationY(0.0f);
            }
        }
    }

    public final LottieAnimationView Jg() {
        if (!isInitialized()) {
            return null;
        }
        if (this.d == null) {
            LottieAnimationView lottieAnimationView = new LottieAnimationView(this.context);
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                viewGroup.addView(lottieAnimationView, new FrameLayout.LayoutParams(C1641050shI.LIZIZ(80), C1641050shI.LIZIZ(BalanceExecutionNormalLow.ID)));
            }
            ViewGroup viewGroup2 = this.containerView;
            if (viewGroup2 != null) {
                viewGroup2.requestLayout();
            }
            this.d = lottieAnimationView;
            lottieAnimationView.setImageAssetsFolder("images");
            LottieAnimationView lottieAnimationView2 = this.d;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setAnimation("ttlive_gift_group_guide.json");
            }
            LottieAnimationView lottieAnimationView3 = this.d;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.setRepeatCount(2);
            }
            LottieAnimationView lottieAnimationView4 = this.d;
            if (lottieAnimationView4 != null) {
                lottieAnimationView4.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.180V
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationCancel(animation);
                        LottieAnimationView lottieAnimationView5 = this.a.d;
                        if (lottieAnimationView5 != null) {
                            lottieAnimationView5.setVisibility(8);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        LottieAnimationView lottieAnimationView5 = this.a.d;
                        if (lottieAnimationView5 != null) {
                            lottieAnimationView5.setVisibility(8);
                        }
                    }
                });
            }
        }
        return this.d;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = (ComboBottomAnimationView) findViewById(R.id.d8z);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C1644670sn8.LIZLLL("GiftDialogViewModel", this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 18), true);
    }

    public final void Kg(int i, int i2) {
        ViewGroup.LayoutParams layoutParams;
        LottieAnimationView lottieAnimationViewJg = Jg();
        if (lottieAnimationViewJg != null) {
            layoutParams = lottieAnimationViewJg.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = i2 - C1641050shI.LIZIZ(60);
            layoutParams2.leftMargin = i;
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.requestLayout();
        }
        LottieAnimationView lottieAnimationViewJg2 = Jg();
        if (lottieAnimationViewJg2 != null) {
            lottieAnimationViewJg2.setVisibility(0);
        }
        LottieAnimationView lottieAnimationViewJg3 = Jg();
        if (lottieAnimationViewJg3 != null) {
            lottieAnimationViewJg3.playAnimation();
        }
    }
}
