package X;

import Y.ATListenerS626S0100000_20;
import android.content.Context;
import android.graphics.Outline;
import android.os.Build;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.navigator.BaseAiNavigatorPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiModuleShowEvent;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hQn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1207980hQn extends BaseAiNavigatorPresenter {
    public final Keva c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ai_navigator", 1);
    public final TransmitHandler d;
    public PopupWindow e;
    public final RunnableC1208020hQr f;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        QmiHandler.removeCallbacks2(this.d, this.f);
        PopupWindow popupWindow = this.e;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0hQr] */
    public C1207980hQn() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AiNavigatorHistoryTipsPresenter_<init>_mainHandler");
        this.d = transmitHandler;
        this.f = new Runnable() { // from class: X.0hQr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PopupWindow popupWindow = this.a.e;
                if (popupWindow != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.navigator.BaseAiNavigatorPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        if (!this.c.getBoolean("ai_navigator_show_history_tips", false)) {
            this.c.storeBoolean("ai_navigator_show_history_tips", true);
            this.d.post(new Runnable() { // from class: X.0hQo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String enterFrom;
                    String enterFromSecond;
                    String enterMethod;
                    String enterType;
                    String groupId;
                    C1202560hI3 c1202560hI3Yk1;
                    EnterMobParams enterMobParams;
                    C1202560hI3 c1202560hI3Yk12;
                    EnterMobParams enterMobParams2;
                    C1202560hI3 c1202560hI3Yk13;
                    EnterMobParams enterMobParams3;
                    C1202560hI3 c1202560hI3Yk14;
                    EnterMobParams enterMobParams4;
                    C1202560hI3 c1202560hI3Yk15;
                    EnterMobParams enterMobParams5;
                    C1207980hQn c1207980hQn = this.a;
                    c1207980hQn.getClass();
                    SearchAiModuleShowEvent searchAiModuleShowEvent = new SearchAiModuleShowEvent();
                    C1200530hEm c1200530hEmT = c1207980hQn.T();
                    if (c1200530hEmT != null && (c1202560hI3Yk15 = c1200530hEmT.Yk1()) != null && (enterMobParams5 = c1202560hI3Yk15.LIZ) != null) {
                        enterFrom = enterMobParams5.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    searchAiModuleShowEvent.LJJIJIIJI(enterFrom);
                    C1200530hEm c1200530hEmT2 = c1207980hQn.T();
                    if (c1200530hEmT2 != null && (c1202560hI3Yk14 = c1200530hEmT2.Yk1()) != null && (enterMobParams4 = c1202560hI3Yk14.LIZ) != null) {
                        enterFromSecond = enterMobParams4.getEnterFromSecond();
                    } else {
                        enterFromSecond = null;
                    }
                    searchAiModuleShowEvent.LJJJLL(enterFromSecond);
                    C1200530hEm c1200530hEmT3 = c1207980hQn.T();
                    if (c1200530hEmT3 != null && (c1202560hI3Yk13 = c1200530hEmT3.Yk1()) != null && (enterMobParams3 = c1202560hI3Yk13.LIZ) != null) {
                        enterMethod = enterMobParams3.getEnterMethod();
                    } else {
                        enterMethod = null;
                    }
                    searchAiModuleShowEvent.LJJJLZIJ(enterMethod);
                    C1200530hEm c1200530hEmT4 = c1207980hQn.T();
                    if (c1200530hEmT4 != null && (c1202560hI3Yk12 = c1200530hEmT4.Yk1()) != null && (enterMobParams2 = c1202560hI3Yk12.LIZ) != null) {
                        enterType = enterMobParams2.getEnterType();
                    } else {
                        enterType = null;
                    }
                    searchAiModuleShowEvent.LJJJZ(enterType);
                    C1200530hEm c1200530hEmT5 = c1207980hQn.T();
                    if (c1200530hEmT5 != null && (c1202560hI3Yk1 = c1200530hEmT5.Yk1()) != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
                        groupId = enterMobParams.getGroupId();
                    } else {
                        groupId = null;
                    }
                    searchAiModuleShowEvent.LJJIJIL(groupId);
                    searchAiModuleShowEvent.LJLJL("first_guide_popup");
                    searchAiModuleShowEvent.LJLJLJ("ai_chat");
                    searchAiModuleShowEvent.LJJIIJ("a1128.b91781.c520977.d933206");
                    searchAiModuleShowEvent.post();
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1207980hQn.getView(), R.id.w2l);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        final DuxPopoverLayout duxPopoverLayout = new DuxPopoverLayout(context);
                        duxPopoverLayout.setUseDefaultView(false);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxPopoverLayout, new FrameLayout.LayoutParams(-2, -2));
                        duxPopoverLayout.setMBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext(), R.color.__res_0x7f0601d2));
                        duxPopoverLayout.setGravity(17);
                        duxPopoverLayout.setMNeedArrow(true);
                        duxPopoverLayout.setMNeedShadow(false);
                        duxPopoverLayout.setCornerRadius(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        duxPopoverLayout.addView(LayoutInflater.from(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext()).inflate(R.layout.__res_0x7f0d0215, (ViewGroup) null));
                        duxPopoverLayout.measure(0, 0);
                        duxPopoverLayout.setBubbleOrientation(0);
                        duxPopoverLayout.f7514m = duxPopoverLayout.getMWidth();
                        duxPopoverLayout.n = 0;
                        PopupWindow popupWindow = new PopupWindow(duxPopoverLayout, -2, -2);
                        c1207980hQn.e = popupWindow;
                        popupWindow.setElevation(50.0f);
                        duxPopoverLayout.setMNeedShadow(false);
                        duxPopoverLayout.LIZ(duxPopoverLayout.getMWidth(), duxPopoverLayout.getMHeight());
                        popupWindow.getContentView().setOutlineProvider(new ViewOutlineProvider() { // from class: X.0hUL
                            @Override // android.view.ViewOutlineProvider
                            public final void getOutline(View view, Outline outline) {
                                DuxPopoverLayout duxPopoverLayout2 = duxPopoverLayout;
                                duxPopoverLayout2.LIZ(duxPopoverLayout2.getMWidth(), duxPopoverLayout.getMHeight());
                                if (outline != null) {
                                    try {
                                        outline.setConvexPath(duxPopoverLayout.getFullPath());
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.ui.pag.v2.navigator.AiNavigatorHistoryTipsPresenter$showHistoryTips$1", "getOutline", "java/lang/Exception", ProfileManager.VERSION);
                                        C1200500hEj.LJ("AiPopupHandler", "set convex path failed.", null);
                                    }
                                }
                            }
                        });
                        if (Build.VERSION.SDK_INT >= 28) {
                            popupWindow.getContentView().setOutlineSpotShadowColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8C000000"));
                        }
                        popupWindow.getContentView().setClipToOutline(true);
                        popupWindow.setFocusable(false);
                        popupWindow.setOutsideTouchable(true);
                        popupWindow.setTouchInterceptor(new ATListenerS626S0100000_20(popupWindow, 15));
                        popupWindow.update();
                        int iLIZIZ = (int) C850710XIs.LIZIZ(20);
                        try {
                            FragmentActivity activity = QPresenterKt.getActivity(c1207980hQn);
                            if (activity != null && activity.isFinishing()) {
                                return;
                            }
                            FragmentActivity activity2 = QPresenterKt.getActivity(c1207980hQn);
                            if (activity2 != null && activity2.isDestroyed()) {
                                return;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0, (ScreenUtils.getScreenWidth(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext()) - ((int) duxPopoverLayout.getMWidth())) - iLIZIZ, ViewUtilsKt.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).getSecond().intValue() + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight());
                            c1207980hQn.d.postDelayed(c1207980hQn.f, PageSessionHandleDelay.DEFAULT);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.ui.pag.v2.navigator.AiNavigatorHistoryTipsPresenter", "showHistoryTips", "java/lang/Exception", ProfileManager.VERSION);
                            Ensure.ensureNotReachHere(e);
                        }
                    }
                }
            });
        }
    }
}
