package Y;

import X.C1621630sBy;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.GiftComboProgressBar;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.GiftComboView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.rareshopcombo.GiftRareShopComboHeatHelper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.rareshopcombo.GiftRareShopComboView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.RotatingDrawable;
import com.bytedance.ies.xelement.LynxLottieView;
import com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterPlayerContainerScene;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class AUListenerS221S0100000_37 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;

    public static final void onAnimationUpdate$11(AUListenerS221S0100000_37 aUListenerS221S0100000_37, ValueAnimator valueAnimator) {
        LynxBytedLottieView.m490createView$lambda2((LynxBytedLottieView) aUListenerS221S0100000_37.l0, valueAnimator);
    }

    public static final void onAnimationUpdate$8(AUListenerS221S0100000_37 aUListenerS221S0100000_37, ValueAnimator valueAnimator) {
        LynxLottieView.m433createView$lambda0((LynxLottieView) aUListenerS221S0100000_37.l0, valueAnimator);
    }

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
        }
    }

    public AUListenerS221S0100000_37(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$1(AUListenerS221S0100000_37 aUListenerS221S0100000_37, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        GiftComboProgressBar giftComboProgressBar = (GiftComboProgressBar) aUListenerS221S0100000_37.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        giftComboProgressBar.r = ((Float) animatedValue).floatValue();
    }

    public static final void onAnimationUpdate$4(AUListenerS221S0100000_37 aUListenerS221S0100000_37, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Boolean value = ((GiftRareShopComboHeatHelper) aUListenerS221S0100000_37.l0).LJ.getValue();
        Boolean bool = Boolean.FALSE;
        if (!Intrinsics.areEqual(value, bool)) {
            ((GiftRareShopComboHeatHelper) aUListenerS221S0100000_37.l0).LJ.setValue(bool);
        }
    }

    public static final void onAnimationUpdate$7(AUListenerS221S0100000_37 aUListenerS221S0100000_37, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RotatingDrawable rotatingDrawable = (RotatingDrawable) aUListenerS221S0100000_37.l0;
        Intrinsics.checkNotNull(it.getAnimatedValue(), "null cannot be cast to non-null type kotlin.Int");
        rotatingDrawable.a = ((Integer) r1).intValue();
        ((RotatingDrawable) aUListenerS221S0100000_37.l0).invalidateSelf();
    }

    public static final void onAnimationUpdate$10(AUListenerS221S0100000_37 aUListenerS221S0100000_37, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        View view = (View) ((ChapterPlayerContainerScene) aUListenerS221S0100000_37.l0).a.getValue();
        Intrinsics.checkNotNull(view);
        ChapterPlayerContainerScene chapterPlayerContainerScene = (ChapterPlayerContainerScene) aUListenerS221S0100000_37.l0;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = chapterPlayerContainerScene.getUiStates().getState().LIZ;
            layoutParams.height = iIntValue;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public static final void onAnimationUpdate$2(AUListenerS221S0100000_37 aUListenerS221S0100000_37, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        GiftComboProgressBar giftComboProgressBar = (GiftComboProgressBar) aUListenerS221S0100000_37.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        giftComboProgressBar.v = ((Float) animatedValue).floatValue();
        GiftComboProgressBar giftComboProgressBar2 = (GiftComboProgressBar) aUListenerS221S0100000_37.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        giftComboProgressBar2.r = ((Float) animatedValue2).floatValue();
        GiftComboProgressBar giftComboProgressBar3 = (GiftComboProgressBar) aUListenerS221S0100000_37.l0;
        if (giftComboProgressBar3.v == 1.0f) {
            giftComboProgressBar3.w.setValue(Boolean.TRUE);
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS221S0100000_37 aUListenerS221S0100000_37, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        GiftComboProgressBar giftComboProgressBar = (GiftComboProgressBar) aUListenerS221S0100000_37.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        giftComboProgressBar.g = ((Float) animatedValue).floatValue();
        Boolean value = ((GiftComboProgressBar) aUListenerS221S0100000_37.l0).getShowCountDown().getValue();
        Boolean bool = Boolean.FALSE;
        if (!Intrinsics.areEqual(value, bool)) {
            ((GiftComboProgressBar) aUListenerS221S0100000_37.l0).getShowCountDown().setValue(bool);
        }
        ((GiftComboProgressBar) aUListenerS221S0100000_37.l0).invalidate();
    }

    public static final void onAnimationUpdate$5(AUListenerS221S0100000_37 aUListenerS221S0100000_37, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        GiftRareShopComboView giftRareShopComboView = (GiftRareShopComboView) aUListenerS221S0100000_37.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        giftRareShopComboView.G = ((Float) animatedValue).floatValue();
        Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08684f);
        Drawable drawableLJIIJJI2 = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086850);
        if (drawableLJIIJJI2 != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            drawableLJIIJJI2.setAlpha((int) (((Float) animatedValue2).floatValue() * 255));
        }
        Drawable[] drawableArr = {drawableLJIIJJI, drawableLJIIJJI2};
        View view = ((GiftRareShopComboView) aUListenerS221S0100000_37.l0).a;
        if (view != null) {
            view.setBackground(new LayerDrawable(drawableArr));
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS221S0100000_37 aUListenerS221S0100000_37, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        GiftComboView giftComboView = (GiftComboView) aUListenerS221S0100000_37.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        giftComboView.y = ((Float) animatedValue).floatValue();
        Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08601e);
        Drawable drawableLJIIJJI2 = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08682d);
        if (drawableLJIIJJI2 != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            drawableLJIIJJI2.setAlpha((int) (((Float) animatedValue2).floatValue() * 255));
        }
        Drawable[] drawableArr = {drawableLJIIJJI, drawableLJIIJJI2};
        View view = ((GiftComboView) aUListenerS221S0100000_37.l0).b;
        if (view != null) {
            view.setBackground(new LayerDrawable(drawableArr));
        }
    }

    public static final void onAnimationUpdate$9(AUListenerS221S0100000_37 aUListenerS221S0100000_37, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        View view = (View) ((ChapterPlayerContainerScene) aUListenerS221S0100000_37.l0).a.getValue();
        Intrinsics.checkNotNull(view);
        ChapterPlayerContainerScene chapterPlayerContainerScene = (ChapterPlayerContainerScene) aUListenerS221S0100000_37.l0;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = chapterPlayerContainerScene.getUiStates().getState().LIZ;
            layoutParams.height = iIntValue;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public static final void onAnimationUpdate$0(AUListenerS221S0100000_37 aUListenerS221S0100000_37, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        LottieComposition composition = ((LottieAnimationView) ((com.bytedance.android.live.lynx.ui.LynxLottieView) aUListenerS221S0100000_37.l0).mView).getComposition();
        if (composition != null && animation.getAnimatedValue() != null) {
            try {
                com.bytedance.android.live.lynx.ui.LynxLottieView lynxLottieView = (com.bytedance.android.live.lynx.ui.LynxLottieView) aUListenerS221S0100000_37.l0;
                float durationFrames = composition.getDurationFrames();
                Object animatedValue = animation.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                lynxLottieView.f = (int) (durationFrames * ((Float) animatedValue).floatValue());
                ((com.bytedance.android.live.lynx.ui.LynxLottieView) aUListenerS221S0100000_37.l0).g = (int) composition.getDurationFrames();
                com.bytedance.android.live.lynx.ui.LynxLottieView lynxLottieView2 = (com.bytedance.android.live.lynx.ui.LynxLottieView) aUListenerS221S0100000_37.l0;
                int i = lynxLottieView2.f;
                int i2 = lynxLottieView2.g;
                int i3 = (int) ((i / i2) * 100);
                if (i != 0 && i != i2) {
                    if (lynxLottieView2.j != i3) {
                        if (SystemClock.uptimeMillis() - ((com.bytedance.android.live.lynx.ui.LynxLottieView) aUListenerS221S0100000_37.l0).k < 1000 / r2.e) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                com.bytedance.android.live.lynx.ui.LynxLottieView lynxLottieView3 = (com.bytedance.android.live.lynx.ui.LynxLottieView) aUListenerS221S0100000_37.l0;
                lynxLottieView3.LIZ(lynxLottieView3.f, lynxLottieView3.g, lynxLottieView3.h, "update");
                com.bytedance.android.live.lynx.ui.LynxLottieView lynxLottieView4 = (com.bytedance.android.live.lynx.ui.LynxLottieView) aUListenerS221S0100000_37.l0;
                lynxLottieView4.j = i3;
                lynxLottieView4.k = SystemClock.uptimeMillis();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ly.ui.LynxLottieView$createView$2", "onAnimationUpdate", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
