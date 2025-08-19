package Y;

import X.InterfaceC1223000hp1;
import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.ugc.aweme.photos.ui.SlideLeftFrameLayout;
import com.ss.android.ugc.aweme.feed.double_column.ui.DoubleColumnSearchTitle;
import com.ss.android.ugc.aweme.im.search.ui.ImSearchActivity;
import com.ss.android.ugc.aweme.profile.panda.PandaTabLayout;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.search.component.ui.input.core.AiInputBorderHandlePresenter;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public class AUListenerS223S0200000_26 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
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
            case 7:
                onAnimationUpdate$7(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS223S0200000_26 aUListenerS223S0200000_26, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int i = -((int) ((View) aUListenerS223S0200000_26.l0).getTranslationX());
        ((SlideLeftFrameLayout) aUListenerS223S0200000_26.l1).invalidate();
        SlideLeftFrameLayout slideLeftFrameLayout = (SlideLeftFrameLayout) aUListenerS223S0200000_26.l1;
        InterfaceC1223000hp1 interfaceC1223000hp1 = slideLeftFrameLayout.e;
        if (interfaceC1223000hp1 != null) {
            interfaceC1223000hp1.LIZ(slideLeftFrameLayout.f, i, null);
        }
        ((SlideLeftFrameLayout) aUListenerS223S0200000_26.l1).f = i;
    }

    public static final void onAnimationUpdate$1(AUListenerS223S0200000_26 aUListenerS223S0200000_26, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((DoubleColumnSearchTitle) aUListenerS223S0200000_26.l0).c;
        if (view != null) {
            Object animatedValue = ((ValueAnimator) aUListenerS223S0200000_26.l1).getAnimatedValue();
            if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            view.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS223S0200000_26 aUListenerS223S0200000_26, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((DoubleColumnSearchTitle) aUListenerS223S0200000_26.l0).c;
        if (view != null) {
            Object animatedValue = ((ValueAnimator) aUListenerS223S0200000_26.l1).getAnimatedValue();
            if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            view.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS223S0200000_26 aUListenerS223S0200000_26, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((ViewGroup.MarginLayoutParams) aUListenerS223S0200000_26.l0).bottomMargin = ((Integer) animatedValue).intValue();
        ((SearchAIInputEditBar) aUListenerS223S0200000_26.l1).LJIJ.requestLayout();
    }

    public static final void onAnimationUpdate$6(AUListenerS223S0200000_26 aUListenerS223S0200000_26, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((ViewGroup.MarginLayoutParams) aUListenerS223S0200000_26.l0).bottomMargin = ((Integer) animatedValue).intValue();
        ConstraintLayout constraintLayout = ((AiInputBorderHandlePresenter) aUListenerS223S0200000_26.l1).l;
        if (constraintLayout != null) {
            constraintLayout.requestLayout();
        }
    }

    public static final void onAnimationUpdate$7(AUListenerS223S0200000_26 aUListenerS223S0200000_26, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            int iFloatValue = (int) f.floatValue();
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) aUListenerS223S0200000_26.l0;
            layoutParams.topMargin = iFloatValue;
            RelativeLayout relativeLayout = ((ScrollBackgroundHolder) aUListenerS223S0200000_26.l1).LIZLLL;
            if (relativeLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, layoutParams);
            }
            ((ScrollBackgroundHolder) aUListenerS223S0200000_26.l1).LJIIL = iFloatValue;
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS223S0200000_26 aUListenerS223S0200000_26, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((ViewGroup.MarginLayoutParams) aUListenerS223S0200000_26.l0).topMargin = ((ImSearchActivity) aUListenerS223S0200000_26.l1).getDp(20) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32 * fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ((ViewGroup.MarginLayoutParams) aUListenerS223S0200000_26.l0).rightMargin = ((ImSearchActivity) aUListenerS223S0200000_26.l1).getDp(16) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 46 * (1 - fFloatValue), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ((ConstraintLayout) ((ImSearchActivity) aUListenerS223S0200000_26.l1).i.getValue()).requestLayout();
    }

    public static final void onAnimationUpdate$4(AUListenerS223S0200000_26 aUListenerS223S0200000_26, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS223S0200000_26.l0).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        DmtTabLayout dmtTabLayout = ((PandaTabLayout) aUListenerS223S0200000_26.l1).e;
        if (dmtTabLayout != null && dmtTabLayout.getTabMode() == 1) {
            layoutParams2.weight = fFloatValue;
        } else {
            layoutParams2.width = (int) fFloatValue;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS223S0200000_26.l0, layoutParams2);
        ((View) aUListenerS223S0200000_26.l0).requestLayout();
    }

    public AUListenerS223S0200000_26(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
