package Y;

import X.C2262271DZu;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.sdk.ExcitingVideoNativeFragmentV2;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class AUListenerS230S0200000_38 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) throws NumberFormatException {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS230S0200000_38 aUListenerS230S0200000_38, ValueAnimator valueAnimator) {
        ((FrameLayout.LayoutParams) aUListenerS230S0200000_38.l0).topMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((C2262271DZu) aUListenerS230S0200000_38.l1).r, (FrameLayout.LayoutParams) aUListenerS230S0200000_38.l0);
        ((C2262271DZu) aUListenerS230S0200000_38.l1).r.requestLayout();
    }

    public static final void onAnimationUpdate$0(AUListenerS230S0200000_38 aUListenerS230S0200000_38, ValueAnimator animation) throws NumberFormatException {
        ExcitingVideoNativeFragmentV2 this$0 = (ExcitingVideoNativeFragmentV2) aUListenerS230S0200000_38.l0;
        View view = (View) aUListenerS230S0200000_38.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullExpressionValue(animation, "animation");
        this$0.getClass();
        try {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Integer left = Integer.valueOf(animation.getAnimatedValue("left").toString());
            Integer top = Integer.valueOf(animation.getAnimatedValue("top").toString());
            Integer numValueOf = Integer.valueOf(animation.getAnimatedValue("right").toString());
            int iIntValue = Integer.valueOf(animation.getAnimatedValue("bottom").toString()).intValue();
            Intrinsics.checkNotNullExpressionValue(top, "top");
            marginLayoutParams.height = iIntValue - top.intValue();
            int iIntValue2 = numValueOf.intValue();
            Intrinsics.checkNotNullExpressionValue(left, "left");
            marginLayoutParams.width = iIntValue2 - left.intValue();
            marginLayoutParams.setMargins(left.intValue(), top.intValue(), 0, 0);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.sd.ExcitingVideoNativeFragmentV2", "updateMarginLayoutParams", "java/lang/NumberFormatException", ProfileManager.VERSION);
            RewardLogUtils.error(e.toString());
        }
    }

    public AUListenerS230S0200000_38(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
