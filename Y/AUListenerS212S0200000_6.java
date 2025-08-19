package Y;

import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.format.profile.FormatProfileDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.LinkDialog;
import com.bytedance.android.live.liveinteract.linkpanel.dialog.LinkPanelManageDialog;
import com.bytedance.android.live.livepkaudience.dialog.RevLinkDialog;
import com.bytedance.android.livesdk.interactivity.medialink.dialog.MediaLinkDialog;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.watchlater.quick.presenter.WatchLaterPageAnimationPresenter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes52.dex */
public class AUListenerS212S0200000_6 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void onAnimationUpdate$4(AUListenerS212S0200000_6 aUListenerS212S0200000_6, ValueAnimator valueAnimator) {
        ((LinkPanelManageDialog) aUListenerS212S0200000_6.l0).lambda$updateHeight$8((ViewGroup.LayoutParams) aUListenerS212S0200000_6.l1, valueAnimator);
    }

    public static final void onAnimationUpdate$5(AUListenerS212S0200000_6 aUListenerS212S0200000_6, ValueAnimator valueAnimator) {
        ((RevLinkDialog) aUListenerS212S0200000_6.l0).lambda$updateHeight$8((ViewGroup.LayoutParams) aUListenerS212S0200000_6.l1, valueAnimator);
    }

    public static final void onAnimationUpdate$6(AUListenerS212S0200000_6 aUListenerS212S0200000_6, ValueAnimator valueAnimator) {
        ((MediaLinkDialog) aUListenerS212S0200000_6.l0).lambda$updateHeight$8((ViewGroup.LayoutParams) aUListenerS212S0200000_6.l1, valueAnimator);
    }

    public static final void onAnimationUpdate$8(AUListenerS212S0200000_6 aUListenerS212S0200000_6, ValueAnimator valueAnimator) {
        ((LinkDialog) aUListenerS212S0200000_6.l0).lambda$updateHeight$8((ViewGroup.LayoutParams) aUListenerS212S0200000_6.l1, valueAnimator);
    }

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
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS212S0200000_6 aUListenerS212S0200000_6, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) aUListenerS212S0200000_6.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((ViewGroup.MarginLayoutParams) layoutParams).width = ((Integer) animatedValue).intValue();
        ConstraintLayout constraintLayout = ((FormatProfileDialog) aUListenerS212S0200000_6.l1).clButton;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clButton");
            constraintLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, (ConstraintLayout.LayoutParams) aUListenerS212S0200000_6.l0);
    }

    public static final void onAnimationUpdate$1(AUListenerS212S0200000_6 aUListenerS212S0200000_6, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) aUListenerS212S0200000_6.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((ViewGroup.MarginLayoutParams) layoutParams).width = ((Integer) animatedValue).intValue();
        ConstraintLayout constraintLayout = ((FormatProfileDialog) aUListenerS212S0200000_6.l1).clButtonFollowContainer;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clButtonFollowContainer");
            constraintLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, (ConstraintLayout.LayoutParams) aUListenerS212S0200000_6.l0);
    }

    public static final void onAnimationUpdate$2(AUListenerS212S0200000_6 aUListenerS212S0200000_6, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) aUListenerS212S0200000_6.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((ViewGroup.MarginLayoutParams) layoutParams).width = ((Integer) animatedValue).intValue();
        ConstraintLayout constraintLayout = ((FormatProfileDialog) aUListenerS212S0200000_6.l1).clButton;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clButton");
            constraintLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, (ConstraintLayout.LayoutParams) aUListenerS212S0200000_6.l0);
    }

    public static final void onAnimationUpdate$3(AUListenerS212S0200000_6 aUListenerS212S0200000_6, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) aUListenerS212S0200000_6.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((ViewGroup.MarginLayoutParams) layoutParams).width = ((Integer) animatedValue).intValue();
        ConstraintLayout constraintLayout = ((FormatProfileDialog) aUListenerS212S0200000_6.l1).clButtonFollowContainer;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clButtonFollowContainer");
            constraintLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, (ConstraintLayout.LayoutParams) aUListenerS212S0200000_6.l0);
    }

    public static final void onAnimationUpdate$7(AUListenerS212S0200000_6 aUListenerS212S0200000_6, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((DmtStatusView) aUListenerS212S0200000_6.l0).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams2.height = ((Integer) animatedValue).intValue();
        DmtStatusView statusView = ((WatchLaterPageAnimationPresenter) aUListenerS212S0200000_6.l1).getStatusView();
        if (statusView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(statusView, layoutParams2);
        }
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue2).intValue() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 250, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        View viewB0 = ((WatchLaterPageAnimationPresenter) aUListenerS212S0200000_6.l1).b0();
        if (viewB0 != null) {
            viewB0.setTranslationY(iIntValue);
        }
    }

    public AUListenerS212S0200000_6(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
