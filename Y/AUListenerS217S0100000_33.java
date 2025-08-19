package Y;

import X.C1044620dBJ;
import X.C1659250tAe;
import X.C1659340tAn;
import X.C1667360tNj;
import X.C1674960tZz;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.horizon.view.HorizonViewPager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.flow.SystemBgToColorPresenter;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ui.DynamicArcRectangleDrawable;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.CompinedCleanModeAnimImpl;
import com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledFrameLayout;
import com.ss.android.ugc.aweme.floatwindow.FloatWinMgr;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.cover.CoverVisibleOptPresenter;
import com.ss.android.ugc.aweme.o.pip.floatwindow.OFloatWindow;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.FeedAds2BtnPaymentBottomActionPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class AUListenerS217S0100000_33 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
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
        }
    }

    public AUListenerS217S0100000_33(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$16(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        VisibilityControlledFrameLayout visibilityControlledFrameLayout = (VisibilityControlledFrameLayout) aUListenerS217S0100000_33.l0;
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        visibilityControlledFrameLayout.LIZJ(fFloatValue, true);
    }

    public static final void onAnimationUpdate$17(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator animation) {
        Integer num;
        Intrinsics.checkNotNullParameter(animation, "animation");
        FloatWinMgr floatWinMgr = (FloatWinMgr) aUListenerS217S0100000_33.l0;
        Object animatedValue = animation.getAnimatedValue();
        if (animatedValue instanceof Integer) {
            num = (Integer) animatedValue;
        } else {
            num = null;
        }
        floatWinMgr.LJIIIZ(num, null);
    }

    public static final void onAnimationUpdate$18(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator animation) {
        Integer num;
        Intrinsics.checkNotNullParameter(animation, "animation");
        FloatWinMgr floatWinMgr = (FloatWinMgr) aUListenerS217S0100000_33.l0;
        Object animatedValue = animation.getAnimatedValue();
        if (animatedValue instanceof Integer) {
            num = (Integer) animatedValue;
        } else {
            num = null;
        }
        floatWinMgr.LJIIIZ(null, num);
    }

    public static final void onAnimationUpdate$20(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator animation) {
        Integer num;
        Intrinsics.checkNotNullParameter(animation, "animation");
        OFloatWindow oFloatWindow = (OFloatWindow) aUListenerS217S0100000_33.l0;
        Object animatedValue = animation.getAnimatedValue();
        if (animatedValue instanceof Integer) {
            num = (Integer) animatedValue;
        } else {
            num = null;
        }
        oFloatWindow.LJFF(num, null);
    }

    public static final void onAnimationUpdate$21(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator animation) {
        Integer num;
        Intrinsics.checkNotNullParameter(animation, "animation");
        OFloatWindow oFloatWindow = (OFloatWindow) aUListenerS217S0100000_33.l0;
        Object animatedValue = animation.getAnimatedValue();
        if (animatedValue instanceof Integer) {
            num = (Integer) animatedValue;
        } else {
            num = null;
        }
        oFloatWindow.LJFF(null, num);
    }

    public static final void onAnimationUpdate$22(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FeedAds2BtnPaymentBottomActionPresenter feedAds2BtnPaymentBottomActionPresenter = (FeedAds2BtnPaymentBottomActionPresenter) aUListenerS217S0100000_33.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        feedAds2BtnPaymentBottomActionPresenter.LJJJLL(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$5(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((SystemBgToColorPresenter) aUListenerS217S0100000_33.l0).a.setBackgroundColor(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$6(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((SystemBgToColorPresenter) aUListenerS217S0100000_33.l0).a.setBackgroundColor(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$7(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((SystemBgToColorPresenter) aUListenerS217S0100000_33.l0).a.setBackgroundColor(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$0(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1659340tAn c1659340tAn = (C1659340tAn) aUListenerS217S0100000_33.l0;
        View view = c1659340tAn.B;
        Context context = c1659340tAn.getContext();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        C1044620dBJ.LJJJZ(view, (int) UIUtils.dip2Px(context, ((Float) animatedValue).floatValue()));
    }

    public static final void onAnimationUpdate$1(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1659340tAn c1659340tAn = (C1659340tAn) aUListenerS217S0100000_33.l0;
        View view = c1659340tAn.D;
        Context context = c1659340tAn.getContext();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        C1044620dBJ.LJJJZ(view, (int) UIUtils.dip2Px(context, ((Float) animatedValue).floatValue()));
    }

    public static final void onAnimationUpdate$10(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1659250tAe c1659250tAe = (C1659250tAe) aUListenerS217S0100000_33.l0;
        View view = c1659250tAe.v;
        Context context = c1659250tAe.getContext();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        C1044620dBJ.LJJJZ(view, (int) UIUtils.dip2Px(context, ((Float) animatedValue).floatValue()));
    }

    public static final void onAnimationUpdate$11(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1659250tAe c1659250tAe = (C1659250tAe) aUListenerS217S0100000_33.l0;
        View view = c1659250tAe.x;
        Context context = c1659250tAe.getContext();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        C1044620dBJ.LJJJZ(view, (int) UIUtils.dip2Px(context, ((Float) animatedValue).floatValue()));
    }

    public static final void onAnimationUpdate$12(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        DynamicArcRectangleDrawable dynamicArcRectangleDrawable = (DynamicArcRectangleDrawable) aUListenerS217S0100000_33.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        dynamicArcRectangleDrawable.LIZJ = ((Float) animatedValue).floatValue();
        ((DynamicArcRectangleDrawable) aUListenerS217S0100000_33.l0).LIZ();
        ((DynamicArcRectangleDrawable) aUListenerS217S0100000_33.l0).invalidateSelf();
    }

    public static final void onAnimationUpdate$13(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((CompinedCleanModeAnimImpl) aUListenerS217S0100000_33.l0).LJIILIIL) {
            return;
        }
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((CompinedCleanModeAnimImpl) aUListenerS217S0100000_33.l0).LJFF(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$14(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((CompinedCleanModeAnimImpl) aUListenerS217S0100000_33.l0).LJIIJJI) {
            return;
        }
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((CompinedCleanModeAnimImpl) aUListenerS217S0100000_33.l0).LJFF(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$15(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        VisibilityControlledFrameLayout visibilityControlledFrameLayout = (VisibilityControlledFrameLayout) aUListenerS217S0100000_33.l0;
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        visibilityControlledFrameLayout.LIZJ(fFloatValue, true);
    }

    public static final void onAnimationUpdate$19(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View rootView = ((CoverVisibleOptPresenter) aUListenerS217S0100000_33.l0).getRootView();
        if (rootView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            rootView.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1659340tAn c1659340tAn = (C1659340tAn) aUListenerS217S0100000_33.l0;
        View view = c1659340tAn.x;
        Context context = c1659340tAn.getContext();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        C1044620dBJ.LJJJZ(view, (int) UIUtils.dip2Px(context, ((Float) animatedValue).floatValue()));
    }

    public static final void onAnimationUpdate$23(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1674960tZz c1674960tZz = (C1674960tZz) aUListenerS217S0100000_33.l0;
        View view = c1674960tZz.s;
        Context context = c1674960tZz.getContext();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ViewExtensionKt.LJIIIIZZ(view, (int) UIUtils.dip2Px(context, ((Float) animatedValue).floatValue()));
    }

    public static final void onAnimationUpdate$24(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1674960tZz c1674960tZz = (C1674960tZz) aUListenerS217S0100000_33.l0;
        View view = c1674960tZz.u;
        Context context = c1674960tZz.getContext();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ViewExtensionKt.LJIIIIZZ(view, (int) UIUtils.dip2Px(context, ((Float) animatedValue).floatValue()));
    }

    public static final void onAnimationUpdate$25(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1674960tZz c1674960tZz = (C1674960tZz) aUListenerS217S0100000_33.l0;
        View view = c1674960tZz.o;
        Context context = c1674960tZz.getContext();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ViewExtensionKt.LJIIIIZZ(view, (int) UIUtils.dip2Px(context, ((Float) animatedValue).floatValue()));
    }

    public static final void onAnimationUpdate$26(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1674960tZz c1674960tZz = (C1674960tZz) aUListenerS217S0100000_33.l0;
        View view = c1674960tZz.q;
        Context context = c1674960tZz.getContext();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ViewExtensionKt.LJIIIIZZ(view, (int) UIUtils.dip2Px(context, ((Float) animatedValue).floatValue()));
    }

    public static final void onAnimationUpdate$3(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1659340tAn c1659340tAn = (C1659340tAn) aUListenerS217S0100000_33.l0;
        View view = c1659340tAn.z;
        Context context = c1659340tAn.getContext();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        C1044620dBJ.LJJJZ(view, (int) UIUtils.dip2Px(context, ((Float) animatedValue).floatValue()));
    }

    public static final void onAnimationUpdate$4(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        View viewLIZ = C1667360tNj.LIZ((HorizonViewPager) aUListenerS217S0100000_33.l0);
        if (viewLIZ != null) {
            viewLIZ.setBackgroundColor(iIntValue);
        }
    }

    public static final void onAnimationUpdate$8(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1659250tAe c1659250tAe = (C1659250tAe) aUListenerS217S0100000_33.l0;
        View view = c1659250tAe.z;
        Context context = c1659250tAe.getContext();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        C1044620dBJ.LJJJZ(view, (int) UIUtils.dip2Px(context, ((Float) animatedValue).floatValue()));
    }

    public static final void onAnimationUpdate$9(AUListenerS217S0100000_33 aUListenerS217S0100000_33, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1659250tAe c1659250tAe = (C1659250tAe) aUListenerS217S0100000_33.l0;
        View view = c1659250tAe.B;
        Context context = c1659250tAe.getContext();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        C1044620dBJ.LJJJZ(view, (int) UIUtils.dip2Px(context, ((Float) animatedValue).floatValue()));
    }
}
