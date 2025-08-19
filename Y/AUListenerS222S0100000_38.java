package Y;

import X.C10UV;
import X.C10ZV;
import X.C19439110ug;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.widget.FeedFollowUserBtn;
import com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.fansshake.FansShakeView;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class AUListenerS222S0100000_38 implements ValueAnimator.AnimatorUpdateListener {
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
        }
    }

    public AUListenerS222S0100000_38(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$2(AUListenerS222S0100000_38 aUListenerS222S0100000_38, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((C10UV) aUListenerS222S0100000_38.l0).scrollTo(0, ((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$0(AUListenerS222S0100000_38 aUListenerS222S0100000_38, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams buttonLayoutParams = ((FeedFollowUserBtn) aUListenerS222S0100000_38.l0).getButtonLayoutParams();
        buttonLayoutParams.width = iIntValue;
        ((FeedFollowUserBtn) aUListenerS222S0100000_38.l0).setButtonLayoutParams(buttonLayoutParams);
    }

    public static final void onAnimationUpdate$1(AUListenerS222S0100000_38 aUListenerS222S0100000_38, ValueAnimator valueAnimator) {
        FansShakeView fansShakeView = (FansShakeView) aUListenerS222S0100000_38.l0;
        fansShakeView.c.getLayoutParams().width = (((Integer) valueAnimator.getAnimatedValue()).intValue() * fansShakeView.o) / 100;
        fansShakeView.c.requestLayout();
    }

    public static final void onAnimationUpdate$4(AUListenerS222S0100000_38 aUListenerS222S0100000_38, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FollowUserButton mFollowBtn = ((C19439110ug) aUListenerS222S0100000_38.l0).getMFollowBtn();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        if (mFollowBtn != null) {
            mFollowBtn.getLayoutParams().width = iIntValue;
            mFollowBtn.requestLayout();
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS222S0100000_38 aUListenerS222S0100000_38, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ConstraintLayout mApproveAndRefuseLayout = ((C19439110ug) aUListenerS222S0100000_38.l0).getMApproveAndRefuseLayout();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        if (mApproveAndRefuseLayout != null) {
            mApproveAndRefuseLayout.getLayoutParams().width = iIntValue;
            mApproveAndRefuseLayout.requestLayout();
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS222S0100000_38 aUListenerS222S0100000_38, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams buttonLayoutParams = ((FollowUserBtn) aUListenerS222S0100000_38.l0).getButtonLayoutParams();
        buttonLayoutParams.width = iIntValue;
        ((FollowUserBtn) aUListenerS222S0100000_38.l0).setButtonLayoutParams(buttonLayoutParams);
    }

    public static final void onAnimationUpdate$7(AUListenerS222S0100000_38 aUListenerS222S0100000_38, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams buttonLayoutParams = ((FollowUserBtn) aUListenerS222S0100000_38.l0).getButtonLayoutParams();
        buttonLayoutParams.width = iIntValue;
        ((FollowUserBtn) aUListenerS222S0100000_38.l0).setButtonLayoutParams(buttonLayoutParams);
    }

    public static final void onAnimationUpdate$3(AUListenerS222S0100000_38 aUListenerS222S0100000_38, ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        try {
            C10ZV c10zv = (C10ZV) aUListenerS222S0100000_38.l0;
            if (c10zv.l.equals(c10zv.f3932J)) {
                ((C10ZV) aUListenerS222S0100000_38.l0).LJFF(animatedFraction);
                return;
            }
            C10ZV c10zv2 = (C10ZV) aUListenerS222S0100000_38.l0;
            if (c10zv2.k.equals(c10zv2.f3932J)) {
                ((C10ZV) aUListenerS222S0100000_38.l0).LJII(animatedFraction);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.he.UserFollowBtnPresenter$5", "onAnimationUpdate", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }
}
