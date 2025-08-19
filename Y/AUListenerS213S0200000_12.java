package Y;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.creatorfeedback.CreatorFeedbackEntryLayoutUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class AUListenerS213S0200000_12 implements ValueAnimator.AnimatorUpdateListener {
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
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS213S0200000_12 aUListenerS213S0200000_12, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aUListenerS213S0200000_12.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.setMarginStart(((Integer) animatedValue).intValue());
        AppCompatImageView appCompatImageView = ((CreatorFeedbackEntryLayoutUI) aUListenerS213S0200000_12.l1).mCreatorFeedbackEntranceIcon;
        if (appCompatImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatImageView, (FrameLayout.LayoutParams) aUListenerS213S0200000_12.l0);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS213S0200000_12 aUListenerS213S0200000_12, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aUListenerS213S0200000_12.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.setMarginStart(((Integer) animatedValue).intValue());
        AppCompatImageView appCompatImageView = ((CreatorFeedbackEntryLayoutUI) aUListenerS213S0200000_12.l1).mCreatorFeedbackEntranceIcon;
        if (appCompatImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatImageView, (FrameLayout.LayoutParams) aUListenerS213S0200000_12.l0);
        }
    }

    public AUListenerS213S0200000_12(FrameLayout.LayoutParams layoutParams, CreatorFeedbackEntryLayoutUI creatorFeedbackEntryLayoutUI, int i) {
        this.$t = i;
        this.l0 = layoutParams;
        this.l1 = creatorFeedbackEntryLayoutUI;
    }
}
