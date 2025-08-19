package Y;

import X.AnonymousClass0861;
import X.C08GV;
import X.InterfaceC192314105l;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.animation.ArgbEvaluatorCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.anchor.StickerFeedsAnchor;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.NewUpdatedTeenGuideDialogV2;
import com.ss.android.ugc.aweme.fund.redpacket.spring.widget.RedPacketAudioAnimView;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class AUListenerS22S0101000_4 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i1;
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
            case 11:
                onAnimationUpdate$11(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS22S0101000_4 aUListenerS22S0101000_4, ValueAnimator valueAnimator) {
        float f;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        int i = aUListenerS22S0101000_4.i1;
        int i2 = (int) (i - (i * animatedFraction));
        C08GV c08gv = (C08GV) aUListenerS22S0101000_4.l0;
        View view = c08gv.a;
        if (c08gv.b) {
            f = i2;
        } else {
            f = animatedFraction * (-i);
        }
        view.setTranslationY(f);
    }

    public static final void onAnimationUpdate$1(AUListenerS22S0101000_4 aUListenerS22S0101000_4, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((View) aUListenerS22S0101000_4.l0).setTranslationY(aUListenerS22S0101000_4.i1 * (1 - it.getAnimatedFraction()));
    }

    public static final void onAnimationUpdate$11(AUListenerS22S0101000_4 aUListenerS22S0101000_4, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        float animatedFraction = animation.getAnimatedFraction();
        int i = aUListenerS22S0101000_4.i1;
        ((View) aUListenerS22S0101000_4.l0).setTranslationY((int) (i - (i * animatedFraction)));
    }

    public static final void onAnimationUpdate$3(AUListenerS22S0101000_4 aUListenerS22S0101000_4, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((View) aUListenerS22S0101000_4.l0).setTranslationY(aUListenerS22S0101000_4.i1 * (1 - it.getAnimatedFraction()));
    }

    public static final void onAnimationUpdate$5(AUListenerS22S0101000_4 aUListenerS22S0101000_4, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((View) aUListenerS22S0101000_4.l0).setTranslationY(aUListenerS22S0101000_4.i1 * it.getAnimatedFraction());
    }

    public static final void onAnimationUpdate$6(AUListenerS22S0101000_4 aUListenerS22S0101000_4, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((View) aUListenerS22S0101000_4.l0).setTranslationY(aUListenerS22S0101000_4.i1 * (1 - it.getAnimatedFraction()));
    }

    public static final void onAnimationUpdate$10(AUListenerS22S0101000_4 aUListenerS22S0101000_4, ValueAnimator animation) {
        View view;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        InterfaceC192314105l interfaceC192314105l = (InterfaceC192314105l) aUListenerS22S0101000_4.l0;
        int i = aUListenerS22S0101000_4.i1;
        if (interfaceC192314105l != null && (view = interfaceC192314105l.getView()) != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = (int) (fFloatValue * i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(interfaceC192314105l.getView(), layoutParams);
        }
    }

    public static final void onAnimationUpdate$8(AUListenerS22S0101000_4 aUListenerS22S0101000_4, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        LayoutParamExtensionsKt.LIZLLL((View) aUListenerS22S0101000_4.l0, (int) (aUListenerS22S0101000_4.i1 * fFloatValue));
        ((View) aUListenerS22S0101000_4.l0).setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$9(AUListenerS22S0101000_4 aUListenerS22S0101000_4, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        LayoutParamExtensionsKt.LIZLLL((View) aUListenerS22S0101000_4.l0, (int) (aUListenerS22S0101000_4.i1 * fFloatValue));
        ((View) aUListenerS22S0101000_4.l0).setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$2(AUListenerS22S0101000_4 aUListenerS22S0101000_4, ValueAnimator animation) {
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        DmtTextView dmtTextView = ((StickerFeedsAnchor) aUListenerS22S0101000_4.l0).U;
        if (dmtTextView != null && dmtTextView.getVisibility() == 0) {
            DmtTextView dmtTextView2 = ((StickerFeedsAnchor) aUListenerS22S0101000_4.l0).U;
            ViewGroup.LayoutParams layoutParams = dmtTextView2.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                i = marginLayoutParams.leftMargin;
            } else {
                i = 0;
            }
            ((StickerFeedsAnchor) aUListenerS22S0101000_4.l0).getClass();
            AnonymousClass0861.LIZ(dmtTextView2, i, (int) ((aUListenerS22S0101000_4.i1 * (1.0f - fFloatValue)) - 0), DimensUtilKt.getDp(4), 4);
            ((StickerFeedsAnchor) aUListenerS22S0101000_4.l0).U.setAlpha(fFloatValue);
            ((StickerFeedsAnchor) aUListenerS22S0101000_4.l0).U.requestLayout();
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS22S0101000_4 aUListenerS22S0101000_4, ValueAnimator it) {
        Activity activity;
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        NewUpdatedTeenGuideDialogV2 newUpdatedTeenGuideDialogV2 = (NewUpdatedTeenGuideDialogV2) aUListenerS22S0101000_4.l0;
        int i = aUListenerS22S0101000_4.i1;
        try {
            Context context = newUpdatedTeenGuideDialogV2.getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            if (activity == null || !activity.isDestroyed()) {
                Integer numEvaluate = ArgbEvaluatorCompat.getInstance().evaluate(animatedFraction, Integer.valueOf(i), (Integer) 0);
                Window window = newUpdatedTeenGuideDialogV2.getWindow();
                if (window != null) {
                    Intrinsics.checkNotNull(numEvaluate);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, numEvaluate.intValue());
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.tee.ui.di.NewUpdatedTeenGuideDialogV2$createExitAnimation$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void onAnimationUpdate$7(AUListenerS22S0101000_4 aUListenerS22S0101000_4, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        RedPacketAudioAnimView redPacketAudioAnimView = (RedPacketAudioAnimView) aUListenerS22S0101000_4.l0;
        Object objEvaluate = redPacketAudioAnimView.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(aUListenerS22S0101000_4.i1), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((RedPacketAudioAnimView) aUListenerS22S0101000_4.l0).getContext(), R.color.__res_0x7f060ebf)));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        redPacketAudioAnimView.q = ((Integer) objEvaluate).intValue();
        ((RedPacketAudioAnimView) aUListenerS22S0101000_4.l0).invalidate();
    }

    public AUListenerS22S0101000_4(int i, Object obj, int i2) {
        this.$t = i2;
        this.i1 = i;
        this.l0 = obj;
    }
}
