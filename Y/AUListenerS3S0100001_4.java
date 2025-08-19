package Y;

import X.C08GY;
import X.C1349740l7R;
import X.C2128708Fm;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.example.ug.explore.api.widget.guide.incentive.IncentiveRewardGuideDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aggregation.story.presenter.LightningBottomRecordGuideActionPresenter;
import com.ss.android.ugc.aweme.widget.genericbtn.duet.DuetShootGuideActionPresenter;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public class AUListenerS3S0100001_4 implements ValueAnimator.AnimatorUpdateListener {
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
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS3S0100001_4 aUListenerS3S0100001_4, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((View) aUListenerS3S0100001_4.l0).setTranslationY(aUListenerS3S0100001_4.f1 * it.getAnimatedFraction());
    }

    public static final void onAnimationUpdate$5(AUListenerS3S0100001_4 aUListenerS3S0100001_4, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = aUListenerS3S0100001_4.f1 * (1 - fFloatValue);
        ConstraintLayout constraintLayout = ((C2128708Fm) aUListenerS3S0100001_4.l0).r;
        if (constraintLayout != null) {
            constraintLayout.setTranslationY(f);
        }
        ConstraintLayout constraintLayout2 = ((C2128708Fm) aUListenerS3S0100001_4.l0).r;
        if (constraintLayout2 != null) {
            constraintLayout2.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS3S0100001_4 aUListenerS3S0100001_4, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = aUListenerS3S0100001_4.f1 * (1 - fFloatValue);
        LinearLayout linearLayout = ((C2128708Fm) aUListenerS3S0100001_4.l0).w;
        if (linearLayout != null) {
            linearLayout.setTranslationY(f);
        }
        LinearLayout linearLayout2 = ((C2128708Fm) aUListenerS3S0100001_4.l0).w;
        if (linearLayout2 != null) {
            linearLayout2.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS3S0100001_4 aUListenerS3S0100001_4, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = 100;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(fFloatValue * f);
        float f2 = iRoundToInt / 100.0f;
        if (iRoundToInt == MathKt__MathJVMKt.roundToInt(aUListenerS3S0100001_4.f1 * f)) {
            TextView textView = (TextView) ((IncentiveRewardGuideDialog) aUListenerS3S0100001_4.l0)._$_findCachedViewById(R.id.v8l);
            if (textView != null) {
                String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
                return;
            }
            return;
        }
        TextView textView2 = (TextView) ((IncentiveRewardGuideDialog) aUListenerS3S0100001_4.l0)._$_findCachedViewById(R.id.v8l);
        if (textView2 == null) {
            return;
        }
        textView2.setText(String.valueOf(f2));
    }

    public static final void onAnimationUpdate$1(AUListenerS3S0100001_4 aUListenerS3S0100001_4, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        DmtTextView dmtTextViewV = ((LightningBottomRecordGuideActionPresenter) aUListenerS3S0100001_4.l0).V();
        if (dmtTextViewV != null) {
            layoutParams = dmtTextViewV.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = (int) (aUListenerS3S0100001_4.f1 * fFloatValue);
            }
        } else {
            layoutParams = null;
        }
        DmtTextView dmtTextViewV2 = ((LightningBottomRecordGuideActionPresenter) aUListenerS3S0100001_4.l0).V();
        if (dmtTextViewV2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextViewV2, layoutParams);
        }
        DmtTextView dmtTextViewV3 = ((LightningBottomRecordGuideActionPresenter) aUListenerS3S0100001_4.l0).V();
        if (dmtTextViewV3 != null) {
            dmtTextViewV3.requestLayout();
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS3S0100001_4 aUListenerS3S0100001_4, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = aUListenerS3S0100001_4.f1 * (1 - fFloatValue);
        ViewGroup viewGroup = ((C08GY) aUListenerS3S0100001_4.l0).f;
        if (viewGroup != null) {
            viewGroup.setTranslationY(f);
        }
        ViewGroup viewGroup2 = ((C08GY) aUListenerS3S0100001_4.l0).f;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup3 = ((C08GY) aUListenerS3S0100001_4.l0).g;
        if (viewGroup3 != null) {
            viewGroup3.setTranslationY(f);
        }
        ViewGroup viewGroup4 = ((C08GY) aUListenerS3S0100001_4.l0).g;
        if (viewGroup4 != null) {
            viewGroup4.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS3S0100001_4 aUListenerS3S0100001_4, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup viewGroup = ((C1349740l7R) aUListenerS3S0100001_4.l0).a;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayout");
            viewGroup = null;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = (int) (aUListenerS3S0100001_4.f1 * fFloatValue);
        }
        ViewGroup viewGroup3 = ((C1349740l7R) aUListenerS3S0100001_4.l0).a;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayout");
            viewGroup3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup3, layoutParams);
        ViewGroup viewGroup4 = ((C1349740l7R) aUListenerS3S0100001_4.l0).a;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayout");
        } else {
            viewGroup2 = viewGroup4;
        }
        viewGroup2.requestLayout();
    }

    public static final void onAnimationUpdate$7(AUListenerS3S0100001_4 aUListenerS3S0100001_4, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        DmtTextView dmtTextView = ((DuetShootGuideActionPresenter) aUListenerS3S0100001_4.l0).n;
        if (dmtTextView != null) {
            layoutParams = dmtTextView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = (int) (aUListenerS3S0100001_4.f1 * fFloatValue);
            }
        } else {
            layoutParams = null;
        }
        DmtTextView dmtTextView2 = ((DuetShootGuideActionPresenter) aUListenerS3S0100001_4.l0).n;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView2, layoutParams);
        }
        DmtTextView dmtTextView3 = ((DuetShootGuideActionPresenter) aUListenerS3S0100001_4.l0).n;
        if (dmtTextView3 != null) {
            dmtTextView3.requestLayout();
        }
    }

    public AUListenerS3S0100001_4(float f, Object obj, int i) {
        this.$t = i;
        this.f1 = f;
        this.l0 = obj;
    }
}
