package Y;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.c2recommend.view.C2SelectBtnLinearLayout;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.view.SweepHighLightDuxTextView;
import java.util.HashSet;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class AUListenerS0S0100001_1 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f1;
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
        }
    }

    public AUListenerS0S0100001_1(View view, int i) {
        this.$t = i;
        this.l0 = view;
    }

    public static final void onAnimationUpdate$18(AUListenerS0S0100001_1 aUListenerS0S0100001_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((SweepHighLightDuxTextView) aUListenerS0S0100001_1.l0).setTextSize(0, aUListenerS0S0100001_1.f1 * ((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$19(AUListenerS0S0100001_1 aUListenerS0S0100001_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((SweepHighLightDuxTextView) aUListenerS0S0100001_1.l0).setTextSize(0, aUListenerS0S0100001_1.f1 * ((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$20(AUListenerS0S0100001_1 aUListenerS0S0100001_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS0S0100001_1.l0;
        float f = aUListenerS0S0100001_1.f1;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setTranslationY(f - ((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$0(AUListenerS0S0100001_1 aUListenerS0S0100001_1, ValueAnimator animation) {
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            View view = (View) aUListenerS0S0100001_1.l0;
            view.setTranslationX(view.getTranslationX() - (fFloatValue - aUListenerS0S0100001_1.f1));
            aUListenerS0S0100001_1.f1 = fFloatValue;
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0100001_1 aUListenerS0S0100001_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (Math.abs(fFloatValue) <= Math.abs(aUListenerS0S0100001_1.f1)) {
            ((View) aUListenerS0S0100001_1.l0).setTranslationX(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$10(AUListenerS0S0100001_1 aUListenerS0S0100001_1, ValueAnimator valueAnimator) {
        TagLayout tagLayout = (TagLayout) aUListenerS0S0100001_1.l0;
        float f = aUListenerS0S0100001_1.f1;
        HashSet<String> hashSet = TagLayout.n;
        tagLayout.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ViewGroup.LayoutParams layoutParams = tagLayout.getLayoutParams();
        layoutParams.height = (int) fFloatValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tagLayout, layoutParams);
        tagLayout.requestLayout();
        tagLayout.setAlpha(fFloatValue / f);
    }

    public static final void onAnimationUpdate$12(AUListenerS0S0100001_1 aUListenerS0S0100001_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((DmtTextView) aUListenerS0S0100001_1.l0).getLayoutParams().height = (int) (aUListenerS0S0100001_1.f1 * fFloatValue);
        ((DmtTextView) aUListenerS0S0100001_1.l0).setAlpha(fFloatValue);
        ((DmtTextView) aUListenerS0S0100001_1.l0).requestLayout();
    }

    public static final void onAnimationUpdate$13(AUListenerS0S0100001_1 aUListenerS0S0100001_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS0S0100001_1.l0).setTranslationY(aUListenerS0S0100001_1.f1 * fFloatValue);
        ((View) aUListenerS0S0100001_1.l0).setAlpha(1 - (fFloatValue * 2));
    }

    public static final void onAnimationUpdate$14(AUListenerS0S0100001_1 aUListenerS0S0100001_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS0S0100001_1.l0).getLayoutParams();
        layoutParams.height = (int) (aUListenerS0S0100001_1.f1 * fFloatValue);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS0S0100001_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$15(AUListenerS0S0100001_1 aUListenerS0S0100001_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS0S0100001_1.l0).getLayoutParams();
        layoutParams.height = (int) (aUListenerS0S0100001_1.f1 * fFloatValue);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS0S0100001_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$16(AUListenerS0S0100001_1 aUListenerS0S0100001_1, ValueAnimator it) {
        Function0 function0;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        if (((Float) animatedValue).floatValue() == aUListenerS0S0100001_1.f1 && (function0 = (Function0) aUListenerS0S0100001_1.l0) != null) {
            function0.invoke();
        }
    }

    public static final void onAnimationUpdate$17(AUListenerS0S0100001_1 aUListenerS0S0100001_1, ValueAnimator it) {
        Function0 function0;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        if (((Float) animatedValue).floatValue() == aUListenerS0S0100001_1.f1 && (function0 = (Function0) aUListenerS0S0100001_1.l0) != null) {
            function0.invoke();
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS0S0100001_1 aUListenerS0S0100001_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (Math.abs(fFloatValue) <= Math.abs(aUListenerS0S0100001_1.f1)) {
            ((View) aUListenerS0S0100001_1.l0).setTranslationY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS0S0100001_1 aUListenerS0S0100001_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (Math.abs(fFloatValue) <= Math.abs(aUListenerS0S0100001_1.f1)) {
            ((View) aUListenerS0S0100001_1.l0).setTranslationX(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS0S0100001_1 aUListenerS0S0100001_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (Math.abs(fFloatValue) <= Math.abs(aUListenerS0S0100001_1.f1)) {
            ((View) aUListenerS0S0100001_1.l0).setTranslationY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS0S0100001_1 aUListenerS0S0100001_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (Math.abs(fFloatValue) <= Math.abs(aUListenerS0S0100001_1.f1)) {
            ((View) aUListenerS0S0100001_1.l0).setTranslationX(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS0S0100001_1 aUListenerS0S0100001_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (Math.abs(fFloatValue) <= Math.abs(aUListenerS0S0100001_1.f1)) {
            ((View) aUListenerS0S0100001_1.l0).setTranslationY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$7(AUListenerS0S0100001_1 aUListenerS0S0100001_1, ValueAnimator v) {
        View view = (View) aUListenerS0S0100001_1.l0;
        Intrinsics.checkExpressionValueIsNotNull(v, "v");
        Object animatedValue = v.getAnimatedValue();
        if (animatedValue != null) {
            view.setX(((Float) animatedValue).floatValue() + aUListenerS0S0100001_1.f1);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Float");
    }

    public static final void onAnimationUpdate$8(AUListenerS0S0100001_1 aUListenerS0S0100001_1, ValueAnimator v) {
        View view = (View) aUListenerS0S0100001_1.l0;
        Intrinsics.checkExpressionValueIsNotNull(v, "v");
        Object animatedValue = v.getAnimatedValue();
        if (animatedValue != null) {
            view.setY(((Float) animatedValue).floatValue() + aUListenerS0S0100001_1.f1);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Float");
    }

    public static final void onAnimationUpdate$9(AUListenerS0S0100001_1 aUListenerS0S0100001_1, ValueAnimator valueAnimator) {
        RelativeLayout guideContainer = (RelativeLayout) aUListenerS0S0100001_1.l0;
        float f = aUListenerS0S0100001_1.f1;
        Intrinsics.checkNotNullParameter(guideContainer, "$guideContainer");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        guideContainer.setAlpha(fFloatValue);
        guideContainer.setTranslationY((-f) * fFloatValue);
    }

    public static final void onAnimationUpdate$11(AUListenerS0S0100001_1 aUListenerS0S0100001_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = 1.2f - (((Float) animatedValue).floatValue() * 0.2f);
        ((C2SelectBtnLinearLayout) aUListenerS0S0100001_1.l0).setScaleX(fFloatValue);
        ((C2SelectBtnLinearLayout) aUListenerS0S0100001_1.l0).setScaleY(fFloatValue);
        if (aUListenerS0S0100001_1.f1 == 1.0f) {
            ((C2SelectBtnLinearLayout) aUListenerS0S0100001_1.l0).setScaleX(1.0f);
            ((C2SelectBtnLinearLayout) aUListenerS0S0100001_1.l0).setScaleY(1.0f);
        }
    }

    public AUListenerS0S0100001_1(float f, Object obj, int i) {
        this.$t = i;
        this.f1 = f;
        this.l0 = obj;
    }
}
