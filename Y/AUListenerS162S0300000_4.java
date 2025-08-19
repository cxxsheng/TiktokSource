package Y;

import X.C2200908d2;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter;
import com.ss.android.ugc.aweme.invite.multiselect.FamiliarInviteRecommendUserViewHolder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes45.dex */
public class AUListenerS162S0300000_4 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS162S0300000_4 aUListenerS162S0300000_4, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aUListenerS162S0300000_4.l0;
        if (!booleanRef.element && fFloatValue > 0.3d) {
            booleanRef.element = true;
            ((BaseFeedImShareGuidePresenter) aUListenerS162S0300000_4.l1).bindCoinIcon(false);
        }
        View view = (View) aUListenerS162S0300000_4.l2;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS162S0300000_4 aUListenerS162S0300000_4, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((FamiliarInviteRecommendUserViewHolder) aUListenerS162S0300000_4.l0).s2(fFloatValue);
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aUListenerS162S0300000_4.l1;
        if (booleanRef.element && fFloatValue < 0.0f) {
            booleanRef.element = false;
            ((DmtTextView) aUListenerS162S0300000_4.l2).setText("");
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS162S0300000_4 aUListenerS162S0300000_4, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        if (!((Ref.BooleanRef) aUListenerS162S0300000_4.l0).element && iIntValue != 0) {
            FrameLayout frameLayout = ((C2200908d2) aUListenerS162S0300000_4.l1).p;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            ((Ref.BooleanRef) aUListenerS162S0300000_4.l0).element = true;
        }
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aUListenerS162S0300000_4.l2;
        if (layoutParams != null) {
            layoutParams.height = iIntValue;
        }
        FrameLayout frameLayout2 = ((C2200908d2) aUListenerS162S0300000_4.l1).p;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
        }
    }

    public AUListenerS162S0300000_4(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
