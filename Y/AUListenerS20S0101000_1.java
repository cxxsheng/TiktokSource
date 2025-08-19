package Y;

import X.C1044620dBJ;
import X.C1458720nxD;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.horizon.ui.api.FeedListProgressBar;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.StoryListProgressBar;
import com.ss.android.ugc.aweme.poi.player.photo.PoiSlidesPhotosProgressBar;
import com.ss.android.ugc.aweme.teen.commonfeed.photos.widget.TeenListProgressBar;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class AUListenerS20S0101000_1 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i1;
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
        }
    }

    public static final void onAnimationUpdate$27(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        float animatedFraction = animation.getAnimatedFraction();
        View view = (View) aUListenerS20S0101000_1.l0;
        view.getLayoutParams().height = (int) (aUListenerS20S0101000_1.i1 * animatedFraction);
        view.requestLayout();
    }

    public static final void onAnimationUpdate$0(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aUListenerS20S0101000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        function1.invoke(new C1458720nxD((int) ((Float) animatedValue).floatValue(), aUListenerS20S0101000_1.i1));
    }

    public static final void onAnimationUpdate$1(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((View) aUListenerS20S0101000_1.l0).setTranslationY((1 - ((Float) animatedValue).floatValue()) * aUListenerS20S0101000_1.i1);
    }

    public static final void onAnimationUpdate$10(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = 0; i < aUListenerS20S0101000_1.i1; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((StoryListProgressBar) aUListenerS20S0101000_1.l0, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.height = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$11(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = 0; i < aUListenerS20S0101000_1.i1; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((StoryListProgressBar) aUListenerS20S0101000_1.l0, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.width = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$12(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = 0; i < aUListenerS20S0101000_1.i1; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((StoryListProgressBar) aUListenerS20S0101000_1.l0, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.height = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$13(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        List<View> list = (List) aUListenerS20S0101000_1.l0;
        int i = aUListenerS20S0101000_1.i1;
        for (View view : list) {
            if (view != null) {
                view.setTranslationY(i * (1 - fFloatValue));
            }
        }
    }

    public static final void onAnimationUpdate$14(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((ImageView) aUListenerS20S0101000_1.l0).setTranslationY((-aUListenerS20S0101000_1.i1) * ((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$15(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS20S0101000_1.l0).getLayoutParams();
        layoutParams.height = (int) (aUListenerS20S0101000_1.i1 * fFloatValue);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS20S0101000_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$16(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((ConstraintLayout) aUListenerS20S0101000_1.l0).getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        layoutParams.height = (int) (((Float) animatedValue).floatValue() * aUListenerS20S0101000_1.i1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((ConstraintLayout) aUListenerS20S0101000_1.l0, layoutParams);
        ConstraintLayout constraintLayout = (ConstraintLayout) aUListenerS20S0101000_1.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        constraintLayout.setAlpha(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$17(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS20S0101000_1.l0).getLayoutParams().height = (int) fFloatValue;
        ((View) aUListenerS20S0101000_1.l0).setAlpha(fFloatValue / aUListenerS20S0101000_1.i1);
        ((View) aUListenerS20S0101000_1.l0).requestLayout();
    }

    public static final void onAnimationUpdate$18(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS20S0101000_1.l0).getLayoutParams().height = (int) fFloatValue;
        ((View) aUListenerS20S0101000_1.l0).setAlpha(fFloatValue / aUListenerS20S0101000_1.i1);
        ((View) aUListenerS20S0101000_1.l0).requestLayout();
    }

    public static final void onAnimationUpdate$19(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = 0; i < aUListenerS20S0101000_1.i1; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((PoiSlidesPhotosProgressBar) aUListenerS20S0101000_1.l0, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.width = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((View) aUListenerS20S0101000_1.l0).setTranslationY(((Float) animatedValue).floatValue() * (-aUListenerS20S0101000_1.i1));
    }

    public static final void onAnimationUpdate$20(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = 0; i < aUListenerS20S0101000_1.i1; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((PoiSlidesPhotosProgressBar) aUListenerS20S0101000_1.l0, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.height = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$21(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = 0; i < aUListenerS20S0101000_1.i1; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((PoiSlidesPhotosProgressBar) aUListenerS20S0101000_1.l0, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.width = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$22(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = 0; i < aUListenerS20S0101000_1.i1; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((PoiSlidesPhotosProgressBar) aUListenerS20S0101000_1.l0, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.height = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$23(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            ((LinearLayout) aUListenerS20S0101000_1.l0).setTranslationY(aUListenerS20S0101000_1.i1 * (1 - f.floatValue()));
        }
    }

    public static final void onAnimationUpdate$26(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup viewGroup = (ViewGroup) aUListenerS20S0101000_1.l0;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = (int) (aUListenerS20S0101000_1.i1 * fFloatValue);
            }
        } else {
            layoutParams = null;
        }
        ViewGroup viewGroup2 = (ViewGroup) aUListenerS20S0101000_1.l0;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
        }
        ViewGroup viewGroup3 = (ViewGroup) aUListenerS20S0101000_1.l0;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$28(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = 0; i < aUListenerS20S0101000_1.i1; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((TeenListProgressBar) aUListenerS20S0101000_1.l0, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.width = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$29(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = 0; i < aUListenerS20S0101000_1.i1; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((TeenListProgressBar) aUListenerS20S0101000_1.l0, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.height = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List<View> list = (List) aUListenerS20S0101000_1.l0;
        int i = aUListenerS20S0101000_1.i1;
        for (View view : list) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setTranslationX(((Float) animatedValue).floatValue() * i);
        }
    }

    public static final void onAnimationUpdate$30(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = 0; i < aUListenerS20S0101000_1.i1; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((TeenListProgressBar) aUListenerS20S0101000_1.l0, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.width = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$31(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = 0; i < aUListenerS20S0101000_1.i1; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((TeenListProgressBar) aUListenerS20S0101000_1.l0, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.height = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = 0; i < aUListenerS20S0101000_1.i1; i++) {
            View childAt = ((FeedListProgressBar) aUListenerS20S0101000_1.l0).getChildAt(i);
            if (childAt != null) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                layoutParams.width = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = 0; i < aUListenerS20S0101000_1.i1; i++) {
            View childAt = ((FeedListProgressBar) aUListenerS20S0101000_1.l0).getChildAt(i);
            if (childAt != null) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                layoutParams.height = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = 0; i < aUListenerS20S0101000_1.i1; i++) {
            View childAt = ((FeedListProgressBar) aUListenerS20S0101000_1.l0).getChildAt(i);
            if (childAt != null) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                layoutParams.width = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$7(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = 0; i < aUListenerS20S0101000_1.i1; i++) {
            View childAt = ((FeedListProgressBar) aUListenerS20S0101000_1.l0).getChildAt(i);
            if (childAt != null) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                layoutParams.height = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$8(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        int i = aUListenerS20S0101000_1.i1;
        C1044620dBJ.LJJJLL((View) aUListenerS20S0101000_1.l0, i - ((int) (fFloatValue * i)));
    }

    public static final void onAnimationUpdate$9(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        for (int i = 0; i < aUListenerS20S0101000_1.i1; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((StoryListProgressBar) aUListenerS20S0101000_1.l0, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.width = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$24(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS20S0101000_1.l0).getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
        }
        View view = (View) aUListenerS20S0101000_1.l0;
        Intrinsics.checkNotNull(it.getAnimatedValue(), "null cannot be cast to non-null type kotlin.Int");
        view.setAlpha(((Integer) r0).intValue() / aUListenerS20S0101000_1.i1);
        ((View) aUListenerS20S0101000_1.l0).requestLayout();
    }

    public static final void onAnimationUpdate$25(AUListenerS20S0101000_1 aUListenerS20S0101000_1, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS20S0101000_1.l0;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
        }
        View view2 = (View) aUListenerS20S0101000_1.l0;
        if (view2 != null) {
            Intrinsics.checkNotNull(it.getAnimatedValue(), "null cannot be cast to non-null type kotlin.Int");
            view2.setAlpha(((Integer) r0).intValue() / aUListenerS20S0101000_1.i1);
        }
        View view3 = (View) aUListenerS20S0101000_1.l0;
        if (view3 != null) {
            view3.requestLayout();
        }
    }

    public AUListenerS20S0101000_1(int i, Object obj, int i2) {
        this.$t = i2;
        this.i1 = i;
        this.l0 = obj;
    }
}
