package Y;

import X.C0VSS;
import X.C0XNL;
import X.C16EO;
import X.C20231213z9;
import X.C20231313zA;
import X.C20231413zB;
import X.C20231513zC;
import X.C20231613zD;
import X.C20231713zE;
import X.C20276414Fj;
import X.C20276514Fk;
import X.C21618619cL;
import X.C21618719cM;
import X.C942720aWx;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.feed.cocreate.CoCreateActionPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppBannerInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppOrderInfo;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.RouterService_extension;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.CoCreatorStruct;
import defpackage.v2;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class ACListenerS38S0300000_40 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
        }
    }

    public static final void onClick$0(ACListenerS38S0300000_40 aCListenerS38S0300000_40, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS38S0300000_40, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS38S0300000_40.class.getName());
            LIZ$0(aCListenerS38S0300000_40, view);
        }
    }

    public static final void onClick$1(ACListenerS38S0300000_40 aCListenerS38S0300000_40, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS38S0300000_40, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS38S0300000_40.class.getName());
            LIZ$1(aCListenerS38S0300000_40, view);
        }
    }

    public static final void onClick$2(ACListenerS38S0300000_40 aCListenerS38S0300000_40, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS38S0300000_40, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS38S0300000_40.class.getName());
            LIZ$2(aCListenerS38S0300000_40, view);
        }
    }

    public static final void onClick$3(ACListenerS38S0300000_40 aCListenerS38S0300000_40, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS38S0300000_40, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS38S0300000_40.class.getName());
            LIZ$3(aCListenerS38S0300000_40, view);
        }
    }

    public static void LIZ$0(ACListenerS38S0300000_40 aCListenerS38S0300000_40, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS38S0300000_40.l0) && !((C21618619cL) aCListenerS38S0300000_40.l1).i.LIZJ()) {
            ((C21618619cL) aCListenerS38S0300000_40.l1).i.startLoading();
            final CoCreateActionPresenter coCreateActionPresenter = ((C21618619cL) aCListenerS38S0300000_40.l1).a;
            final CoCreatorStruct creator = ((C21618719cM) aCListenerS38S0300000_40.l2).LIZJ;
            coCreateActionPresenter.getClass();
            Intrinsics.checkNotNullParameter(creator, "creator");
            if (!NetworkStateManager.getInstance().LIZ()) {
                DuxToast.showText(coCreateActionPresenter.LIZ, R.string.__res_0x7f111a11);
            } else if (!AccountProxyService.userService().isLogin()) {
                String string = coCreateActionPresenter.LIZ.getString(R.string.__res_0x7f113151);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                FragmentActivity fragmentActivity = coCreateActionPresenter.LIZ;
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("login_title", string);
                c0vss.LIZ.putString("group_id", coCreateActionPresenter.LIZIZ.getAid());
                c0vss.LIZ.putString("log_pb", C16EO.LJIJ(coCreateActionPresenter.LIZIZ.getAid()));
                AccountProxyService.showLogin(fragmentActivity, "co_publish_panel", "click_follow", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.14LJ
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        coCreateActionPresenter.LIZIZ(creator);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultCancelled(Bundle bundle) {
                        coCreateActionPresenter.LJIIJ.b.postValue(creator);
                    }
                });
            } else {
                coCreateActionPresenter.LIZIZ(creator);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS38S0300000_40.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.coc.pa.BaseCoCreatorItem$onBind$$inlined$setDebounceClickListener$4", "com_ss_android_ugc_aweme_feed_cocreate_panel_BaseCoCreatorItem$onBind$$inlined$setDebounceClickListener$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS38S0300000_40 aCListenerS38S0300000_40, View view) {
        String simpleName;
        Context context;
        Context context2;
        if (!com.im.infra.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS38S0300000_40.l0)) {
            if (C20276514Fk.LIZ(((DetailPagePanelParams) aCListenerS38S0300000_40.l1).getAweme().getFeedLabelCandidate())) {
                C20276414Fj c20276414Fj = (C20276414Fj) aCListenerS38S0300000_40.l2;
                DetailPagePanelParams detailPagePanelParams = (DetailPagePanelParams) aCListenerS38S0300000_40.l1;
                DuxTextView duxTextView = c20276414Fj.s;
                if (duxTextView != null && (context2 = duxTextView.getContext()) != null) {
                    Aweme aweme = detailPagePanelParams.getAweme();
                    Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
                    C942720aWx.LIZ(context2, aweme, "featured_daily", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("from_relation_video", ProfileManager.VERSION)));
                }
                c20276414Fj.LJJL(detailPagePanelParams);
            } else if (C20276514Fk.LIZJ(((DetailPagePanelParams) aCListenerS38S0300000_40.l1).getAweme().getFeedLabelCandidate())) {
                C20276414Fj c20276414Fj2 = (C20276414Fj) aCListenerS38S0300000_40.l2;
                DetailPagePanelParams detailPagePanelParams2 = (DetailPagePanelParams) aCListenerS38S0300000_40.l1;
                DuxTextView duxTextView2 = c20276414Fj2.s;
                if (duxTextView2 != null && (context = duxTextView2.getContext()) != null) {
                    Aweme aweme2 = detailPagePanelParams2.getAweme();
                    Intrinsics.checkNotNullExpressionValue(aweme2, "getAweme(...)");
                    C942720aWx.LIZIZ(context, aweme2, "featured_weekly", c20276414Fj2.LJJJZ(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("from_relation_video", ProfileManager.VERSION)), false);
                }
                c20276414Fj2.LJJL(detailPagePanelParams2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS38S0300000_40.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.q.pre.DPPJXTagPresenter$bindListener$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_detail_page_panel_quick_presenter_DPPJXTagPresenter$bindListener$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS38S0300000_40 aCListenerS38S0300000_40, View view) {
        String str = "";
        String simpleName = null;
        if (((MiniAppBannerInfo) aCListenerS38S0300000_40.l0).getType() == 3) {
            try {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((C20231313zA) aCListenerS38S0300000_40.l1).a.getContext(), ((MiniAppBannerInfo) aCListenerS38S0300000_40.l0).getSchema());
                Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
                RouterService_extension.open(smartRouteBuildRoute, new OfgAppIdToken(ClientKey.MicroApp, ""));
            } catch (OfgException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.fir3.ada.BannerListAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_first_page_adapter_BannerListAdapter$onBindViewHolder$1__onClick$___twin___", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            ((C20231213z9) aCListenerS38S0300000_40.l2).b.LLLLL(((MiniAppBannerInfo) aCListenerS38S0300000_40.l0).parseMiniAppInfo(), "banner", null);
        }
        int i = ((C20231213z9) aCListenerS38S0300000_40.l2).a;
        MiniAppBannerInfo miniAppBannerInfo = (MiniAppBannerInfo) aCListenerS38S0300000_40.l0;
        Intrinsics.checkNotNullParameter(miniAppBannerInfo, "miniAppBannerInfo");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("source", C20231413zB.LJII(i));
        eventMapBuilderNewBuilder.appendParam("order", miniAppBannerInfo.getIndex());
        int type = miniAppBannerInfo.getType();
        if (type != 1) {
            if (type != 2) {
                if (type == 3) {
                    str = "non_mp";
                }
            } else {
                str = "micro_game";
            }
        } else {
            str = "mp";
        }
        eventMapBuilderNewBuilder.appendParam("click_page_type", str);
        eventMapBuilderNewBuilder.appendParam("mp_id", miniAppBannerInfo.getAppId());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C20231413zB.LJJIIZI("mp_landing_page_banner_module_click", mapBuilder);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS38S0300000_40.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.lan1.fir3.ada.BannerListAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_first_page_adapter_BannerListAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS38S0300000_40 aCListenerS38S0300000_40, View view) {
        C20231713zE c20231713zE;
        String strLIZIZ;
        String strLIZ;
        String strLIZJ;
        String simpleName = null;
        if (((MiniAppOrderInfo) aCListenerS38S0300000_40.l0).getType() == 3) {
            try {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((C20231613zD) aCListenerS38S0300000_40.l1).c.getContext(), ((MiniAppOrderInfo) aCListenerS38S0300000_40.l0).getSchema());
                Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
                ClientKey clientKey = ClientKey.MicroApp;
                String appId = ((MiniAppOrderInfo) aCListenerS38S0300000_40.l0).getAppId();
                if (appId == null) {
                    appId = "";
                }
                RouterService_extension.open(smartRouteBuildRoute, new OfgAppIdToken(clientKey, appId));
            } catch (OfgException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.fir3.ada.OrderListAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_first_page_adapter_OrderListAdapter$onBindViewHolder$1__onClick$___twin___", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onBindViewHolder:RouterService#open occurred ofg exception! err=");
                sb.append(e);
                BdpLogger.i("OrderListAdapter", StringBuilderCache.release(sb));
            }
        } else {
            ((C20231513zC) aCListenerS38S0300000_40.l2).b.LLLLL(((MiniAppOrderInfo) aCListenerS38S0300000_40.l0).parseToMiniAppInfo(), "deep_module", null);
        }
        int i = ((C20231513zC) aCListenerS38S0300000_40.l2).a;
        MiniAppOrderInfo miniAppOrderInfo = (MiniAppOrderInfo) aCListenerS38S0300000_40.l0;
        Intrinsics.checkNotNullParameter(miniAppOrderInfo, "miniAppOrderInfo");
        try {
            c20231713zE = (C20231713zE) GsonUtil.fromJson(miniAppOrderInfo.getLogExtra(), C20231713zE.class);
        } catch (JsonSyntaxException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.lan1.com.uti.lan3", "mplanpagdeemod2cl", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            c20231713zE = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("source", C20231413zB.LJII(i));
        eventMapBuilderNewBuilder.appendParam("order", miniAppOrderInfo.getIndex());
        eventMapBuilderNewBuilder.appendParam("mp_tag", miniAppOrderInfo.getTag());
        eventMapBuilderNewBuilder.appendParam("mp_id", miniAppOrderInfo.getAppId());
        eventMapBuilderNewBuilder.appendParam("mp_condition", miniAppOrderInfo.getOrderStatusTag());
        if (c20231713zE != null) {
            strLIZIZ = c20231713zE.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam("if_insert", strLIZIZ);
        if (c20231713zE != null) {
            strLIZ = c20231713zE.LIZ();
        } else {
            strLIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam("insert_reason", strLIZ);
        if (c20231713zE != null) {
            strLIZJ = c20231713zE.LIZJ();
        } else {
            strLIZJ = null;
        }
        eventMapBuilderNewBuilder.appendParam("module_type", strLIZJ);
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C20231413zB.LJJIIZI("mp_landing_page_deep_module_click", mapBuilder);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS38S0300000_40.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.min.lan1.fir3.ada.OrderListAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_first_page_adapter_OrderListAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS38S0300000_40(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
