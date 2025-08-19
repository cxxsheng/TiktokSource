package Y;

import X.C1044620dBJ;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.horizon.ui.api.FeedListProgressBar;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.StoryListProgressBar;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView;
import com.ss.android.ugc.aweme.im.sdk.widget.AutoRTLImageView;
import com.ss.android.ugc.aweme.poi.player.photo.PoiSlidesPhotosProgressBar;
import com.ss.android.ugc.aweme.teen.commonfeed.photos.widget.TeenListProgressBar;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public class AUListenerS1S0102000_1 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i1;
    public int i2;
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

    public static final void onAnimationUpdate$0(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS1S0102000_1.l0).getLayoutParams();
        layoutParams.width = (int) ((aUListenerS1S0102000_1.i1 * animatedFraction) + aUListenerS1S0102000_1.i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS1S0102000_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$1(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = aUListenerS1S0102000_1.i1; i < aUListenerS1S0102000_1.i2; i++) {
            View childAt = ((FeedListProgressBar) aUListenerS1S0102000_1.l0).getChildAt(i);
            if (childAt != null) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                layoutParams.width = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$10(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = aUListenerS1S0102000_1.i1; i < aUListenerS1S0102000_1.i2; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((StoryListProgressBar) aUListenerS1S0102000_1.l0, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.width = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$11(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = aUListenerS1S0102000_1.i1; i < aUListenerS1S0102000_1.i2; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((StoryListProgressBar) aUListenerS1S0102000_1.l0, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.height = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$13(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = aUListenerS1S0102000_1.i1 - (aUListenerS1S0102000_1.i2 * ((Float) animatedValue).floatValue());
        ViewGroup.LayoutParams layoutParams = ((AutoRTLImageView) aUListenerS1S0102000_1.l0).getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) fFloatValue;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((AutoRTLImageView) aUListenerS1S0102000_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$14(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.PointF");
        PointF pointF = (PointF) animatedValue;
        ((ImageView) aUListenerS1S0102000_1.l0).setX(pointF.x - (aUListenerS1S0102000_1.i1 / 2));
        ((ImageView) aUListenerS1S0102000_1.l0).setY(pointF.y - (aUListenerS1S0102000_1.i2 / 2));
    }

    public static final void onAnimationUpdate$15(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = aUListenerS1S0102000_1.i1; i < aUListenerS1S0102000_1.i2; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((PoiSlidesPhotosProgressBar) aUListenerS1S0102000_1.l0, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.width = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$16(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = aUListenerS1S0102000_1.i1; i < aUListenerS1S0102000_1.i2; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((PoiSlidesPhotosProgressBar) aUListenerS1S0102000_1.l0, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.height = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$17(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = aUListenerS1S0102000_1.i1; i < aUListenerS1S0102000_1.i2; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((PoiSlidesPhotosProgressBar) aUListenerS1S0102000_1.l0, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.width = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$18(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = aUListenerS1S0102000_1.i1; i < aUListenerS1S0102000_1.i2; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((PoiSlidesPhotosProgressBar) aUListenerS1S0102000_1.l0, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.height = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$19(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        int width = ((View) aUListenerS1S0102000_1.l0).getWidth();
        int height = ((View) aUListenerS1S0102000_1.l0).getHeight();
        View view = (View) aUListenerS1S0102000_1.l0;
        int i = aUListenerS1S0102000_1.i1;
        int i2 = aUListenerS1S0102000_1.i2;
        view.layout(i + iIntValue, i2, i + iIntValue + width, height + i2);
    }

    public static final void onAnimationUpdate$2(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = aUListenerS1S0102000_1.i1; i < aUListenerS1S0102000_1.i2; i++) {
            View childAt = ((FeedListProgressBar) aUListenerS1S0102000_1.l0).getChildAt(i);
            if (childAt != null) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                layoutParams.height = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$20(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        int width = ((View) aUListenerS1S0102000_1.l0).getWidth();
        int height = ((View) aUListenerS1S0102000_1.l0).getHeight();
        View view = (View) aUListenerS1S0102000_1.l0;
        int i = aUListenerS1S0102000_1.i1;
        int i2 = aUListenerS1S0102000_1.i2;
        view.layout(i, i2 + iIntValue, width + i, i2 + iIntValue + height);
    }

    public static final void onAnimationUpdate$21(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = aUListenerS1S0102000_1.i1; i < aUListenerS1S0102000_1.i2; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((TeenListProgressBar) aUListenerS1S0102000_1.l0, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.width = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$22(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = aUListenerS1S0102000_1.i1; i < aUListenerS1S0102000_1.i2; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((TeenListProgressBar) aUListenerS1S0102000_1.l0, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.height = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$23(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = aUListenerS1S0102000_1.i1; i < aUListenerS1S0102000_1.i2; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((TeenListProgressBar) aUListenerS1S0102000_1.l0, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.width = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$24(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = aUListenerS1S0102000_1.i1; i < aUListenerS1S0102000_1.i2; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((TeenListProgressBar) aUListenerS1S0102000_1.l0, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.height = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$25(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        int iFloatValue = (int) ((aUListenerS1S0102000_1.i1 - aUListenerS1S0102000_1.i2) * ((Float) animatedValue).floatValue());
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS1S0102000_1.l0).getLayoutParams();
        int i = aUListenerS1S0102000_1.i2;
        View view = (View) aUListenerS1S0102000_1.l0;
        layoutParams.width = i + iFloatValue;
        view.requestLayout();
    }

    public static final void onAnimationUpdate$26(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        int iFloatValue = (int) ((aUListenerS1S0102000_1.i1 - aUListenerS1S0102000_1.i2) * ((Float) animatedValue).floatValue());
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS1S0102000_1.l0).getLayoutParams();
        int i = aUListenerS1S0102000_1.i2;
        View view = (View) aUListenerS1S0102000_1.l0;
        layoutParams.width = i + iFloatValue;
        view.requestLayout();
    }

    public static final void onAnimationUpdate$3(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = aUListenerS1S0102000_1.i1; i < aUListenerS1S0102000_1.i2; i++) {
            View childAt = ((FeedListProgressBar) aUListenerS1S0102000_1.l0).getChildAt(i);
            if (childAt != null) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                layoutParams.width = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = aUListenerS1S0102000_1.i1; i < aUListenerS1S0102000_1.i2; i++) {
            View childAt = ((FeedListProgressBar) aUListenerS1S0102000_1.l0).getChildAt(i);
            if (childAt != null) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                layoutParams.height = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        int width = ((View) aUListenerS1S0102000_1.l0).getWidth();
        int height = ((View) aUListenerS1S0102000_1.l0).getHeight();
        View view = (View) aUListenerS1S0102000_1.l0;
        int i = aUListenerS1S0102000_1.i1;
        int i2 = aUListenerS1S0102000_1.i2;
        view.layout(i + iIntValue, i2, i + iIntValue + width, height + i2);
    }

    public static final void onAnimationUpdate$6(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        int width = ((View) aUListenerS1S0102000_1.l0).getWidth();
        int height = ((View) aUListenerS1S0102000_1.l0).getHeight();
        View view = (View) aUListenerS1S0102000_1.l0;
        int i = aUListenerS1S0102000_1.i1;
        int i2 = aUListenerS1S0102000_1.i2;
        view.layout(i, i2 + iIntValue, width + i, i2 + iIntValue + height);
    }

    public static final void onAnimationUpdate$7(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        C1044620dBJ.LJJJLL((View) aUListenerS1S0102000_1.l0, aUListenerS1S0102000_1.i2 + ((int) (((Float) animatedValue).floatValue() * aUListenerS1S0102000_1.i1)));
    }

    public static final void onAnimationUpdate$8(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = aUListenerS1S0102000_1.i1; i < aUListenerS1S0102000_1.i2; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((StoryListProgressBar) aUListenerS1S0102000_1.l0, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.width = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$9(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = aUListenerS1S0102000_1.i1; i < aUListenerS1S0102000_1.i2; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((StoryListProgressBar) aUListenerS1S0102000_1.l0, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.height = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$12(AUListenerS1S0102000_1 aUListenerS1S0102000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        int i = aUListenerS1S0102000_1.i1;
        int i2 = aUListenerS1S0102000_1.i2;
        int iRoundToInt = i2 - (((i2 - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) * iIntValue) / 100);
        TemplateTagView templateTagView = (TemplateTagView) aUListenerS1S0102000_1.l0;
        templateTagView.setPadding(templateTagView.getPaddingLeft(), i - ((i * iIntValue) / 100), templateTagView.getPaddingRight(), iRoundToInt);
    }

    public AUListenerS1S0102000_1(int i, int i2, Object obj, int i3) {
        this.$t = i3;
        this.l0 = obj;
        this.i1 = i;
        this.i2 = i2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AUListenerS1S0102000_1(int r2, int r3, android.view.View r4, int r5) {
        /*
            r1 = this;
            r1.$t = r5
            int r5 = 7 - r5
            if (r5 == 0) goto L11
            r0 = r1
            r0.i1 = r2
            r0.i2 = r3
            r0.l0 = r4
        Ld:
            r0.<init>()
            return
        L11:
            r0 = r1
            r0.i1 = r2
            r0.l0 = r4
            r0.i2 = r3
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AUListenerS1S0102000_1.<init>(int, int, android.view.View, int):void");
    }
}
