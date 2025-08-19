package Y;

import X.AbstractC1543270q9a;
import X.C0XNL;
import X.C1256270igg;
import X.C1500910p3G;
import X.C1512440pLr;
import X.C1514730pPY;
import X.C1519210pWm;
import X.C1526730piu;
import X.C1542390q8A;
import X.C1543260q9Z;
import X.C1543480q9v;
import X.C1544560qBf;
import X.C1547740qGn;
import X.C1548490qI0;
import X.C1552850qP2;
import X.C1554520qRj;
import X.C1555190qSo;
import X.C1555220qSr;
import X.C1555950qU2;
import X.C1556000qU7;
import X.C1556020qU9;
import X.C1556240qUV;
import X.C2218291BlA;
import X.C536070KtW;
import X.C818520Vx1;
import X.InterfaceC1500900p3F;
import X.InterfaceC1514710pPW;
import X.InterfaceC1514750pPa;
import X.InterfaceC1542430q8E;
import X.InterfaceC1553780qQX;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.sif.views.popup.OperationButton;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_base.monitor.LokiComponentMonitorSession;
import com.bytedance.ies.android.loki_component.component.AbsComponentView;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.ad.feed.lynx.FeedLynxAdLightFeedbackServiceImpl;
import com.ss.android.ugc.aweme.ad.feed.lynx.IFeedLynxAdLightFeedbackService;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.commercialize.utils.FeedAdLynxOptScene;
import com.ss.android.ugc.aweme.commercialize.views.form.AdFormMaskFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLandingPageOptimize;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ACListenerS68S0100000_31 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
            case 12:
                onClick$12(this, view);
                break;
            case 13:
                onClick$13(this, view);
                break;
            case 14:
                onClick$14(this, view);
                break;
        }
    }

    public ACListenerS68S0100000_31(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$14(ACListenerS68S0100000_31 aCListenerS68S0100000_31, View view) {
        View view2 = ((C1547740qGn) aCListenerS68S0100000_31.l0).LIZIZ;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    public static final void onClick$4(ACListenerS68S0100000_31 aCListenerS68S0100000_31, View view) {
        AbstractC1543270q9a this$0 = (AbstractC1543270q9a) aCListenerS68S0100000_31.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.U.onClosed();
    }

    public static final void onClick$10(ACListenerS68S0100000_31 aCListenerS68S0100000_31, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS68S0100000_31, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS68S0100000_31.class.getName());
            LIZ$4(aCListenerS68S0100000_31, view);
        }
    }

    public static final void onClick$11(ACListenerS68S0100000_31 aCListenerS68S0100000_31, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS68S0100000_31, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS68S0100000_31.class.getName());
            LIZ$5(aCListenerS68S0100000_31, view);
        }
    }

    public static final void onClick$12(ACListenerS68S0100000_31 aCListenerS68S0100000_31, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS68S0100000_31, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS68S0100000_31.class.getName());
            LIZ$6(aCListenerS68S0100000_31, view);
        }
    }

    public static final void onClick$13(ACListenerS68S0100000_31 aCListenerS68S0100000_31, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS68S0100000_31, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS68S0100000_31.class.getName());
            LIZ$7(aCListenerS68S0100000_31, view);
        }
    }

    public static final void onClick$2(ACListenerS68S0100000_31 aCListenerS68S0100000_31, View view) {
        AbstractC1543270q9a this$0 = (AbstractC1543270q9a) aCListenerS68S0100000_31.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        SSWebView sSWebView = this$0.H;
        if (sSWebView != null) {
            sSWebView.reload();
        }
    }

    public static final void onClick$3(ACListenerS68S0100000_31 aCListenerS68S0100000_31, View view) {
        AbstractC1543270q9a this$0 = (AbstractC1543270q9a) aCListenerS68S0100000_31.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.i = "click_button";
        this$0.LJIIIZ();
    }

    public static final void onClick$6(ACListenerS68S0100000_31 aCListenerS68S0100000_31, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS68S0100000_31, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS68S0100000_31.class.getName());
            LIZ$0(aCListenerS68S0100000_31, view);
        }
    }

    public static final void onClick$7(ACListenerS68S0100000_31 aCListenerS68S0100000_31, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS68S0100000_31, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS68S0100000_31.class.getName());
            LIZ$1(aCListenerS68S0100000_31, view);
        }
    }

    public static final void onClick$8(ACListenerS68S0100000_31 aCListenerS68S0100000_31, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS68S0100000_31, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS68S0100000_31.class.getName());
            LIZ$2(aCListenerS68S0100000_31, view);
        }
    }

    public static final void onClick$9(ACListenerS68S0100000_31 aCListenerS68S0100000_31, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS68S0100000_31, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS68S0100000_31.class.getName());
            LIZ$3(aCListenerS68S0100000_31, view);
        }
    }

    public static final void onClick$0(ACListenerS68S0100000_31 aCListenerS68S0100000_31, View view) {
        InterfaceC1500900p3F interfaceC1500900p3F;
        AbstractC1543270q9a this$0 = (AbstractC1543270q9a) aCListenerS68S0100000_31.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Activity activity = this$0.K;
        if (activity != null && (interfaceC1500900p3F = C1542390q8A.LIZ.LIZ().LIZJ) != null) {
            C1500910p3G c1500910p3G = new C1500910p3G(null, null);
            c1500910p3G.LIZ = this$0.f3412O;
            interfaceC1500900p3F.LIZ(activity, c1500910p3G, this$0.H, this$0.N);
        }
    }

    public static final void onClick$5(ACListenerS68S0100000_31 aCListenerS68S0100000_31, View view) {
        InterfaceC1542430q8E interfaceC1542430q8E;
        Long value;
        C1512440pLr c1512440pLrLIZLLL;
        AbstractC1543270q9a this$0 = (AbstractC1543270q9a) aCListenerS68S0100000_31.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Activity activity = this$0.K;
        if (activity != null && (interfaceC1542430q8E = C1542390q8A.LIZ.LIZ().LIZIZ) != null) {
            C1548490qI0 c1548490qI0 = this$0.F;
            if (c1548490qI0 != null && (c1512440pLrLIZLLL = c1548490qI0.LIZLLL()) != null) {
                value = c1512440pLrLIZLLL.getValue();
            } else {
                value = null;
            }
            interfaceC1542430q8E.LIZ(activity, String.valueOf(value), this$0.N);
        }
    }

    public static void LIZ$2(ACListenerS68S0100000_31 aCListenerS68S0100000_31, View view) {
        InterfaceC1514710pPW interfaceC1514710pPW;
        Activity activity = ((C1543260q9Z) aCListenerS68S0100000_31.l0).y;
        String simpleName = null;
        if (activity != null && (interfaceC1514710pPW = C1256270igg.LIZJ.LIZIZ().LIZJ) != null) {
            C1514730pPY c1514730pPY = new C1514730pPY(null, null);
            C1543260q9Z c1543260q9Z = (C1543260q9Z) aCListenerS68S0100000_31.l0;
            c1514730pPY.LIZ = c1543260q9Z.I;
            interfaceC1514710pPW.LIZ(activity, c1514730pPY, c1543260q9Z.H);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS68S0100000_31.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.con.RifleCommonRootContainer$initNavBar$$inlined$apply$lambda$2", "com_bytedance_ies_android_rifle_container_RifleCommonRootContainer$initNavBar$$inlined$apply$lambda$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS68S0100000_31 aCListenerS68S0100000_31, View view) {
        ISchemaData schemaData;
        ((SearchSynthesisBulletActivity) aCListenerS68S0100000_31.l0).v4();
        SearchSynthesisBulletActivity searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) aCListenerS68S0100000_31.l0;
        C2218291BlA c2218291BlA = searchSynthesisBulletActivity.e;
        BulletContext bulletContext = searchSynthesisBulletActivity.getBulletContext();
        String simpleName = null;
        if (bulletContext != null) {
            schemaData = bulletContext.getSchemaData();
        } else {
            schemaData = null;
        }
        c2218291BlA.getClass();
        C2218291BlA.LJIIL(schemaData, "click_enter_search");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS68S0100000_31.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.SearchSynthesisBulletActivity$initTitleBar$1$3", "com_ss_android_ugc_aweme_bullet_SearchSynthesisBulletActivity$initTitleBar$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS68S0100000_31 aCListenerS68S0100000_31, View view) {
        String simpleName;
        LokiComponentMonitorSession componentMonitorSession = ((AbsComponentView) ((ALambdaS862S0100000_31) aCListenerS68S0100000_31.l0).l0).getContextHolder().getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.LJJIIJ.LIZJ(componentMonitorSession.LJJIII, componentMonitorSession.LJJIFFI, "expand_debug_tool", componentMonitorSession.LJJII).LIZJ();
        }
        InterfaceC1553780qQX interfaceC1553780qQX = (InterfaceC1553780qQX) C1519210pWm.LIZ(InterfaceC1553780qQX.class);
        if (interfaceC1553780qQX != null) {
            Context getFragmentActivity = ((AbsComponentView) ((ALambdaS862S0100000_31) aCListenerS68S0100000_31.l0).l0).getCtx();
            Intrinsics.checkNotNullParameter(getFragmentActivity, "$this$getFragmentActivity");
            C818520Vx1.LIZ(getFragmentActivity);
            ((AbsComponentView) ((ALambdaS862S0100000_31) aCListenerS68S0100000_31.l0).l0).getContextHolder();
            interfaceC1553780qQX.LIZLLL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS68S0100000_31.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.lok24.com3.AbsComponentView$devTagView$2$$special$$inlined$apply$lambda$1", "com_bytedance_ies_android_loki_component_component_AbsComponentView$devTagView$2$$special$$inlined$apply$lambda$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS68S0100000_31 aCListenerS68S0100000_31, View view) {
        InterfaceC1514750pPa interfaceC1514750pPa;
        String strLIZJ;
        Activity activity = ((C1543260q9Z) aCListenerS68S0100000_31.l0).y;
        String simpleName = null;
        if (activity != null && (interfaceC1514750pPa = C1256270igg.LIZJ.LIZIZ().LIZIZ) != null) {
            C1544560qBf c1544560qBf = ((C1543260q9Z) aCListenerS68S0100000_31.l0).f3409m;
            if (c1544560qBf != null) {
                strLIZJ = c1544560qBf.LIZJ();
            } else {
                strLIZJ = null;
            }
            ((C1555190qSo) interfaceC1514750pPa).LIZ(activity, strLIZJ, ((C1543260q9Z) aCListenerS68S0100000_31.l0).H);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS68S0100000_31.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.con.RifleCommonRootContainer$initNavBar$$inlined$apply$lambda$1", "com_bytedance_ies_android_rifle_container_RifleCommonRootContainer$initNavBar$$inlined$apply$lambda$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS68S0100000_31 aCListenerS68S0100000_31, View view) {
        ISchemaData schemaData;
        String strOptString;
        ISchemaData schemaData2;
        aCListenerS68S0100000_31.getClass();
        String simpleName = null;
        if (SearchLandingPageOptimize.LIZ()) {
            SearchSynthesisBulletActivity searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) aCListenerS68S0100000_31.l0;
            searchSynthesisBulletActivity.getClass();
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(searchSynthesisBulletActivity, "//search");
            smartRouteBuildRoute.withParam("keyword", searchSynthesisBulletActivity.d.LIZJ());
            smartRouteBuildRoute.withParam("video_ph_word", searchSynthesisBulletActivity.d.LIZJ());
            smartRouteBuildRoute.withParam("needBack2Origin", ProfileManager.VERSION);
            smartRouteBuildRoute.withParam("group_id", searchSynthesisBulletActivity.d.LIZIZ());
            JSONObject jSONObject = searchSynthesisBulletActivity.d.LJIIIZ;
            if (jSONObject != null) {
                strOptString = jSONObject.optString("search_author_id");
            } else {
                strOptString = null;
            }
            smartRouteBuildRoute.withParam("author_id", strOptString);
            smartRouteBuildRoute.withParam("enter_from", "toutiao_web_detail");
            smartRouteBuildRoute.withParam("is_search_button", ProfileManager.VERSION);
            smartRouteBuildRoute.withParam("search_entrance_style", "input");
            smartRouteBuildRoute.open();
            SearchSynthesisBulletActivity searchSynthesisBulletActivity2 = (SearchSynthesisBulletActivity) aCListenerS68S0100000_31.l0;
            C2218291BlA c2218291BlA = searchSynthesisBulletActivity2.e;
            BulletContext bulletContext = searchSynthesisBulletActivity2.getBulletContext();
            if (bulletContext != null) {
                schemaData2 = bulletContext.getSchemaData();
            } else {
                schemaData2 = null;
            }
            c2218291BlA.getClass();
            C2218291BlA.LJIIL(schemaData2, "click_search_result");
        } else {
            ((SearchSynthesisBulletActivity) aCListenerS68S0100000_31.l0).v4();
            SearchSynthesisBulletActivity searchSynthesisBulletActivity3 = (SearchSynthesisBulletActivity) aCListenerS68S0100000_31.l0;
            C2218291BlA c2218291BlA2 = searchSynthesisBulletActivity3.e;
            BulletContext bulletContext2 = searchSynthesisBulletActivity3.getBulletContext();
            if (bulletContext2 != null) {
                schemaData = bulletContext2.getSchemaData();
            } else {
                schemaData = null;
            }
            c2218291BlA2.getClass();
            C2218291BlA.LJIIL(schemaData, "click_enter_search");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS68S0100000_31.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.SearchSynthesisBulletActivity$initTitleBar$1$2", "com_ss_android_ugc_aweme_bullet_SearchSynthesisBulletActivity$initTitleBar$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS68S0100000_31 aCListenerS68S0100000_31, View view) {
        String simpleName;
        Context context;
        aCListenerS68S0100000_31.getClass();
        IFeedLynxAdLightFeedbackService iFeedLynxAdLightFeedbackServiceLIZIZ = FeedLynxAdLightFeedbackServiceImpl.LIZIZ();
        if (iFeedLynxAdLightFeedbackServiceLIZIZ != null) {
            iFeedLynxAdLightFeedbackServiceLIZIZ.LIZ();
        }
        ((AdFormMaskFragment) aCListenerS68S0100000_31.l0).mAdViewController.LIZ(3);
        AdFormMaskFragment adFormMaskFragment = (AdFormMaskFragment) aCListenerS68S0100000_31.l0;
        Aweme aweme = adFormMaskFragment.mAweme;
        if (aweme != null && (context = adFormMaskFragment.getContext()) != null) {
            IAdRouterTaskFactoryService iAdRouterTaskFactoryService = C1555220qSr.LIZ;
            C1554520qRj c1554520qRjLJIIIIZZ = iAdRouterTaskFactoryService.LJIIIIZZ(aweme, "draw_ad");
            c1554520qRjLJIIIIZZ.LIZ.LJI = 3;
            iAdRouterTaskFactoryService.LJ(c1554520qRjLJIIIIZZ, context).execute();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS68S0100000_31.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.for64.AdFormMaskFragment$initView$3", "com_ss_android_ugc_aweme_commercialize_views_form_AdFormMaskFragment$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS68S0100000_31 aCListenerS68S0100000_31, View view) {
        String str;
        C1556020qU9 params = ((C1555950qU2) aCListenerS68S0100000_31.l0).getParams();
        String simpleName = null;
        if (params != null && (str = params.LIZ) != null && str.length() > 0) {
            C1555950qU2 c1555950qU2 = (C1555950qU2) aCListenerS68S0100000_31.l0;
            C1552850qP2 c1552850qP2 = new C1552850qP2(str, c1555950qU2.g, FeedAdLynxOptScene.AD_LIGHT_WEB_PAGE);
            c1552850qP2.LIZ();
            Bundle bundleLIZIZ = c1552850qP2.LIZIZ();
            IBulletContainer.DefaultImpls.loadUri$default(c1555950qU2.getMBulletWebView(), BulletUriBuilder.LIZIZ(str, CollectionsKt__CollectionsJVMKt.listOf("ad_commerce"), bundleLIZIZ, new C1526730piu(AppContextManager.INSTANCE.getApplicationContext())), bundleLIZIZ, null, 4, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS68S0100000_31.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.AdLightWebPageView$initViews$4", "com_ss_android_ugc_aweme_commercialize_views_AdLightWebPageView$initViews$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS68S0100000_31 aCListenerS68S0100000_31, View view) {
        String str;
        C1556240qUV params = ((C1556000qU7) aCListenerS68S0100000_31.l0).getParams();
        String simpleName = null;
        if (params != null && (str = params.LIZ) != null && str.length() > 0) {
            C1556000qU7 c1556000qU7 = (C1556000qU7) aCListenerS68S0100000_31.l0;
            C1552850qP2 c1552850qP2 = new C1552850qP2(str, c1556000qU7.g, FeedAdLynxOptScene.AD_ANCHOR);
            c1552850qP2.LIZ();
            Bundle bundleLIZIZ = c1552850qP2.LIZIZ();
            IBulletContainer.DefaultImpls.loadUri$default(c1556000qU7.getMBulletWebView(), BulletUriBuilder.LIZIZ(str, CollectionsKt__CollectionsJVMKt.listOf("ad_commerce"), bundleLIZIZ, new C1526730piu(AppContextManager.INSTANCE.getApplicationContext())), bundleLIZIZ, null, 4, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS68S0100000_31.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.AnchorLightWebPageView$initViews$5", "com_ss_android_ugc_aweme_commercialize_views_AnchorLightWebPageView$initViews$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$1(ACListenerS68S0100000_31 aCListenerS68S0100000_31, View view) {
        PopupWindow popupWindowLIZ;
        boolean z;
        AbstractC1543270q9a this$0 = (AbstractC1543270q9a) aCListenerS68S0100000_31.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C1543480q9v c1543480q9v = this$0.c;
        if (c1543480q9v != null) {
            List<Integer> list = c1543480q9v.LJ;
            if (list != null && !((ArrayList) list).isEmpty()) {
                if (((ArrayList) c1543480q9v.LJ).contains(Integer.valueOf(OperationButton.refresh.id))) {
                    C536070KtW.LIZIZ(c1543480q9v.LIZIZ, 8);
                    z = false;
                } else {
                    C536070KtW.LIZIZ(c1543480q9v.LIZIZ, 0);
                    z = true;
                }
                if (((ArrayList) c1543480q9v.LJ).contains(Integer.valueOf(OperationButton.copylink.id))) {
                    c1543480q9v.LIZJ.setVisibility(8);
                } else {
                    c1543480q9v.LIZJ.setVisibility(0);
                    z = true;
                }
                if (((ArrayList) c1543480q9v.LJ).contains(Integer.valueOf(OperationButton.openwithbrowser.id))) {
                    c1543480q9v.LIZLLL.setVisibility(8);
                    if (!z) {
                        return;
                    }
                } else {
                    c1543480q9v.LIZLLL.setVisibility(0);
                }
            } else {
                c1543480q9v.LIZIZ.setVisibility(0);
                c1543480q9v.LIZJ.setVisibility(0);
                c1543480q9v.LIZLLL.setVisibility(0);
            }
            C1543480q9v c1543480q9v2 = this$0.c;
            if (c1543480q9v2 != null && (popupWindowLIZ = c1543480q9v2.LIZ(this$0.d)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(popupWindowLIZ, view, 0, -12);
            }
        }
    }
}
