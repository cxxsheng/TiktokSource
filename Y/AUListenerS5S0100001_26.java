package Y;

import X.C1227940hwz;
import X.RunnableC839760WqB;
import android.animation.ValueAnimator;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.homepage.tab.ui.bottom.BottomTabDelegate;
import com.ss.android.ugc.aweme.search.common.view.ECAISearchEditView;
import com.ss.android.ugc.aweme.search.filter.good.GoodFilterBoardDialog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class AUListenerS5S0100001_26 implements ValueAnimator.AnimatorUpdateListener {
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
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS5S0100001_26 aUListenerS5S0100001_26, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            GoodFilterBoardDialog goodFilterBoardDialog = (GoodFilterBoardDialog) aUListenerS5S0100001_26.l0;
            goodFilterBoardDialog.setDimAmountSafely(goodFilterBoardDialog.getWindow(), aUListenerS5S0100001_26.f1 * (1 - fFloatValue));
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS5S0100001_26 aUListenerS5S0100001_26, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1227940hwz) aUListenerS5S0100001_26.l0).LJIILIIL = aUListenerS5S0100001_26.f1 * (1.0f - it.getAnimatedFraction());
        ((C1227940hwz) aUListenerS5S0100001_26.l0).LIZ.getSwipeBackListener().LIZJ(((C1227940hwz) aUListenerS5S0100001_26.l0).LJIILIIL);
    }

    public static final void onAnimationUpdate$0(AUListenerS5S0100001_26 aUListenerS5S0100001_26, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((BottomTabDelegate) aUListenerS5S0100001_26.l0).o.setScaleX(fFloatValue);
        ((BottomTabDelegate) aUListenerS5S0100001_26.l0).o.setScaleY(fFloatValue);
        SmartImageView smartImageView = ((BottomTabDelegate) aUListenerS5S0100001_26.l0).n;
        if (smartImageView != null) {
            smartImageView.setScaleX(fFloatValue);
        }
        SmartImageView smartImageView2 = ((BottomTabDelegate) aUListenerS5S0100001_26.l0).n;
        if (smartImageView2 != null) {
            smartImageView2.setScaleY(fFloatValue);
        }
        ((BottomTabDelegate) aUListenerS5S0100001_26.l0).o.setAlpha(fFloatValue);
        SmartImageView smartImageView3 = ((BottomTabDelegate) aUListenerS5S0100001_26.l0).n;
        if (smartImageView3 != null) {
            smartImageView3.setAlpha(fFloatValue * aUListenerS5S0100001_26.f1);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS5S0100001_26 aUListenerS5S0100001_26, ValueAnimator it) {
        int width;
        int height;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 79, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + ((int) ((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + aUListenerS5S0100001_26.f1) * ((Float) animatedValue).floatValue()));
        SmartImageView smartImageView = ((ECAISearchEditView) aUListenerS5S0100001_26.l0).H;
        if (smartImageView != null) {
            IndicatorExternalsKt.LIZ(smartImageView, iRoundToInt);
        }
        ECAISearchEditView eCAISearchEditView = (ECAISearchEditView) aUListenerS5S0100001_26.l0;
        SmartImageView smartImageView2 = eCAISearchEditView.H;
        if (smartImageView2 != null) {
            ImageInfo imageInfo = eCAISearchEditView.S;
            if (imageInfo != null) {
                width = imageInfo.getWidth();
            } else {
                width = 237;
            }
            ImageInfo imageInfo2 = ((ECAISearchEditView) aUListenerS5S0100001_26.l0).S;
            if (imageInfo2 != null) {
                height = imageInfo2.getHeight();
            } else {
                height = 24;
            }
            TimonTransmit.android_view_View_post(smartImageView2, new RunnableC839760WqB(smartImageView2, height, width, iRoundToInt));
            return;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public AUListenerS5S0100001_26(float f, Object obj, int i) {
        this.$t = i;
        this.f1 = f;
        this.l0 = obj;
    }
}
