package Y;

import X.C0U3Y;
import X.C765610Tts;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.FeatureTabScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.child.FloatableChild;
import com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishThumbnailContainer;
import com.ss.android.ugc.aweme.shortvideo.widget.ExpandableLinearLayout;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes11.dex */
public class AUListenerS203S0100000_18 implements ValueAnimator.AnimatorUpdateListener {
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
        }
    }

    public AUListenerS203S0100000_18(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$0(AUListenerS203S0100000_18 aUListenerS203S0100000_18, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ((FeatureTabScene) aUListenerS203S0100000_18.l0).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("real transitionY=");
        Object animatedValue = animation.getAnimatedValue();
        if (animatedValue == null) {
            animatedValue = "";
        }
        sb.append(animatedValue);
        C765610Tts.LIZ("FeatureTabScene", StringBuilderCache.release(sb));
    }

    public static final void onAnimationUpdate$1(AUListenerS203S0100000_18 aUListenerS203S0100000_18, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            ExpandableLinearLayout expandableLinearLayout = (ExpandableLinearLayout) aUListenerS203S0100000_18.l0;
            int iIntValue = num.intValue();
            expandableLinearLayout.d = iIntValue;
            expandableLinearLayout.f = iIntValue;
            expandableLinearLayout.requestLayout();
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS203S0100000_18 aUListenerS203S0100000_18, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            ExpandableLinearLayout expandableLinearLayout = (ExpandableLinearLayout) aUListenerS203S0100000_18.l0;
            int iIntValue = num.intValue();
            expandableLinearLayout.d = iIntValue;
            expandableLinearLayout.f = iIntValue;
            expandableLinearLayout.requestLayout();
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS203S0100000_18 aUListenerS203S0100000_18, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FloatableChild floatableChildLLJLLL = ((TitleEditorComponent) aUListenerS203S0100000_18.l0).V0().LLJLLL();
        ViewGroup.LayoutParams layoutParams = floatableChildLLJLLL.getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(floatableChildLLJLLL, layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public static final void onAnimationUpdate$4(AUListenerS203S0100000_18 aUListenerS203S0100000_18, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FloatableChild floatableChildLLJLLL = ((TitleEditorComponent) aUListenerS203S0100000_18.l0).V0().LLJLLL();
        ViewGroup.LayoutParams layoutParams = floatableChildLLJLLL.getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(floatableChildLLJLLL, layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public static final void onAnimationUpdate$5(AUListenerS203S0100000_18 aUListenerS203S0100000_18, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FloatableChild floatableChildLLJLLL = ((TitleEditorComponent) aUListenerS203S0100000_18.l0).V0().LLJLLL();
        ViewGroup.LayoutParams layoutParams = floatableChildLLJLLL.getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(floatableChildLLJLLL, layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public static final void onAnimationUpdate$6(AUListenerS203S0100000_18 aUListenerS203S0100000_18, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FloatableChild floatableChildLLJLLL = ((TitleEditorComponent) aUListenerS203S0100000_18.l0).V0().LLJLLL();
        ViewGroup.LayoutParams layoutParams = floatableChildLLJLLL.getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(floatableChildLLJLLL, layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public static final void onAnimationUpdate$7(AUListenerS203S0100000_18 aUListenerS203S0100000_18, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FloatableChild floatableChildLLJLLL = ((TitleEditorComponent) aUListenerS203S0100000_18.l0).V0().LLJLLL();
        ViewGroup.LayoutParams layoutParams = floatableChildLLJLLL.getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(floatableChildLLJLLL, layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public static final void onAnimationUpdate$8(AUListenerS203S0100000_18 aUListenerS203S0100000_18, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FloatableChild floatableChildLLJLLL = ((TitleEditorScene) aUListenerS203S0100000_18.l0).LLJLLL();
        ViewGroup.LayoutParams layoutParams = floatableChildLLJLLL.getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(floatableChildLLJLLL, layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public static final void onAnimationUpdate$10(AUListenerS203S0100000_18 aUListenerS203S0100000_18, ValueAnimator it) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        C0U3Y c0u3y = ((ImagePublishThumbnailContainer) aUListenerS203S0100000_18.l0).c;
        c0u3y.i = fFloatValue;
        c0u3y.notifyDataSetChanged();
        if (!Intrinsics.areEqual(((ImagePublishThumbnailContainer) aUListenerS203S0100000_18.l0).n, Boolean.TRUE) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImagePublishThumbnailContainer) aUListenerS203S0100000_18.l0, R.id.skz)) != null) {
            ImagePublishThumbnailContainer imagePublishThumbnailContainer = (ImagePublishThumbnailContainer) aUListenerS203S0100000_18.l0;
            imagePublishThumbnailContainer.o = true;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(fFloatValue - 0.5f);
            int thumbnailItemSize = imagePublishThumbnailContainer.getThumbnailItemSize();
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            float f = thumbnailItemSize * fFloatValue;
            layoutParams.width = MathKt__MathJVMKt.roundToInt(f);
            layoutParams.height = MathKt__MathJVMKt.roundToInt(f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
            imagePublishThumbnailContainer.LIZ();
        }
    }

    public static final void onAnimationUpdate$9(AUListenerS203S0100000_18 aUListenerS203S0100000_18, ValueAnimator it) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        C0U3Y c0u3y = ((ImagePublishThumbnailContainer) aUListenerS203S0100000_18.l0).c;
        if (c0u3y != null) {
            c0u3y.i = fFloatValue + 0.66f;
            c0u3y.notifyDataSetChanged();
        }
        if (!Intrinsics.areEqual(((ImagePublishThumbnailContainer) aUListenerS203S0100000_18.l0).n, Boolean.TRUE) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImagePublishThumbnailContainer) aUListenerS203S0100000_18.l0, R.id.skz)) != null) {
            ImagePublishThumbnailContainer imagePublishThumbnailContainer = (ImagePublishThumbnailContainer) aUListenerS203S0100000_18.l0;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(fFloatValue);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            float thumbnailItemSize = imagePublishThumbnailContainer.getThumbnailItemSize() * (fFloatValue + 0.66f);
            layoutParams.width = MathKt__MathJVMKt.roundToInt(thumbnailItemSize);
            layoutParams.height = MathKt__MathJVMKt.roundToInt(thumbnailItemSize);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
            imagePublishThumbnailContainer.LIZ();
        }
    }
}
