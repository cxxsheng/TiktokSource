package Y;

import X.C0DJS;
import X.C0DKR;
import X.C0E27;
import X.C330900CrN;
import X.C357840Dtj;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.ECLottieAnimationView;
import com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment;
import com.bytedance.android.shopping.anchorv4.floatwidget.replay.AnchorV4PlaybackArea;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.video.VideoProgressBar;
import com.bytedance.android.shopping.feed.photofindsimilar.fragment.InflowSearchPage;
import com.bytedance.android.shopping.feed.view.InnerFeedPageHeadWidget;
import com.bytedance.android.shopping.inflow.cardui.mixed.productcard.indicator.MixedProductCardProgressIndicator;
import com.bytedance.android.shopping.inflow.cardui.product.header.animation.BannerIndicatorAnimator;
import com.facebook.drawee.view.SimpleDraweeView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class AUListenerS194S0100000_7 implements ValueAnimator.AnimatorUpdateListener {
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
        }
    }

    public AUListenerS194S0100000_7(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$0(AUListenerS194S0100000_7 aUListenerS194S0100000_7, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((VideoZoomableToggleBottomSheetFragment) aUListenerS194S0100000_7.l0).zoomVideo(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$1(AUListenerS194S0100000_7 aUListenerS194S0100000_7, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((VideoZoomableToggleBottomSheetFragment) aUListenerS194S0100000_7.l0).zoomVideo(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$10(AUListenerS194S0100000_7 aUListenerS194S0100000_7, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ((MixedProductCardProgressIndicator) aUListenerS194S0100000_7.l0).LIZJ(animation.getAnimatedFraction(), false);
    }

    public static final void onAnimationUpdate$11(AUListenerS194S0100000_7 aUListenerS194S0100000_7, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ((BannerIndicatorAnimator) aUListenerS194S0100000_7.l0).LIZ.LJ(animation.getAnimatedFraction(), false);
    }

    public static final void onAnimationUpdate$12(AUListenerS194S0100000_7 aUListenerS194S0100000_7, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((com.bytedance.android.shopping.inflow.compat.VideoZoomableToggleBottomSheetFragment) aUListenerS194S0100000_7.l0).zoomVideo(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$13(AUListenerS194S0100000_7 aUListenerS194S0100000_7, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((com.bytedance.android.shopping.inflow.compat.VideoZoomableToggleBottomSheetFragment) aUListenerS194S0100000_7.l0).zoomVideo(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$14(AUListenerS194S0100000_7 aUListenerS194S0100000_7, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((C0E27) aUListenerS194S0100000_7.l0).LIZJ.scrollTo(((Integer) animatedValue).intValue(), 0);
    }

    public static final void onAnimationUpdate$15(AUListenerS194S0100000_7 aUListenerS194S0100000_7, ValueAnimator it) {
        PointF pointF;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof PointF) && (pointF = (PointF) animatedValue) != null) {
            ImageView imageView = (ImageView) aUListenerS194S0100000_7.l0;
            imageView.setX(pointF.x);
            imageView.setY(pointF.y);
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS194S0100000_7 aUListenerS194S0100000_7, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        VideoProgressBar videoProgressBar = (VideoProgressBar) aUListenerS194S0100000_7.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        videoProgressBar.LIZJ(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$3(AUListenerS194S0100000_7 aUListenerS194S0100000_7, ValueAnimator it) {
        Number number;
        Intrinsics.checkNotNullParameter(it, "it");
        C330900CrN c330900CrN = (C330900CrN) aUListenerS194S0100000_7.l0;
        Object animatedValue = it.getAnimatedValue();
        Integer numValueOf = null;
        if ((animatedValue instanceof Number) && (number = (Number) animatedValue) != null) {
            numValueOf = Integer.valueOf(number.intValue());
        }
        c330900CrN.LJ = numValueOf;
        ((C330900CrN) aUListenerS194S0100000_7.l0).LJIILLIIL();
    }

    public static final void onAnimationUpdate$5(AUListenerS194S0100000_7 aUListenerS194S0100000_7, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            C0DKR c0dkr = (C0DKR) aUListenerS194S0100000_7.l0;
            float fFloatValue = f.floatValue();
            C0DJS c0djs = c0dkr.c;
            if (c0djs != null) {
                c0djs.setTranslationY(fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS194S0100000_7 aUListenerS194S0100000_7, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            InflowSearchPage inflowSearchPage = (InflowSearchPage) aUListenerS194S0100000_7.l0;
            float fFloatValue = f.floatValue();
            FrameLayout frameLayout = inflowSearchPage.bottomBarViewContainer;
            if (frameLayout != null) {
                frameLayout.setTranslationY(fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$7(AUListenerS194S0100000_7 aUListenerS194S0100000_7, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            InflowSearchPage inflowSearchPage = (InflowSearchPage) aUListenerS194S0100000_7.l0;
            float fFloatValue = f.floatValue();
            FrameLayout frameLayout = inflowSearchPage.bottomBarViewContainer;
            if (frameLayout != null) {
                frameLayout.setTranslationY(fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$8(AUListenerS194S0100000_7 aUListenerS194S0100000_7, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        TextView textView = ((InnerFeedPageHeadWidget) aUListenerS194S0100000_7.l0).g;
        if (textView != null) {
            textView.setScaleX(fFloatValue);
            textView.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$9(AUListenerS194S0100000_7 aUListenerS194S0100000_7, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        TextView textView = ((InnerFeedPageHeadWidget) aUListenerS194S0100000_7.l0).g;
        if (textView != null) {
            textView.setScaleX(fFloatValue);
            textView.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS194S0100000_7 aUListenerS194S0100000_7, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (fFloatValue == 1.0f) {
            ((AnchorV4PlaybackArea) aUListenerS194S0100000_7.l0).i.setVisibility(8);
        }
        SimpleDraweeView simpleDraweeView = ((AnchorV4PlaybackArea) aUListenerS194S0100000_7.l0).i;
        ViewGroup.LayoutParams layoutParams = simpleDraweeView.getLayoutParams();
        int iLIZIZ = AnchorV4PlaybackArea.LIZIZ(fFloatValue, C357840Dtj.LIZIZ(10), 0);
        layoutParams.width = iLIZIZ;
        layoutParams.height = iLIZIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams);
        View view = ((AnchorV4PlaybackArea) aUListenerS194S0100000_7.l0).f7048m;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        int iLIZIZ2 = AnchorV4PlaybackArea.LIZIZ(fFloatValue, C357840Dtj.LIZIZ(62), C357840Dtj.LIZIZ(24));
        layoutParams2.width = iLIZIZ2;
        layoutParams2.height = iLIZIZ2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
        ECLottieAnimationView eCLottieAnimationView = ((AnchorV4PlaybackArea) aUListenerS194S0100000_7.l0).l;
        ViewGroup.LayoutParams layoutParams3 = eCLottieAnimationView.getLayoutParams();
        layoutParams3.width = C357840Dtj.LIZIZ(62);
        layoutParams3.height = C357840Dtj.LIZIZ(62);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCLottieAnimationView, layoutParams3);
        ((AnchorV4PlaybackArea) aUListenerS194S0100000_7.l0).l.setAlpha((1.0f * fFloatValue) + 0.0f);
        View view2 = ((AnchorV4PlaybackArea) aUListenerS194S0100000_7.l0).b;
        ViewGroup.LayoutParams layoutParams4 = view2.getLayoutParams();
        layoutParams4.width = AnchorV4PlaybackArea.LIZIZ(fFloatValue, C357840Dtj.LIZIZ(70), C357840Dtj.LIZIZ(32));
        layoutParams4.height = AnchorV4PlaybackArea.LIZIZ(fFloatValue, C357840Dtj.LIZIZ(66), C357840Dtj.LIZIZ(32));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams4);
        View view3 = ((AnchorV4PlaybackArea) aUListenerS194S0100000_7.l0).f;
        ViewGroup.LayoutParams layoutParams5 = view3.getLayoutParams();
        int iLIZIZ3 = AnchorV4PlaybackArea.LIZIZ(fFloatValue, C357840Dtj.LIZIZ(62), 0);
        layoutParams5.width = iLIZIZ3;
        layoutParams5.height = iLIZIZ3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams5);
        ((AnchorV4PlaybackArea) aUListenerS194S0100000_7.l0).f.setAlpha(1.0f + (fFloatValue * (-1.0f)));
    }
}
