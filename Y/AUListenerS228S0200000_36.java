package Y;

import X.C1740710vI2;
import X.C1749930vWu;
import X.C1812460x9l;
import X.C1814120xCR;
import X.C1826770xWq;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.effect.panel.XrBottomPanelWrapper;
import com.bytedance.android.xr.fusion.AvCallPanelContainer;
import com.bytedance.android.xr.fusion.AvCallViewDelegate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.creatorfeedback.CreatorFeedbackEntryLayoutUI;
import com.ss.android.ugc.aweme.im.sdk.share.landscapepanel.SideSlipDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.widget.bottomtoast.BottomToast;
import com.ss.android.ugc.aweme.im.sdk.widget.bottomtoast.ScrollLayout;
import com.ss.android.ugc.aweme.im.service.share.IBottomToast;
import com.ss.android.ugc.aweme.sticker.favorite.FavoriteSticker;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.view.style.StyleView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class AUListenerS228S0200000_36 implements ValueAnimator.AnimatorUpdateListener {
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
            case 12:
                onAnimationUpdate$12(this, valueAnimator);
                break;
            case 13:
                onAnimationUpdate$13(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$11(AUListenerS228S0200000_36 aUListenerS228S0200000_36, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aUListenerS228S0200000_36.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((FavoriteSticker) aUListenerS228S0200000_36.l1).n, (ViewGroup.LayoutParams) aUListenerS228S0200000_36.l0);
    }

    public static final void onAnimationUpdate$12(AUListenerS228S0200000_36 aUListenerS228S0200000_36, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aUListenerS228S0200000_36.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((FavoriteSticker) aUListenerS228S0200000_36.l1).n, (ViewGroup.LayoutParams) aUListenerS228S0200000_36.l0);
    }

    public static final void onAnimationUpdate$13(AUListenerS228S0200000_36 aUListenerS228S0200000_36, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aUListenerS228S0200000_36.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        StyleView styleView = ((C1826770xWq) aUListenerS228S0200000_36.l1).n;
        if (styleView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("likeOval");
            styleView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(styleView, (ViewGroup.LayoutParams) aUListenerS228S0200000_36.l0);
    }

    public static final void onAnimationUpdate$3(AUListenerS228S0200000_36 aUListenerS228S0200000_36, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        float animatedFraction = animation.getAnimatedFraction();
        ((AvCallViewDelegate) aUListenerS228S0200000_36.l0).LJJJJ().setTranslationY(((AvCallViewDelegate) aUListenerS228S0200000_36.l0).LJJJJ().getHeight() * animatedFraction);
        if (animatedFraction == 1.0f) {
            Function0 function0 = (Function0) aUListenerS228S0200000_36.l1;
            if (function0 != null) {
                function0.invoke();
            }
            ((AvCallViewDelegate) aUListenerS228S0200000_36.l0).LJJIIZI(false, true);
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS228S0200000_36 aUListenerS228S0200000_36, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aUListenerS228S0200000_36.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        View view = ((CreatorFeedbackEntryLayoutUI) aUListenerS228S0200000_36.l1).mViewBgPrimary;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, (ViewGroup.LayoutParams) aUListenerS228S0200000_36.l0);
        }
    }

    public static final void onAnimationUpdate$7(AUListenerS228S0200000_36 aUListenerS228S0200000_36, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aUListenerS228S0200000_36.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        View view = ((CreatorFeedbackEntryLayoutUI) aUListenerS228S0200000_36.l1).mViewBgPrimary;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, (ViewGroup.LayoutParams) aUListenerS228S0200000_36.l0);
        }
    }

    public static final void onAnimationUpdate$8(AUListenerS228S0200000_36 aUListenerS228S0200000_36, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aUListenerS228S0200000_36.l0;
        Context context = ((SideSlipDialogFragment) aUListenerS228S0200000_36.l1).getContext();
        if (context == null) {
            context = C1740710vI2.LIZJ();
        }
        layoutParams.height = (int) (C1749930vWu.LIZIZ(context, 52.0f) * fFloatValue);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((SideSlipDialogFragment) aUListenerS228S0200000_36.l1).getSelectMemberHeadListView(), (ViewGroup.LayoutParams) aUListenerS228S0200000_36.l0);
    }

    public static final void onAnimationUpdate$9(AUListenerS228S0200000_36 aUListenerS228S0200000_36, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aUListenerS228S0200000_36.l0;
        Context context = ((SideSlipDialogFragment) aUListenerS228S0200000_36.l1).getContext();
        if (context == null) {
            context = C1740710vI2.LIZJ();
        }
        layoutParams.height = (int) (C1749930vWu.LIZIZ(context, 52.0f) * fFloatValue);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((SideSlipDialogFragment) aUListenerS228S0200000_36.l1).getSelectMemberHeadListView(), (ViewGroup.LayoutParams) aUListenerS228S0200000_36.l0);
    }

    public static final void onAnimationUpdate$0(AUListenerS228S0200000_36 aUListenerS228S0200000_36, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        XrBottomPanelWrapper xrBottomPanelWrapper = (XrBottomPanelWrapper) aUListenerS228S0200000_36.l0;
        View view = xrBottomPanelWrapper.LJIIIIZZ;
        if (view != null) {
            view.setTranslationY(xrBottomPanelWrapper.LIZLLL() * fFloatValue);
        }
        if (fFloatValue == 1.0f) {
            ((XrBottomPanelWrapper) aUListenerS228S0200000_36.l0).LJII = null;
            View view2 = ((XrBottomPanelWrapper) aUListenerS228S0200000_36.l0).LJIIIIZZ;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            ((Function0) aUListenerS228S0200000_36.l1).invoke();
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS228S0200000_36 aUListenerS228S0200000_36, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C1812460x9l) aUListenerS228S0200000_36.l0).LJII;
        if (view != null) {
            view.setTranslationY(C1814120xCR.LIZ(266).intValue() * fFloatValue);
        }
        if (fFloatValue == 1.0f) {
            ((C1812460x9l) aUListenerS228S0200000_36.l0).LJIIIZ = null;
            View view2 = ((C1812460x9l) aUListenerS228S0200000_36.l0).LJII;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            ((Function0) aUListenerS228S0200000_36.l1).invoke();
        }
    }

    public static final void onAnimationUpdate$10(AUListenerS228S0200000_36 aUListenerS228S0200000_36, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        try {
            IBottomToast.ShareFloatingAnimator shareFloatingAnimator = (IBottomToast.ShareFloatingAnimator) aUListenerS228S0200000_36.l0;
            int i = (int) (shareFloatingAnimator.LJI + ((shareFloatingAnimator.LJII - r2) * fFloatValue));
            BottomToast bottomToast = (BottomToast) aUListenerS228S0200000_36.l1;
            bottomToast.LJFF.y = i;
            ViewGroup.MarginLayoutParams marginLayoutParams = bottomToast.LJII;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = i;
            }
            ScrollLayout scrollLayout = bottomToast.LIZLLL;
            float f = shareFloatingAnimator.LJ;
            scrollLayout.setTranslationY(f + ((shareFloatingAnimator.LJFF - f) * fFloatValue));
            View view = ((BottomToast) aUListenerS228S0200000_36.l1).LIZJ;
            IBottomToast.ShareFloatingAnimator shareFloatingAnimator2 = (IBottomToast.ShareFloatingAnimator) aUListenerS228S0200000_36.l0;
            float f2 = shareFloatingAnimator2.LIZIZ;
            view.setAlpha(f2 + ((shareFloatingAnimator2.LIZJ - f2) * fFloatValue));
            ((BottomToast) aUListenerS228S0200000_36.l1).LJIIIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.w.bot8.BottomToast$setEnterAnimator$1", "onAnimationUpdate", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS228S0200000_36 aUListenerS228S0200000_36, ValueAnimator it) {
        View view;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (fFloatValue == 1.0f && (view = ((C1812460x9l) aUListenerS228S0200000_36.l0).LJII) != null) {
            view.setVisibility(0);
        }
        View view2 = ((C1812460x9l) aUListenerS228S0200000_36.l0).LJII;
        if (view2 != null) {
            view2.setTranslationY(C1814120xCR.LIZ(266).intValue() * fFloatValue);
        }
        if (fFloatValue == 0.0f) {
            ((C1812460x9l) aUListenerS228S0200000_36.l0).LJIIIIZZ = null;
            ((Function0) aUListenerS228S0200000_36.l1).invoke();
            ((C1812460x9l) aUListenerS228S0200000_36.l0).LJIIJ.invoke();
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS228S0200000_36 aUListenerS228S0200000_36, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        float animatedFraction = animation.getAnimatedFraction();
        ((AvCallViewDelegate) aUListenerS228S0200000_36.l0).LJJJJ().setTranslationY(((AvCallViewDelegate) aUListenerS228S0200000_36.l0).LJJJJ().getHeight() * (1 - animatedFraction));
        if (animatedFraction == 1.0f) {
            Function0 function0 = (Function0) aUListenerS228S0200000_36.l1;
            if (function0 != null) {
                function0.invoke();
            }
            ((AvCallViewDelegate) aUListenerS228S0200000_36.l0).LJJIIZI(true, true);
            AvCallPanelContainer avCallPanelContainer = ((AvCallViewDelegate) aUListenerS228S0200000_36.l0).A;
            if (avCallPanelContainer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
                avCallPanelContainer = null;
            }
            avCallPanelContainer.LJJIJIL(1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onAnimationUpdate$5(Y.AUListenerS228S0200000_36 r8, android.animation.ValueAnimator r9) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AUListenerS228S0200000_36.onAnimationUpdate$5(Y.AUListenerS228S0200000_36, android.animation.ValueAnimator):void");
    }

    public AUListenerS228S0200000_36(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AUListenerS228S0200000_36(AvCallViewDelegate avCallViewDelegate, AvCallViewDelegate avCallViewDelegate2, Function0<Unit> function0, Effect effect) {
        this.$t = effect;
        this.l0 = avCallViewDelegate;
        this.l1 = avCallViewDelegate2;
    }
}
