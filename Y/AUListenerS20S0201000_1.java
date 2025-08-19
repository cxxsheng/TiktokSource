package Y;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes12.dex */
public class AUListenerS20S0201000_1 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS20S0201000_1 aUListenerS20S0201000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS20S0201000_1.l0).getLayoutParams();
        layoutParams.height = (int) (aUListenerS20S0201000_1.i2 * (1 - ((ValueAnimator) aUListenerS20S0201000_1.l1).getAnimatedFraction()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS20S0201000_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$1(AUListenerS20S0201000_1 aUListenerS20S0201000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS20S0201000_1.l0).getLayoutParams();
        layoutParams.height = (int) (aUListenerS20S0201000_1.i2 * ((ValueAnimator) aUListenerS20S0201000_1.l1).getAnimatedFraction());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS20S0201000_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$3(AUListenerS20S0201000_1 aUListenerS20S0201000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (((Ref.BooleanRef) aUListenerS20S0201000_1.l0).element) {
            List<View> list = (List) aUListenerS20S0201000_1.l1;
            int i = aUListenerS20S0201000_1.i2;
            for (View view : list) {
                if (view != null) {
                    view.setTranslationY(i * (1 - fFloatValue));
                }
            }
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS20S0201000_1 aUListenerS20S0201000_1, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS20S0201000_1.l0).setTranslationX(fFloatValue);
        ((Function1) aUListenerS20S0201000_1.l1).invoke(Float.valueOf(fFloatValue / aUListenerS20S0201000_1.i2));
    }

    public static final void onAnimationUpdate$6(AUListenerS20S0201000_1 aUListenerS20S0201000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aUListenerS20S0201000_1.l0;
        layoutParams.height = (int) (aUListenerS20S0201000_1.i2 * fFloatValue);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS20S0201000_1.l1, layoutParams);
    }

    public static final void onAnimationUpdate$2(AUListenerS20S0201000_1 aUListenerS20S0201000_1, ValueAnimator valueAnimator) {
        Float f;
        ImageView imageView = (ImageView) aUListenerS20S0201000_1.l0;
        int i = aUListenerS20S0201000_1.i2;
        ImageView giftMeetShadowImageView = (ImageView) aUListenerS20S0201000_1.l1;
        Intrinsics.checkNotNullParameter(giftMeetShadowImageView, "$giftMeetShadowImageView");
        Object animatedValue = valueAnimator.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            if (fFloatValue > 1.0f) {
                fFloatValue = 2 - fFloatValue;
            }
            float f2 = (0.05f * fFloatValue) + 1.0f;
            imageView.setScaleX(f2);
            imageView.setScaleY(f2);
            imageView.setTranslationY((-i) * fFloatValue);
            float f3 = 1.0f - (0.1f * fFloatValue);
            giftMeetShadowImageView.setScaleX(f3);
            giftMeetShadowImageView.setScaleY(f3);
            giftMeetShadowImageView.setAlpha(1.0f - (fFloatValue * 0.3f));
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS20S0201000_1 aUListenerS20S0201000_1, ValueAnimator value) {
        ViewGroup.LayoutParams layoutParams;
        Object layoutParams2;
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        int i = aUListenerS20S0201000_1.i2 - iIntValue;
        View view = (View) aUListenerS20S0201000_1.l0;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = iIntValue;
            }
        } else {
            layoutParams = null;
        }
        View view2 = (View) aUListenerS20S0201000_1.l0;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
        View view3 = (View) aUListenerS20S0201000_1.l1;
        if (view3 != null) {
            layoutParams2 = view3.getLayoutParams();
        } else {
            layoutParams2 = null;
        }
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams.setMargins(0, 0, 0, i);
        }
        View view4 = (View) aUListenerS20S0201000_1.l1;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams);
        }
    }

    public AUListenerS20S0201000_1(int i, Object obj, Object obj2, int i2) {
        this.$t = i2;
        this.l0 = obj2;
        this.i2 = i;
        this.l1 = obj;
    }
}
