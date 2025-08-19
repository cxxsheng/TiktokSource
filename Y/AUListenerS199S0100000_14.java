package Y;

import X.C0DU9;
import X.C0N2O;
import X.C0N7O;
import X.C0NPH;
import X.C0NZ6;
import X.C0NZX;
import X.C0O5M;
import X.C0OE7;
import X.C0OI2;
import X.C1261570ipE;
import X.C612060Nsn;
import X.C851540XLx;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.window.base.widget.ECWindowOverScrollExpandBehavior;
import com.bytedance.android.livesdk.chatroom.ui.record.LandscapeQuickRecordWindow;
import com.bytedance.android.livesdk.widget.crop.PreviewBoxViewV2;
import com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard;
import com.bytedance.android.shopping.store.aggregate.presenter.ShopAggregatePageProductListPresenter;
import com.bytedance.android.shopping.store.home.presenter.ECShopFloatCartEntryPresenterV2;
import com.bytedance.android.shopping.store.home.presenter.ECShopTopMarqueeUDSlidePresenter;
import com.bytedance.android.shopping.store.home.presenter.white.ECShopTopTabPresenterWhite;
import com.bytedance.android.ui.base.widget.round.RoundFrameLayoutLite;
import com.bytedance.android.ui.base.widget.tablayout.ECTabLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor;
import com.ss.android.ugc.aweme.base.ui.anchor.tools.ToolsDoubleLineAnchor;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.infoSticker.widget.AnimationPathView;
import com.ss.android.ugc.aweme.listen.v2.widget.ReboundChildFrameLayout;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes7.dex */
public class AUListenerS199S0100000_14 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) throws NumberFormatException {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
            case 4:
                onAnimationUpdate$4(this, valueAnimator);
                break;
            case 5:
                onAnimationUpdate$5(this, valueAnimator);
                break;
            case 6:
                onAnimationUpdate$6(this, valueAnimator);
                break;
            case 7:
                onAnimationUpdate$7(this, valueAnimator);
                break;
            case 8:
                onAnimationUpdate$8(this, valueAnimator);
                break;
            case 9:
                onAnimationUpdate$9(this, valueAnimator);
                break;
            case 10:
                onAnimationUpdate$10(this, valueAnimator);
                break;
            case 11:
                onAnimationUpdate$11(this, valueAnimator);
                break;
            case 12:
                onAnimationUpdate$12(this, valueAnimator);
                break;
            case 13:
                onAnimationUpdate$13(this, valueAnimator);
                break;
            case 14:
                onAnimationUpdate$14(this, valueAnimator);
                break;
            case 15:
                onAnimationUpdate$15(this, valueAnimator);
                break;
            case 16:
                onAnimationUpdate$16(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onAnimationUpdate$17(this, valueAnimator);
                break;
            case 18:
                onAnimationUpdate$18(this, valueAnimator);
                break;
            case 19:
                onAnimationUpdate$19(this, valueAnimator);
                break;
            case 20:
                onAnimationUpdate$20(this, valueAnimator);
                break;
            case 21:
                onAnimationUpdate$21(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onAnimationUpdate$22(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onAnimationUpdate$23(this, valueAnimator);
                break;
            case 24:
                onAnimationUpdate$24(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onAnimationUpdate$25(this, valueAnimator);
                break;
            case 26:
                onAnimationUpdate$26(this, valueAnimator);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onAnimationUpdate$27(this, valueAnimator);
                break;
            case 28:
                onAnimationUpdate$28(this, valueAnimator);
                break;
            case 29:
                onAnimationUpdate$29(this, valueAnimator);
                break;
            case 30:
                onAnimationUpdate$30(this, valueAnimator);
                break;
            case 31:
                onAnimationUpdate$31(this, valueAnimator);
                break;
            case 32:
                onAnimationUpdate$32(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onAnimationUpdate$33(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onAnimationUpdate$34(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onAnimationUpdate$35(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onAnimationUpdate$36(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onAnimationUpdate$37(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onAnimationUpdate$38(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onAnimationUpdate$39(this, valueAnimator);
                break;
        }
    }

    public AUListenerS199S0100000_14(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$1(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C612060Nsn c612060Nsn = (C612060Nsn) aUListenerS199S0100000_14.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        c612060Nsn.LIZIZ(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$15(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C0NZ6 c0nz6 = (C0NZ6) aUListenerS199S0100000_14.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        c0nz6.LIZIZ(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$16(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C0NZ6 c0nz6 = (C0NZ6) aUListenerS199S0100000_14.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        c0nz6.LIZIZ(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$17(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C0NZ6 c0nz6 = (C0NZ6) aUListenerS199S0100000_14.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        c0nz6.LIZIZ(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$18(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup viewGroup = ((C0NZX) aUListenerS199S0100000_14.l0).u;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C612060Nsn c612060Nsn = (C612060Nsn) aUListenerS199S0100000_14.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        c612060Nsn.LIZIZ(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$20(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator valueAnimator) {
        ((ECTabLayout) aUListenerS199S0100000_14.l0).scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
    }

    public static final void onAnimationUpdate$23(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup viewGroup = ((ShopFeedsAnchor) aUListenerS199S0100000_14.l0).j;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$24(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = ((C0N7O) aUListenerS199S0100000_14.l0).LIZIZ;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$25(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = ((C0N7O) aUListenerS199S0100000_14.l0).LIZ;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$26(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = ((C0NPH) aUListenerS199S0100000_14.l0).LIZ;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        imageView.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$28(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator valueAnimator) {
        ((ImageView) aUListenerS199S0100000_14.l0).setY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$29(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator valueAnimator) {
        ((ImageView) aUListenerS199S0100000_14.l0).setY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$3(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C612060Nsn c612060Nsn = (C612060Nsn) aUListenerS199S0100000_14.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        c612060Nsn.LIZIZ(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$30(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator valueAnimator) {
        ((ImageView) aUListenerS199S0100000_14.l0).setY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$31(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator valueAnimator) {
        ((ImageView) aUListenerS199S0100000_14.l0).setY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$32(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator valueAnimator) {
        ((ImageView) aUListenerS199S0100000_14.l0).setY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$33(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator valueAnimator) {
        ((ImageView) aUListenerS199S0100000_14.l0).setY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$34(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator valueAnimator) {
        ((ImageView) aUListenerS199S0100000_14.l0).setY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$35(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator valueAnimator) {
        ((ImageView) aUListenerS199S0100000_14.l0).setY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$36(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator valueAnimator) {
        ((ImageView) aUListenerS199S0100000_14.l0).setY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$9(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator valueAnimator) {
        ((PreviewBoxViewV2) aUListenerS199S0100000_14.l0).n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ((PreviewBoxViewV2) aUListenerS199S0100000_14.l0).invalidate();
    }

    public static final void onAnimationUpdate$0(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C0O5M c0o5m = (C0O5M) aUListenerS199S0100000_14.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c0o5m.d = (int) (255 * ((Float) animatedValue).floatValue());
        ((C0O5M) aUListenerS199S0100000_14.l0).invalidate();
    }

    public static final void onAnimationUpdate$10(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator animator) {
        Integer num;
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            ((NativeLiveCard) aUListenerS199S0100000_14.l0).D2().scrollTo(0, num.intValue());
        }
    }

    public static final void onAnimationUpdate$11(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator animator) {
        Float f;
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            ShopAggregatePageProductListPresenter shopAggregatePageProductListPresenter = (ShopAggregatePageProductListPresenter) aUListenerS199S0100000_14.l0;
            float fFloatValue = f.floatValue();
            View view = shopAggregatePageProductListPresenter.c;
            Intrinsics.checkNotNull(view);
            view.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$12(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator valueAnimator) {
        Integer num;
        Object animatedValue = null;
        if (valueAnimator != null) {
            animatedValue = valueAnimator.getAnimatedValue();
        }
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            ECShopTopMarqueeUDSlidePresenter eCShopTopMarqueeUDSlidePresenter = (ECShopTopMarqueeUDSlidePresenter) aUListenerS199S0100000_14.l0;
            int iIntValue = num.intValue();
            View view = eCShopTopMarqueeUDSlidePresenter.r;
            if (view != null) {
                C0DU9.LJ(view, false, 0, iIntValue, 0, 0);
            }
        }
    }

    public static final void onAnimationUpdate$13(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = ((ECShopFloatCartEntryPresenterV2) aUListenerS199S0100000_14.l0).d0().getLayoutParams();
        ECShopFloatCartEntryPresenterV2 eCShopFloatCartEntryPresenterV2 = (ECShopFloatCartEntryPresenterV2) aUListenerS199S0100000_14.l0;
        layoutParams.width = (int) (eCShopFloatCartEntryPresenterV2.s * fFloatValue);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCShopFloatCartEntryPresenterV2.d0(), layoutParams);
        ((ECShopFloatCartEntryPresenterV2) aUListenerS199S0100000_14.l0).d0().setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$14(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = ((ECShopFloatCartEntryPresenterV2) aUListenerS199S0100000_14.l0).d0().getLayoutParams();
        ECShopFloatCartEntryPresenterV2 eCShopFloatCartEntryPresenterV2 = (ECShopFloatCartEntryPresenterV2) aUListenerS199S0100000_14.l0;
        layoutParams.width = (int) (eCShopFloatCartEntryPresenterV2.s * fFloatValue);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCShopFloatCartEntryPresenterV2.d0(), layoutParams);
        ((ECShopFloatCartEntryPresenterV2) aUListenerS199S0100000_14.l0).d0().setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$19(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        RoundFrameLayoutLite roundFrameLayoutLite = ((ECShopTopTabPresenterWhite) aUListenerS199S0100000_14.l0).f7242t;
        if (roundFrameLayoutLite == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
            roundFrameLayoutLite = null;
        }
        roundFrameLayoutLite.setX(fFloatValue);
    }

    public static final void onAnimationUpdate$21(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BaseFeedsAnchor baseFeedsAnchor = (BaseFeedsAnchor) aUListenerS199S0100000_14.l0;
        DmtTextView dmtTextView = baseFeedsAnchor.h;
        if (dmtTextView != null) {
            if (dmtTextView.getVisibility() != 0) {
                dmtTextView.setVisibility(0);
            }
            ViewGroup.LayoutParams layoutParams = dmtTextView.getLayoutParams();
            Context context = baseFeedsAnchor.a.getContext();
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            layoutParams.height = (int) UIUtils.sp2px(context, ((Float) animatedValue).floatValue());
            dmtTextView.requestLayout();
        }
    }

    public static final void onAnimationUpdate$27(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ReboundChildFrameLayout reboundChildFrameLayout = (ReboundChildFrameLayout) aUListenerS199S0100000_14.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        reboundChildFrameLayout.scrollTo(((Integer) animatedValue).intValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY((ReboundChildFrameLayout) aUListenerS199S0100000_14.l0));
    }

    public static final void onAnimationUpdate$37(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AnimationPathView animationPathView = (AnimationPathView) aUListenerS199S0100000_14.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        animationPathView.setValue(((Float) animatedValue).floatValue());
        ((AnimationPathView) aUListenerS199S0100000_14.l0).invalidate();
    }

    public static final void onAnimationUpdate$38(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        FrameLayout frameLayout = ((C0N2O) aUListenerS199S0100000_14.l0).l;
        if (frameLayout == null) {
            return;
        }
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (((C0N2O) aUListenerS199S0100000_14.l0).LJIIIIZZ()) {
            frameLayout.setTranslationY(frameLayout.getMeasuredHeight() * (1 - fFloatValue));
        } else {
            frameLayout.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator animation) {
        Integer num;
        C0OE7 expandController;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            ECWindowOverScrollExpandBehavior eCWindowOverScrollExpandBehavior = (ECWindowOverScrollExpandBehavior) aUListenerS199S0100000_14.l0;
            int iIntValue = num.intValue();
            ECWindowOverScrollExpandBehavior.adjustTarget$default(eCWindowOverScrollExpandBehavior, iIntValue, 0, 2, null);
            C0OE7 expandController2 = eCWindowOverScrollExpandBehavior.getExpandController();
            if (expandController2 != null && expandController2.LIZJ() && (expandController = eCWindowOverScrollExpandBehavior.getExpandController()) != null) {
                expandController.LIZIZ(iIntValue);
            }
        }
    }

    public static final void onAnimationUpdate$39(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ToolsDoubleLineAnchor toolsDoubleLineAnchor = (ToolsDoubleLineAnchor) aUListenerS199S0100000_14.l0;
        DmtTextView dmtTextView = toolsDoubleLineAnchor.h;
        if (dmtTextView != null) {
            if (dmtTextView.getVisibility() != 0) {
                CharSequence text = dmtTextView.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (text.length() > 0) {
                    dmtTextView.setVisibility(0);
                }
            }
            ViewGroup.LayoutParams layoutParams = dmtTextView.getLayoutParams();
            Context context = toolsDoubleLineAnchor.a.getContext();
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            layoutParams.height = (int) UIUtils.sp2px(context, ((Float) animatedValue).floatValue());
            dmtTextView.requestLayout();
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View contentView = ((LandscapeQuickRecordWindow) aUListenerS199S0100000_14.l0).getContentView();
        if (contentView != null) {
            contentView.setAlpha(1 - it.getAnimatedFraction());
        }
        if (it.getAnimatedFraction() == 1.0f) {
            LandscapeQuickRecordWindow landscapeQuickRecordWindow = (LandscapeQuickRecordWindow) aUListenerS199S0100000_14.l0;
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LandscapeQuickRecordWindow.LIZ(landscapeQuickRecordWindow);
                return;
            }
            if (C1261570ipE.LIZIZ()) {
                C851540XLx.LIZ(landscapeQuickRecordWindow);
            }
            LandscapeQuickRecordWindow.LIZ(landscapeQuickRecordWindow);
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator animator) throws NumberFormatException {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(animator, "animator");
        try {
            ViewGroup.LayoutParams layoutParams3 = ((C0OI2) aUListenerS199S0100000_14.l0).a.getLayoutParams();
            Integer numValueOf = Integer.valueOf(animator.getAnimatedValue().toString());
            Intrinsics.checkNotNullExpressionValue(numValueOf, "valueOf(...)");
            int iIntValue = numValueOf.intValue();
            if ((layoutParams3 instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams3) != null) {
                layoutParams2.width = iIntValue;
            }
            if ((layoutParams3 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams3) != null) {
                layoutParams.height = iIntValue;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((C0OI2) aUListenerS199S0100000_14.l0).a, layoutParams3);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pla14.car.w.ExplainProductCardWithBuyButtonView$expandCardViewSize$1", "onAnimationUpdate", "java/lang/NumberFormatException", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            ECExceptionMonitor.ensureNotReachHere(message);
        }
    }

    public static final void onAnimationUpdate$7(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator animator) throws NumberFormatException {
        RelativeLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(animator, "animator");
        try {
            ViewGroup.LayoutParams layoutParams2 = ((C0OI2) aUListenerS199S0100000_14.l0).g.getLayoutParams();
            Integer numValueOf = Integer.valueOf(animator.getAnimatedValue().toString());
            Intrinsics.checkNotNullExpressionValue(numValueOf, "valueOf(...)");
            int iIntValue = numValueOf.intValue();
            if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.width = iIntValue;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((C0OI2) aUListenerS199S0100000_14.l0).g, layoutParams2);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pla14.car.w.ExplainProductCardWithBuyButtonView$expandCardViewSize$2", "onAnimationUpdate", "java/lang/NumberFormatException", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            ECExceptionMonitor.ensureNotReachHere(message);
        }
    }

    public static final void onAnimationUpdate$8(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator animator) throws NumberFormatException {
        RelativeLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(animator, "animator");
        try {
            ViewGroup.LayoutParams layoutParams2 = ((C0OI2) aUListenerS199S0100000_14.l0).g.getLayoutParams();
            Integer numValueOf = Integer.valueOf(animator.getAnimatedValue().toString());
            Intrinsics.checkNotNullExpressionValue(numValueOf, "valueOf(...)");
            int iIntValue = numValueOf.intValue();
            if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.height = iIntValue;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((C0OI2) aUListenerS199S0100000_14.l0).g, layoutParams2);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pla14.car.w.ExplainProductCardWithBuyButtonView$expandCardViewSize$3", "onAnimationUpdate", "java/lang/NumberFormatException", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            ECExceptionMonitor.ensureNotReachHere(message);
        }
    }

    public static final void onAnimationUpdate$22(AUListenerS199S0100000_14 aUListenerS199S0100000_14, ValueAnimator it) {
        FrameLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        LinearLayout.LayoutParams layoutParams3;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue() / 17.0f;
        ViewGroup.LayoutParams layoutParams4 = ((ShopFeedsAnchor) aUListenerS199S0100000_14.l0).c.getLayoutParams();
        if (layoutParams4 instanceof FrameLayout.LayoutParams) {
            layoutParams = (FrameLayout.LayoutParams) layoutParams4;
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4 + (8 * fFloatValue), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((ShopFeedsAnchor) aUListenerS199S0100000_14.l0).c, layoutParams);
        }
        float f = (fFloatValue * 350.0f) / 150.0f;
        float f2 = 1.0f;
        if (f > 1.0f) {
            f = 1.0f;
        }
        ((ShopFeedsAnchor) aUListenerS199S0100000_14.l0).c.setAlpha(1 - f);
        ((ShopFeedsAnchor) aUListenerS199S0100000_14.l0).c.requestLayout();
        if (fFloatValue > 0.5714286f) {
            float f3 = ((fFloatValue - 0.5714286f) * 350.0f) / 150.0f;
            if (f3 < 1.0f) {
                f2 = f3;
            }
        } else {
            f2 = 0.0f;
        }
        RemoteImageView remoteImageView = ((ShopFeedsAnchor) aUListenerS199S0100000_14.l0).p1;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
            remoteImageView.setAlpha(f2);
        }
        ShopFeedsAnchor shopFeedsAnchor = (ShopFeedsAnchor) aUListenerS199S0100000_14.l0;
        ViewGroup viewGroup = shopFeedsAnchor.j;
        if (viewGroup != null) {
            if (viewGroup.getVisibility() != 0) {
                viewGroup.setVisibility(0);
            }
            ViewGroup.LayoutParams layoutParams5 = viewGroup.getLayoutParams();
            Context context = shopFeedsAnchor.a.getContext();
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            layoutParams5.height = (int) UIUtils.sp2px(context, ((Float) animatedValue2).floatValue());
            viewGroup.setAlpha(fFloatValue);
            ViewGroup.LayoutParams layoutParams6 = viewGroup.getLayoutParams();
            if ((layoutParams6 instanceof LinearLayout.LayoutParams) && (layoutParams3 = (LinearLayout.LayoutParams) layoutParams6) != null) {
                layoutParams3.setMargins(0, layoutParams3.topMargin, layoutParams3.rightMargin, layoutParams3.bottomMargin);
            }
            viewGroup.requestLayout();
        }
        ViewGroup viewGroup2 = ((ShopFeedsAnchor) aUListenerS199S0100000_14.l0).b;
        if (viewGroup2 != null) {
            ViewGroup.LayoutParams layoutParams7 = viewGroup2.getLayoutParams();
            if ((layoutParams7 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams7) != null) {
                float f4 = 7 - (2 * fFloatValue);
                layoutParams2.setMargins(layoutParams2.leftMargin, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), layoutParams2.rightMargin, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            viewGroup2.requestLayout();
        }
    }
}
