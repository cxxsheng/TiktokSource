package X;

import Y.AUListenerS201S0100000_16;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.download.api.config.AbsDownloadStatusChangeListener;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.container.bottomsheet.QponDownloadStateButton;
import com.ss.android.ugc.aweme.bottomsheet.sheetview.AbsBottomSheetView;
import com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IAdViewPreloadService;
import com.ss.android.ugc.aweme.commercialize.uikit.RoundedFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0qWz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557780qWz extends FrameLayout implements InterfaceC1550590qLO {
    public InterfaceC1567420qmX a;
    public ImageView b;
    public C1553230qPe c;
    public C1557840qX5 d;
    public final ContextProviderFactory e;
    public IKitViewService f;
    public int g;
    public C1553090qPQ h;

    @Override // X.InterfaceC1550590qLO
    public C1557780qWz getView() {
        return this;
    }

    public final int getCurrentState() {
        return this.g;
    }

    public final IKitViewService getInstance() {
        return this.f;
    }

    public final C1553090qPQ getModel() {
        return this.h;
    }

    @Override // X.InterfaceC1550590qLO
    public /* bridge */ /* synthetic */ View getView() {
        getView();
        return this;
    }

    @Override // X.InterfaceC1550590qLO
    public final void onResume() {
        if (this.g == 3) {
            setStatusBarColor(-1);
        }
    }

    @Override // X.InterfaceC1550590qLO
    public final void show() {
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0qX1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Bundle bundle;
                C1553090qPQ model = this.a.getModel();
                if (model != null && (bundle = model.LIZJ) != null) {
                    bundle.remove("__x_session_id");
                }
                InterfaceC1567420qmX interfaceC1567420qmX = this.a.a;
                if (interfaceC1567420qmX != null) {
                    interfaceC1567420qmX.LIZ();
                }
            }
        });
    }

    @Override // X.InterfaceC1550590qLO
    public final void reset() {
        InterfaceC1567420qmX interfaceC1567420qmX = this.a;
        if (interfaceC1567420qmX != null) {
            interfaceC1567420qmX.show();
        }
        setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0601c5));
    }

    public final void setCurrentState(int i) {
        this.g = i;
    }

    public final void setInstance(IKitViewService iKitViewService) {
        this.f = iKitViewService;
    }

    @Override // X.InterfaceC1550590qLO
    public void setKitInstanceApi(IKitViewService iKitViewService) {
        this.f = iKitViewService;
    }

    public final void setModel(C1553090qPQ c1553090qPQ) {
        this.h = c1553090qPQ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1557780qWz(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new ContextProviderFactory();
        this.g = -1;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.con.bot2.qpo2", "com_ss_android_ugc_aweme_ad_container_bottomsheet_QponPopUpView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setStatusBarColor(int i) {
        Activity activity;
        Window window;
        Context context = getContext();
        Integer numValueOf = null;
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null) {
            numValueOf = Integer.valueOf(window.getStatusBarColor());
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), numValueOf, Integer.valueOf(i));
        valueAnimatorOfObject.addUpdateListener(new AUListenerS201S0100000_16(this, 8));
        valueAnimatorOfObject.setDuration(100L).setStartDelay(0L);
        valueAnimatorOfObject.start();
    }

    @Override // X.InterfaceC1550590qLO
    public final C1557780qWz LIZ(final C1553090qPQ model) {
        Object objCreateFailure;
        TextView textView;
        Intrinsics.checkNotNullParameter(model, "model");
        setId(R.id.u_6_res_0x7f0a8b58);
        SceneContextHookUtil.setViewInvokePoint(this, "com.ss.android.ugc.aweme.ad.container.bottomsheet.QponPopUpView.init()");
        this.h = model;
        try {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            IAdViewPreloadService iAdViewPreloadServiceLJ = AdViewPreloadServiceImpl.LJ();
            if (iAdViewPreloadServiceLJ != null) {
                iAdViewPreloadServiceLJ.LIZLLL(activity, R.layout.__res_0x7f0d2c2d, "FeedAd_QponPopUpView", this, true, 0);
                objCreateFailure = iAdViewPreloadServiceLJ.LIZLLL(activity, R.layout.__res_0x7f0d2c2c, "FeedAd_QponPopUpView", this, true, 0);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.con.bot2.qpo2", "in", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            View.inflate(getContext(), R.layout.__res_0x7f0d2c2d, this);
            View.inflate(getContext(), R.layout.__res_0x7f0d2c2c, this);
        }
        Bundle bundle = model.LIZJ;
        if (bundle == null) {
            bundle = new Bundle();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u_1_res_0x7f0a8b53);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            this.d = new C1557840qX5(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, bundle);
        }
        final C1557840qX5 c1557840qX5 = this.d;
        if (c1557840qX5 != null) {
            this.e.registerHolder(AbsDownloadStatusChangeListener.class, new AbsDownloadStatusChangeListener(c1557840qX5) { // from class: X.0qkc
                public final QponDownloadStateButton a;

                @Override // com.ss.android.download.api.config.AbsDownloadStatusChangeListener, com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onIdle() {
                    this.a.onIdle();
                }

                @Override // com.ss.android.download.api.config.AbsDownloadStatusChangeListener, com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
                    this.a.onDownloadFailed(downloadShortInfo);
                }

                @Override // com.ss.android.download.api.config.AbsDownloadStatusChangeListener, com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
                    this.a.onDownloadFinished(downloadShortInfo);
                }

                @Override // com.ss.android.download.api.config.AbsDownloadStatusChangeListener, com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onInstalled(DownloadShortInfo downloadShortInfo) {
                    this.a.onInstalled(downloadShortInfo);
                }

                {
                    this.a = (QponDownloadStateButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1557840qX5.LIZ, R.id.u_2_res_0x7f0a8b54);
                }

                @Override // com.ss.android.download.api.config.AbsDownloadStatusChangeListener, com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
                    this.a.onDownloadActive(downloadShortInfo, i);
                }

                @Override // com.ss.android.download.api.config.AbsDownloadStatusChangeListener, com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) {
                    this.a.onDownloadPaused(downloadShortInfo, i);
                }

                @Override // com.ss.android.download.api.config.AbsDownloadStatusChangeListener, com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
                    Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
                    this.a.onDownloadStart(downloadModel, downloadController);
                }
            });
        }
        String string = bundle.getString("qpon_landing_label_url");
        if (string != null && string.length() != 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u_7_res_0x7f0a8b59);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                this.c = new C1553230qPe(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, bundle);
            }
            C1553230qPe c1553230qPe = this.c;
            if (c1553230qPe != null) {
                String string2 = bundle.getString("bonus_text");
                c1553230qPe.LIZJ = string2;
                if (string2 != null && string2.length() != 0 && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1553230qPe.LIZ, R.id.u_5_res_0x7f0a8b57)) != null) {
                    textView.setText(string2);
                }
            }
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0qmF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int screenHeight;
                Object obj;
                InterfaceC1567420qmX interfaceC1567420qmX;
                RifleLoaderBuilder rifleLoaderBulider;
                ContextProviderFactory contextProviderFactory;
                View view;
                C1EF8 c1ef8;
                List<AbstractC2281471EBq> stateChangeCallbackList;
                C1EF8 c1ef82;
                Map<String, Object> map;
                final C1557780qWz c1557780qWz = this.a;
                C1553090qPQ c1553090qPQ = model;
                c1557780qWz.getClass();
                Bundle bundle2 = c1553090qPQ.LIZJ;
                if (bundle2 == null) {
                    bundle2 = new Bundle();
                }
                Context context2 = c1557780qWz.getContext();
                if (context2 instanceof Activity) {
                    screenHeight = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context2).getWindow()).getHeight() - c1553090qPQ.LJIIJ;
                } else {
                    screenHeight = ScreenUtils.getScreenHeight(context2) + C853520XTn.LIZJ();
                }
                float f = c1553090qPQ.LJIIL;
                if (f <= 0.0f || f >= 1.0f) {
                    c1553090qPQ.LJIIL = 0.18f;
                }
                int i = (int) (screenHeight * (1 - c1553090qPQ.LJIIL));
                C1554480qRf c1554480qRf = c1553090qPQ.LJ;
                if (c1554480qRf != null && (map = c1554480qRf.LIZLLL) != null) {
                    map.put("hideNavBar", 1);
                }
                String strLIZ = C1554450qRc.LIZ(c1553090qPQ.LIZ, bundle2, c1553090qPQ.LJ);
                if (strLIZ == null) {
                    strLIZ = c1553090qPQ.LIZIZ;
                }
                bundle2.putBoolean("hide_web_button", false);
                C1567320qmN c1567320qmN = new C1567320qmN();
                c1567320qmN.LIZ.LIZ = 1;
                int iLIZJ = C853520XTn.LIZJ();
                C1567270qmI c1567270qmI = c1567320qmN.LIZ;
                c1567270qmI.LIZLLL = iLIZJ;
                c1567270qmI.LIZJ = i;
                c1567270qmI.LIZIZ = false;
                c1567270qmI.LJII = false;
                if (strLIZ == null) {
                    strLIZ = "";
                }
                c1567320qmN.LIZIZ.LIZIZ = strLIZ;
                C1567340qmP c1567340qmP = c1567320qmN.LIZJ;
                c1567340qmP.LIZ = false;
                c1567340qmP.LIZIZ = false;
                c1567340qmP.LIZJ = false;
                c1567320qmN.LIZ.LJIIIIZZ = 1.1f;
                C1567350qmQ c1567350qmQLIZ = c1567320qmN.LIZ();
                Context context3 = c1557780qWz.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                C1567300qmL c1567300qmL = new C1567300qmL(context3, c1567350qmQLIZ);
                C08MJ c08mj = c1553090qPQ.LJIIJJI;
                AbsBottomSheetView absBottomSheetView = c1567300qmL.LIZJ;
                String str = null;
                if ((absBottomSheetView instanceof C1EF8) && (c1ef82 = (C1EF8) absBottomSheetView) != null) {
                    c1ef82.setTitleBarListener(c08mj);
                }
                new AbsDownloadStatusBarProvider() { // from class: X.0qX2
                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider
                    public final String getClickTag() {
                        return "";
                    }

                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider
                    public final TextView getStatusBarTextView() {
                        return null;
                    }

                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider
                    public final ViewGroup getStatusBarContainer() {
                        C1557840qX5 c1557840qX52 = c1557780qWz.d;
                        if (c1557840qX52 != null) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1557840qX52.LIZ, R.id.u_1_res_0x7f0a8b53);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                            return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        }
                        return null;
                    }
                };
                AbstractC2281471EBq abstractC2281471EBq = new AbstractC2281471EBq() { // from class: X.0qX0
                    @Override // X.AbstractC2281471EBq
                    public final void LIZ(View bottomSheet, float f2) {
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        c1557780qWz.onJsbEvent("onDragging", new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("slideOffset", Float.valueOf(f2)))));
                    }

                    @Override // X.AbstractC2281471EBq
                    public final void LIZIZ(View bottomSheet, int i2) {
                        String str2;
                        RoundedFrameLayout roundedFrameLayout;
                        String str3;
                        Activity activity2;
                        Window window;
                        RoundedFrameLayout roundedFrameLayout2;
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        if (i2 != 3) {
                            if (i2 == 4) {
                                c1557780qWz.setCurrentState(4);
                                if ((bottomSheet instanceof RoundedFrameLayout) && (roundedFrameLayout2 = (RoundedFrameLayout) bottomSheet) != null) {
                                    roundedFrameLayout2.setRadius((int) UIUtils.dip2Px(c1557780qWz.getContext(), 8.0f));
                                }
                                Context context4 = c1557780qWz.getContext();
                                if ((context4 instanceof Activity) && (activity2 = (Activity) context4) != null && (window = activity2.getWindow()) != null && window.getStatusBarColor() == -1) {
                                    C1557780qWz c1557780qWz2 = c1557780qWz;
                                    c1557780qWz2.setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c1557780qWz2.getResources(), R.color.__res_0x7f0601c5));
                                }
                                ImageView imageView = c1557780qWz.b;
                                if (imageView != null) {
                                    imageView.setVisibility(8);
                                }
                                final C1553230qPe c1553230qPe2 = c1557780qWz.c;
                                if (c1553230qPe2 != null) {
                                    AnimatorSet animatorSet = c1553230qPe2.LIZLLL;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                    }
                                    if (c1553230qPe2.LIZ.getVisibility() != 8 && (str3 = c1553230qPe2.LIZJ) != null && str3.length() != 0) {
                                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c1553230qPe2.LIZ, "alpha", 1.0f, 0.0f);
                                        objectAnimatorOfFloat.setDuration(200L);
                                        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AbstractC1557830qX4() { // from class: X.0qX3
                                            public DelegateAnimatorListener _d_p;

                                            @Override // X.AbstractC1557830qX4, android.animation.Animator.AnimatorListener
                                            public final void onAnimationEnd(Animator animation) {
                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                                c1553230qPe2.LIZ.setVisibility(8);
                                            }
                                        });
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        animatorSet2.play(objectAnimatorOfFloat);
                                        animatorSet2.start();
                                        c1553230qPe2.LIZLLL = animatorSet2;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        c1557780qWz.setCurrentState(3);
                        if ((bottomSheet instanceof RoundedFrameLayout) && (roundedFrameLayout = (RoundedFrameLayout) bottomSheet) != null) {
                            roundedFrameLayout.setRadius(1);
                        }
                        c1557780qWz.setStatusBarColor(-1);
                        ImageView imageView2 = c1557780qWz.b;
                        if (imageView2 != null) {
                            imageView2.setVisibility(0);
                        }
                        C1553230qPe c1553230qPe3 = c1557780qWz.c;
                        if (c1553230qPe3 == null) {
                            return;
                        }
                        AnimatorSet animatorSet3 = c1553230qPe3.LIZLLL;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        if (c1553230qPe3.LIZ.getVisibility() == 0 || (str2 = c1553230qPe3.LIZJ) == null || str2.length() == 0) {
                            return;
                        }
                        c1553230qPe3.LIZ.setVisibility(0);
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c1553230qPe3.LIZ, "alpha", 0.0f, 1.0f);
                        objectAnimatorOfFloat2.setDuration(200L);
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        animatorSet4.play(objectAnimatorOfFloat2);
                        animatorSet4.start();
                        c1553230qPe3.LIZLLL = animatorSet4;
                        c1553230qPe3.LIZ("debug_othershow");
                    }
                };
                AbsBottomSheetView absBottomSheetView2 = c1567300qmL.LIZJ;
                if (absBottomSheetView2 != null && (stateChangeCallbackList = absBottomSheetView2.getStateChangeCallbackList()) != null) {
                    stateChangeCallbackList.add(abstractC2281471EBq);
                }
                c1567300qmL.LIZLLL = bundle2;
                C1EFU c1efu = new C1EFU() { // from class: X.0qmG
                    @Override // X.C1EFU
                    public final View LIZ(Context context4) {
                        Object objCreateFailure2;
                        Activity activity2;
                        Intrinsics.checkNotNullParameter(context4, "context");
                        try {
                            if (context4 instanceof Activity) {
                                activity2 = (Activity) context4;
                            } else {
                                activity2 = null;
                            }
                            if (activity2 == null || (objCreateFailure2 = AdViewPreloadServiceImpl.LJ().LIZLLL(activity2, R.layout.__res_0x7f0d44f0, "FeedAd_WebBottomSheetPageView", null, false, 0)) == null) {
                                objCreateFailure2 = View.inflate(context4, R.layout.__res_0x7f0d44f0, null);
                            }
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ad.con.bot2.QponPopUpView$createBottomSheetPageViewBuilder$2", "inf", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        if (Result.m1869exceptionOrNullimpl(objCreateFailure2) != null) {
                            objCreateFailure2 = View.inflate(context4, R.layout.__res_0x7f0d44f0, null);
                        }
                        Intrinsics.checkNotNullExpressionValue(objCreateFailure2, "getOrElse(...)");
                        return (View) objCreateFailure2;
                    }
                };
                AbsBottomSheetView absBottomSheetView3 = c1567300qmL.LIZJ;
                if (absBottomSheetView3 != null) {
                    absBottomSheetView3.setInflateViewPreloadService(c1efu);
                }
                C1557780qWz c1557780qWz2 = this.a;
                AbsBottomSheetView absBottomSheetView4 = c1567300qmL.LIZJ;
                if (absBottomSheetView4 != null) {
                    absBottomSheetView4.setBundle(c1567300qmL.LIZLLL);
                    if ((absBottomSheetView4 instanceof C1EF8) && (c1ef8 = (C1EF8) absBottomSheetView4) != null) {
                        c1ef8.setDownloadStatusBarProvider(((C1EF8) absBottomSheetView4).getDownloadStatusBarProvider());
                    }
                    absBottomSheetView4.setParams(c1567300qmL.LIZ);
                    obj = absBottomSheetView4;
                } else {
                    obj = null;
                }
                if (obj instanceof InterfaceC1567420qmX) {
                    interfaceC1567420qmX = (InterfaceC1567420qmX) obj;
                } else {
                    interfaceC1567420qmX = null;
                }
                c1557780qWz2.a = interfaceC1567420qmX;
                InterfaceC1567420qmX interfaceC1567420qmX2 = this.a.a;
                if (interfaceC1567420qmX2 != null && (view = interfaceC1567420qmX2.getView()) != null) {
                    C1557780qWz c1557780qWz3 = this.a;
                    c1557780qWz3.addView(view, 0);
                    ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._498_res_0x7f0aca60);
                    if (imageView != null) {
                        c1557780qWz3.b = imageView;
                        imageView.setImageDrawable(c1557780qWz3.getResources().getDrawable(R.drawable.__res_0x7f0829b7));
                        ImageView imageView2 = c1557780qWz3.b;
                        if (imageView2 != null) {
                            imageView2.setVisibility(8);
                        }
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4_b_res_0x7f0aca67);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                        layoutParams.width = 0;
                        layoutParams.height = 0;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, layoutParams);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4_a_res_0x7f0aca66);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4_c_res_0x7f0aca68);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(8);
                    }
                }
                InterfaceC1567420qmX interfaceC1567420qmX3 = this.a.a;
                if (interfaceC1567420qmX3 != null && (rifleLoaderBulider = interfaceC1567420qmX3.getRifleLoaderBulider()) != null) {
                    C1557780qWz c1557780qWz4 = this.a;
                    C1553090qPQ c1553090qPQ2 = c1557780qWz4.h;
                    if (c1553090qPQ2 != null && (contextProviderFactory = c1553090qPQ2.LJFF) != null) {
                        c1557780qWz4.e.merge(contextProviderFactory);
                    }
                    ContextProviderFactory contextProviderFactory2 = c1557780qWz4.e;
                    if (contextProviderFactory2 != null) {
                        rifleLoaderBulider.LJ = contextProviderFactory2;
                    }
                    rifleLoaderBulider.resourceLoaderDepend(new C1545680qDT());
                    C1553090qPQ c1553090qPQ3 = c1557780qWz4.h;
                    if (c1553090qPQ3 != null) {
                        str = c1553090qPQ3.LIZLLL;
                    }
                    rifleLoaderBulider.LJJIIJZLJL = str;
                    rifleLoaderBulider.LIZIZ = true;
                }
            }
        });
        return this;
    }

    public final void onJsbEvent(String str, Object obj) {
        IKitViewService iKitViewService = this.f;
        if (iKitViewService != null) {
            iKitViewService.sendEvent(str, obj);
        }
    }
}
