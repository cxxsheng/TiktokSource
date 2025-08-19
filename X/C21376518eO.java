package X;

import Y.AUListenerS174S0300000_44;
import Y.AUListenerS205S0100000_20;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.transition.ChangeBounds;
import android.transition.ChangeImageTransform;
import android.transition.Scene;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.AwemeSplashMask;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.view.BDASplashBlingRoundLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.animatorkit.animator.RangeFloatAnimator;
import com.ss.android.ugc.aweme.ad.base.animatorkit.animator.RangeIntAnimator;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.uikit.animator.CubicBezierInterpolator;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS267S0300000_44;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18eO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21376518eO extends AbstractC21352718aY {
    @Override // X.AbstractC21352718aY
    public final String LJ() {
        return "DefaultTransitAnime";
    }

    public final AwemeSplashInfo.ClickArea LJIIL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null) {
            return splashInfo.getClickArea();
        }
        return null;
    }

    @Override // X.AbstractC21352718aY
    public final boolean LJFF(C18Y5 styleContext) {
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        Context context = styleContext.LIZ.getContext();
        if (!(context instanceof Activity)) {
            context = null;
        }
        AwemeSplashInfo.ClickArea clickAreaLJIIL = LJIIL(styleContext.LIZIZ);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(styleContext.LIZ, R.id.iw5);
        InterfaceC21376618eP interfaceC21376618ePLJIILL = SplashAdServices.getSplashServiceV2().LJIILL();
        if (context != null && clickAreaLJIIL != null && clickAreaLJIIL.getStyleEdition() != 0 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && interfaceC21376618ePLJIILL != null) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC21352718aY
    public final boolean LJIIIIZZ(C18Y5 styleContext) {
        Activity activity;
        ViewGroup viewGroup;
        BDASplashBlingRoundLayout bDASplashBlingRoundLayout;
        final InterfaceC21376618eP interfaceC21376618ePLJIILL;
        final AwemeSplashInfo.ClickArea clickAreaLJIIL;
        Rect rect;
        AwemeSplashInfo.ClickArea clickAreaLJIIL2;
        ValueAnimator valueAnimator;
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        Context context = styleContext.LIZ.getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity == null || (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(styleContext.LIZ, R.id.iw5)) == null || (bDASplashBlingRoundLayout = (BDASplashBlingRoundLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.bpb)) == null || (interfaceC21376618ePLJIILL = SplashAdServices.getSplashServiceV2().LJIILL()) == null) {
            return false;
        }
        Rect rectLJIJ = interfaceC21376618ePLJIILL.LJIJ(new C2234208iP(false, false));
        if (rectLJIJ.width() <= 0 || rectLJIJ.height() <= 0 || (clickAreaLJIIL = LJIIL(styleContext.LIZIZ)) == null) {
            return false;
        }
        boolean zLJJLIIIJLLLLLLLZ = CommonAdDataBaseUtils.LJJLIIIJLLLLLLLZ(styleContext.LIZIZ);
        if (zLJJLIIIJLLLLLLLZ) {
            int iHeight = (rectLJIJ.height() - UnitUtils.dp2px(28.0d)) / 2;
            int iDp2px = UnitUtils.dp2px(8.0d);
            rect = new Rect();
            rect.right = rectLJIJ.right - iDp2px;
            rect.left = (rectLJIJ.right - UnitUtils.dp2px(80.0d)) - iDp2px;
            rect.top = rectLJIJ.top + iHeight;
            rect.bottom = rectLJIJ.bottom - iHeight;
        } else {
            rect = rectLJIJ;
        }
        Aweme aweme = styleContext.LIZIZ;
        AwemeSplashMask awemeSplashMask = styleContext.LIZ;
        if (AnonymousClass0125.LIZ && (clickAreaLJIIL2 = LJIIL(aweme)) != null) {
            ArrayList arrayList = new ArrayList();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(awemeSplashMask, R.id.yqh);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(awemeSplashMask, R.id.iv5).setVisibility(8);
            arrayList.add(C1365060lW9.LIZJ(rect, bDASplashBlingRoundLayout, awemeSplashMask));
            if (CommonAdDataBaseUtils.LJJZZI(aweme) && CommonAdDataBaseUtils.LJLJJLL(aweme)) {
                bDASplashBlingRoundLayout.setButtonColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(CommonAdDataBaseUtils.LJIIJ(aweme)));
            } else {
                String backgroundColor = clickAreaLJIIL2.getBackgroundColor();
                Context context2 = awemeSplashMask.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                RangeIntAnimator rangeIntAnimator = new RangeIntAnimator(new int[]{C21342318Xi.LJIIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(awemeSplashMask.getContext(), R.color.__res_0x7f060572), backgroundColor), LJIIJ(context2, aweme)}, new ALambdaS904S0100000_20(bDASplashBlingRoundLayout, 84));
                ArgbEvaluator argbEvaluator = new ArgbEvaluator();
                Animator animator = rangeIntAnimator.LIZIZ;
                if ((animator instanceof ValueAnimator) && (valueAnimator = (ValueAnimator) animator) != null) {
                    valueAnimator.setEvaluator(argbEvaluator);
                }
                arrayList.add(rangeIntAnimator);
            }
            RangeFloatAnimator rangeFloatAnimator = new RangeFloatAnimator(new float[]{LJIIJJI(bDASplashBlingRoundLayout, aweme) / 2.0f, UnitUtils.dp2px(2.0d)}, new ALambdaS904S0100000_20(bDASplashBlingRoundLayout, 85));
            rangeFloatAnimator.LIZIZ.setInterpolator(new CubicBezierInterpolator());
            arrayList.add(rangeFloatAnimator);
            if (clickAreaLJIIL2.getBorderWidth() > 0.0f && !TextUtils.isEmpty(clickAreaLJIIL2.getBorderColor())) {
                arrayList.add(new RangeFloatAnimator(new float[]{UnitUtils.dp2px(clickAreaLJIIL2.getBorderWidth()), 0.0f}, new ALambdaS267S0300000_44(bDASplashBlingRoundLayout, clickAreaLJIIL2, awemeSplashMask, 1)));
            }
            C1358420lLR c1358420lLRLIZ = C1358410lLQ.LIZ();
            c1358420lLRLIZ.getClass();
            C1358360lLL c1358360lLL = new C1358360lLL(c1358420lLRLIZ.LIZLLL, arrayList, c1358420lLRLIZ.LJ);
            c1358360lLL.LIZ(430L);
            c1358360lLL.LJFF = new ALambdaS928S0100000_44(interfaceC21376618ePLJIILL, 9);
            c1358360lLL.LJII = new ALambdaS928S0100000_44(interfaceC21376618ePLJIILL, 10);
            Animator animatorLIZJ = c1358360lLL.LIZJ();
            if (animatorLIZJ != null) {
                animatorLIZJ.start();
            }
            return true;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Object systemService = activity.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        float f = displayMetrics.density;
        Rect rect2 = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), rect2);
        Scene sceneForLayout = Scene.getSceneForLayout(viewGroup, R.layout.__res_0x7f0d2105, activity);
        final ViewGroup sceneRoot = sceneForLayout.getSceneRoot();
        ViewGroup.LayoutParams layoutParams = sceneRoot.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (zLJJLIIIJLLLLLLLZ) {
            marginLayoutParams.setMargins(rectLJIJ.right - ((int) (86 * f)), 0, 0, (rect2.bottom - rectLJIJ.bottom) + ((int) (12 * f)));
            marginLayoutParams.height = (int) (28 * f);
            marginLayoutParams.width = (int) (80 * f);
        } else {
            marginLayoutParams.setMargins(rectLJIJ.left, 0, 0, rect2.bottom - rectLJIJ.bottom);
            marginLayoutParams.height = rectLJIJ.height();
            marginLayoutParams.width = rectLJIJ.width();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(sceneRoot, marginLayoutParams);
        final Aweme aweme2 = styleContext.LIZIZ;
        final Activity activity2 = activity;
        sceneForLayout.setEnterAction(new Runnable() { // from class: X.18eL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(sceneRoot, R.id.bpb);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                BDASplashBlingRoundLayout bDASplashBlingRoundLayout2 = (BDASplashBlingRoundLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                C21376518eO c21376518eO = this;
                Aweme aweme3 = aweme2;
                c21376518eO.getClass();
                if (CommonAdDataBaseUtils.LJJZZI(aweme3) && CommonAdDataBaseUtils.LJLJJLL(aweme3)) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    bDASplashBlingRoundLayout2.setButtonColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(CommonAdDataBaseUtils.LJIIJ(aweme2)));
                } else {
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(C21342318Xi.LJIIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity2, R.color.__res_0x7f060572), clickAreaLJIIL.getBackgroundColor()), this.LJIIJ(activity2, aweme2));
                    valueAnimatorOfInt.setDuration(430L);
                    valueAnimatorOfInt.setEvaluator(new ArgbEvaluator());
                    valueAnimatorOfInt.addUpdateListener(new AUListenerS205S0100000_20(bDASplashBlingRoundLayout2, 18));
                    valueAnimatorOfInt.start();
                }
                Activity activity3 = activity2;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.LJIIJJI(bDASplashBlingRoundLayout2, aweme2) / 2.0f, C2198208cb.LIZIZ(activity3, activity3.getResources().getDimension(R.dimen.__res_0x7f070ad2)));
                valueAnimatorOfFloat.setDuration(430L);
                valueAnimatorOfFloat.setInterpolator(new CubicBezierInterpolator());
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS205S0100000_20(bDASplashBlingRoundLayout2, 19));
                valueAnimatorOfFloat.start();
                if (CommonAdDataBaseUtils.LJJZZI(aweme2) && clickAreaLJIIL.getBorderWidth() > 0.0f && !TextUtils.isEmpty(clickAreaLJIIL.getBorderColor())) {
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(C2198208cb.LIZIZ(activity2, clickAreaLJIIL.getBorderWidth()), 0.0f);
                    AwemeSplashInfo.ClickArea clickArea = clickAreaLJIIL;
                    Activity activity4 = activity2;
                    valueAnimatorOfFloat2.setDuration(430L);
                    valueAnimatorOfFloat2.addUpdateListener(new AUListenerS174S0300000_44(bDASplashBlingRoundLayout2, clickArea, activity4, 0));
                    valueAnimatorOfFloat2.start();
                }
                interfaceC21376618ePLJIILL.LJJIII();
            }
        });
        sceneForLayout.setExitAction(new Runnable() { // from class: X.18eR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                interfaceC21376618ePLJIILL.LJJIIJ();
            }
        });
        TransitionSet transitionSet = new TransitionSet();
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.setDuration(430L);
        TransitionSet transitionSetAddTransition = transitionSet.addTransition(changeBounds);
        ChangeImageTransform changeImageTransform = new ChangeImageTransform();
        changeImageTransform.setDuration(430L);
        TransitionManager.go(sceneForLayout, transitionSetAddTransition.addTransition(changeImageTransform));
        return true;
    }

    public final int LJIIJ(Context context, Aweme aweme) {
        if (SplashAdServices.LIZIZ().LIZ(aweme)) {
            return SplashAdServices.LIZIZ().LJ(aweme);
        }
        if (CommonAdDataBaseUtils.LJJLJ(aweme)) {
            if (CommonAdDataBaseUtils.LJJZ(aweme)) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06056f);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060570);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060571);
    }

    public final int LJIIJJI(ViewGroup viewGroup, Aweme aweme) {
        AwemeSplashInfo splashInfo;
        AwemeSplashInfo.ClickArea clickArea;
        int measuredHeight = viewGroup.getMeasuredHeight();
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null && (clickArea = splashInfo.getClickArea()) != null) {
            return Math.max(measuredHeight, (int) C2198208cb.LIZIZ(viewGroup.getContext(), clickArea.getButtonHeight()));
        }
        return measuredHeight;
    }
}
