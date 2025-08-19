package Y;

import X.C0XNL;
import X.C19868312hi;
import X.C20228813yl;
import X.C20231413zB;
import X.C20231713zE;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppOrderInfo;
import com.ss.android.ugc.aweme.miniapp_distribute.MiniAppDistributeService;
import com.ss.android.ugc.aweme.miniapp_distribute.a;
import com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.model.HomePageLandingParam;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.b;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.MiniAppLandingPageActivityV2;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.MiniAppLandingPageUtil;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.MiniAppType;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.j1;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes36.dex */
public class ACListenerS52S0200000_40 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, NumberFormatException {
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
        }
    }

    public static final void onClick$0(ACListenerS52S0200000_40 aCListenerS52S0200000_40, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS52S0200000_40, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0200000_40.class.getName());
            LIZ$0(aCListenerS52S0200000_40, view);
        }
    }

    public static final void onClick$1(ACListenerS52S0200000_40 aCListenerS52S0200000_40, View view) throws NumberFormatException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS52S0200000_40, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0200000_40.class.getName());
            LIZ$1(aCListenerS52S0200000_40, view);
        }
    }

    public static final void onClick$2(ACListenerS52S0200000_40 aCListenerS52S0200000_40, View view) throws JSONException, NumberFormatException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS52S0200000_40, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0200000_40.class.getName());
            LIZ$2(aCListenerS52S0200000_40, view);
        }
    }

    public static void LIZ$0(ACListenerS52S0200000_40 aCListenerS52S0200000_40, View view) throws JSONException {
        String simpleName;
        String str;
        String homepageEnterFrom;
        String homepageEnterMethod;
        String homepageEntranceStatus;
        String homepageGroupId;
        String homepageBizId;
        String homepageComponentId;
        String homepageRightRecommend;
        b bVar = (b) aCListenerS52S0200000_40.l0;
        C20228813yl c20228813yl = (C20228813yl) aCListenerS52S0200000_40.l1;
        bVar.getClass();
        BdpLogger.i("MiniAppMorePageAdapter", "onMiniAppClick");
        LandingPageMiniAppInfo landingPageMiniAppInfo = c20228813yl.LIZIZ;
        if (landingPageMiniAppInfo != null) {
            ExtraParams.Builder builder = new ExtraParams.Builder();
            builder.enterFrom(C20231413zB.LIZLLL(bVar.c));
            builder.scene(C20231413zB.LJ(bVar.c));
            if (c20228813yl.LIZJ == 1001) {
                str = "recently";
            } else {
                str = "collection";
            }
            builder.position(str);
            Pair[] pairArr = new Pair[9];
            pairArr[0] = TuplesKt.to("if_more_detail", ProfileManager.VERSION);
            String index = landingPageMiniAppInfo.getIndex();
            String str2 = "";
            if (index == null) {
                index = "";
            }
            pairArr[1] = TuplesKt.to("order", index);
            HomePageLandingParam homePageLandingParam = bVar.e;
            if (homePageLandingParam == null || (homepageEnterFrom = homePageLandingParam.getHomepageEnterFrom()) == null) {
                homepageEnterFrom = "";
            }
            pairArr[2] = TuplesKt.to("homepage_enter_from", homepageEnterFrom);
            HomePageLandingParam homePageLandingParam2 = bVar.e;
            if (homePageLandingParam2 == null || (homepageEnterMethod = homePageLandingParam2.getHomepageEnterMethod()) == null) {
                homepageEnterMethod = "";
            }
            pairArr[3] = TuplesKt.to("homepage_enter_method", homepageEnterMethod);
            HomePageLandingParam homePageLandingParam3 = bVar.e;
            if (homePageLandingParam3 == null || (homepageEntranceStatus = homePageLandingParam3.getHomepageEntranceStatus()) == null) {
                homepageEntranceStatus = "";
            }
            pairArr[4] = TuplesKt.to("homepage_entrance_status", homepageEntranceStatus);
            HomePageLandingParam homePageLandingParam4 = bVar.e;
            if (homePageLandingParam4 == null || (homepageGroupId = homePageLandingParam4.getHomepageGroupId()) == null) {
                homepageGroupId = "";
            }
            pairArr[5] = TuplesKt.to("homepage_group_id", homepageGroupId);
            HomePageLandingParam homePageLandingParam5 = bVar.e;
            if (homePageLandingParam5 == null || (homepageBizId = homePageLandingParam5.getHomepageBizId()) == null) {
                homepageBizId = "";
            }
            pairArr[6] = TuplesKt.to("homepage_biz_id", homepageBizId);
            HomePageLandingParam homePageLandingParam6 = bVar.e;
            if (homePageLandingParam6 == null || (homepageComponentId = homePageLandingParam6.getHomepageComponentId()) == null) {
                homepageComponentId = "";
            }
            pairArr[7] = TuplesKt.to("homepage_component_id", homepageComponentId);
            HomePageLandingParam homePageLandingParam7 = bVar.e;
            if (homePageLandingParam7 != null && (homepageRightRecommend = homePageLandingParam7.getHomepageRightRecommend()) != null) {
                str2 = homepageRightRecommend;
            }
            pairArr[8] = TuplesKt.to("sidebar_card_recommend", str2);
            Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            C20231413zB.LJIIIZ(str, bVar.c, landingPageMiniAppInfo, bVar.d, mapMapOf);
            if (landingPageMiniAppInfo.getType() != 1 && landingPageMiniAppInfo.getType() != 2) {
                SmartRouter.buildRoute(bVar.a, landingPageMiniAppInfo.getSchema()).open();
            } else {
                String strLJFF = C20231413zB.LJFF(landingPageMiniAppInfo, str, bVar.c, bVar.d, mapMapOf, null);
                if (strLJFF == null) {
                    strLJFF = landingPageMiniAppInfo.getSchema();
                }
                a aVarLIZIZ = MiniAppDistributeService.LJ().LIZIZ(new C19868312hi(C20231413zB.LJ(bVar.c), str, C20231413zB.LIZLLL(bVar.c), C20231413zB.LIZIZ(bVar.c), C20231413zB.LIZ(bVar.c), str, DistributeType.NATIVE));
                aVarLIZIZ.LIZ = strLJFF;
                aVarLIZIZ.LIZIZ = builder.build();
                aVarLIZIZ.LIZ(bVar.a, null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0200000_40.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.sec7.ada.MiniAppMorePageAdapter$onBindViewHolder$1$1", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_second_page_adapter_MiniAppMorePageAdapter$onBindViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS52S0200000_40 aCListenerS52S0200000_40, View view) throws JSONException, NumberFormatException {
        String str;
        String str2;
        String str3;
        String simpleName;
        j1 j1Var = (j1) aCListenerS52S0200000_40.l0;
        LandingPageMiniAppInfo landingPageMiniAppInfo = (LandingPageMiniAppInfo) aCListenerS52S0200000_40.l1;
        MiniAppType miniAppType = j1Var.d;
        MiniAppType miniAppType2 = MiniAppType.RECENT_USED;
        if (miniAppType == miniAppType2) {
            str = "recently";
        } else {
            str = "collection";
        }
        ExtraParams.Builder builder = new ExtraParams.Builder();
        builder.enterFrom(C20231413zB.LIZLLL(j1Var.c));
        builder.scene(C20231413zB.LJ(j1Var.c));
        builder.position(str);
        Pair[] pairArr = new Pair[9];
        int i = 0;
        pairArr[0] = TuplesKt.to("if_more_detail", "0");
        String index = landingPageMiniAppInfo.getIndex();
        if (index == null) {
            index = "";
        }
        pairArr[1] = TuplesKt.to("order", index);
        pairArr[2] = TuplesKt.to("homepage_enter_from", j1Var.e.getHomepageEnterFrom());
        pairArr[3] = TuplesKt.to("homepage_enter_method", j1Var.e.getHomepageEnterMethod());
        pairArr[4] = TuplesKt.to("homepage_entrance_status", j1Var.e.getHomepageEntranceStatus());
        pairArr[5] = TuplesKt.to("homepage_group_id", j1Var.e.getHomepageGroupId());
        pairArr[6] = TuplesKt.to("homepage_biz_id", j1Var.e.getHomepageBizId());
        pairArr[7] = TuplesKt.to("homepage_component_id", j1Var.e.getHomepageComponentId());
        pairArr[8] = TuplesKt.to("sidebar_card_recommend", j1Var.e.getHomepageRightRecommend());
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        C20231413zB.LJIIIZ(str, j1Var.c, landingPageMiniAppInfo, j1Var.b, mapMapOf);
        int i2 = j1Var.c;
        MiniAppType miniAppType3 = j1Var.d;
        if (miniAppType3 == miniAppType2) {
            str2 = "recently_use";
        } else {
            str2 = "collect_use";
        }
        if (miniAppType3 == miniAppType2) {
            str3 = "recentlyuse";
        } else {
            str3 = "collectuse";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        eventMapBuilderNewBuilder.appendParam("from_page", C20231413zB.LIZJ(i2));
        eventMapBuilderNewBuilder.appendParam("module_name", str2);
        eventMapBuilderNewBuilder.appendParam("mp_id", landingPageMiniAppInfo.getAppId());
        eventMapBuilderNewBuilder.appendParam("mp_name", landingPageMiniAppInfo.getAppName());
        eventMapBuilderNewBuilder.appendParam("show_reason", str3);
        String index2 = landingPageMiniAppInfo.getIndex();
        if (index2 != null) {
            i = Integer.parseInt(index2);
        }
        eventMapBuilderNewBuilder.appendParam("position", i + 1);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C20231413zB.LJJIIZI("mp_landpage_module_click", mapBuilder);
        if (landingPageMiniAppInfo.getType() != 1 && landingPageMiniAppInfo.getType() != 2) {
            SmartRouter.buildRoute(j1Var.a, landingPageMiniAppInfo.getSchema()).open();
        } else {
            String strLJFF = C20231413zB.LJFF(landingPageMiniAppInfo, str, j1Var.c, j1Var.b, mapMapOf, null);
            if (strLJFF == null) {
                strLJFF = landingPageMiniAppInfo.getSchema();
            }
            String strLIZLLL = C20231413zB.LIZLLL(j1Var.c);
            a aVarLIZIZ = MiniAppDistributeService.LJ().LIZIZ(new C19868312hi(C20231413zB.LJ(j1Var.c), str, strLIZLLL, C20231413zB.LIZIZ(j1Var.c), C20231413zB.LIZ(j1Var.c), str, DistributeType.NATIVE));
            aVarLIZIZ.LIZ = strLJFF;
            aVarLIZIZ.LIZIZ = builder.build();
            aVarLIZIZ.LIZ(j1Var.a, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0200000_40.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.v2.MiniAppRecyclerViewAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_v2_MiniAppRecyclerViewAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS52S0200000_40 aCListenerS52S0200000_40, View view) throws NumberFormatException {
        boolean zIsAuto;
        String str;
        int i;
        C20231713zE c20231713zE;
        String strLIZIZ;
        String strLIZ;
        String strLIZJ;
        String simpleName;
        aCListenerS52S0200000_40.getClass();
        String userId = ((MiniAppLandingPageActivityV2) aCListenerS52S0200000_40.l0).getUserId();
        MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2 = (MiniAppLandingPageActivityV2) aCListenerS52S0200000_40.l0;
        int i2 = miniAppLandingPageActivityV2.L;
        String logExtra = miniAppLandingPageActivityV2.f11252O;
        MiniAppOrderInfo miniAppOrderInfo = (MiniAppOrderInfo) aCListenerS52S0200000_40.l1;
        List<MiniAppOrderInfo> list = miniAppLandingPageActivityV2.P0;
        ViewPager viewPager = miniAppLandingPageActivityV2.x;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateViewPager");
            viewPager = null;
        }
        MiniAppOrderInfo miniAppOrderInfo2 = (MiniAppOrderInfo) CollectionsKt___CollectionsKt.getOrNull(list, viewPager.getCurrentItem());
        if (miniAppOrderInfo2 != null) {
            zIsAuto = miniAppOrderInfo2.isAuto();
        } else {
            zIsAuto = true;
        }
        HomePageLandingParam homePageLandingParam = ((MiniAppLandingPageActivityV2) aCListenerS52S0200000_40.l0).P;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        Intrinsics.checkNotNullParameter(miniAppOrderInfo, "miniAppOrderInfo");
        Intrinsics.checkNotNullParameter(homePageLandingParam, "homePageLandingParam");
        if (!miniAppOrderInfo.isClicked()) {
            miniAppOrderInfo.setClicked(true);
            MiniAppLandingPageUtil.LJI(userId, miniAppOrderInfo, false, true);
        }
        String str2 = "";
        switch (miniAppOrderInfo.getStyle()) {
            case 1:
                str = "order";
                break;
            case 2:
                if (miniAppOrderInfo.getType() == 1) {
                    str = "micro_app_use";
                    break;
                } else {
                    str = "micro_game_use";
                    break;
                }
            case 3:
            case 4:
            case 5:
            case 6:
                str = "coupon";
                break;
            default:
                str = "";
                break;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        eventMapBuilderNewBuilder.appendParam("from_page", C20231413zB.LIZJ(i2));
        eventMapBuilderNewBuilder.appendParam("module_name", "service");
        eventMapBuilderNewBuilder.appendParam("mp_id", miniAppOrderInfo.getAppId());
        eventMapBuilderNewBuilder.appendParam("mp_name", miniAppOrderInfo.getAppName());
        eventMapBuilderNewBuilder.appendParam("show_reason", str);
        String index = miniAppOrderInfo.getIndex();
        if (index != null) {
            i = Integer.parseInt(index);
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("position", i + 1);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C20231413zB.LJJIIZI("mp_landpage_module_click", mapBuilder);
        String str3 = "0";
        if (miniAppOrderInfo.getType() == 3) {
            String appId = miniAppOrderInfo.getAppId();
            if (appId == null) {
                appId = "";
            }
            String schema = miniAppOrderInfo.getSchema();
            if (schema == null) {
                schema = "";
            }
            MiniAppLandingPageUtil.LJ(miniAppLandingPageActivityV2, appId, schema);
        } else {
            LandingPageMiniAppInfo toMiniAppInfo = miniAppOrderInfo.parseToMiniAppInfo();
            Pair[] pairArr = new Pair[9];
            pairArr[0] = TuplesKt.to("if_more_detail", "0");
            String index2 = miniAppOrderInfo.getIndex();
            if (index2 == null) {
                index2 = "";
            }
            pairArr[1] = TuplesKt.to("order", index2);
            pairArr[2] = TuplesKt.to("homepage_enter_from", homePageLandingParam.getHomepageEnterFrom());
            pairArr[3] = TuplesKt.to("homepage_enter_method", homePageLandingParam.getHomepageEnterMethod());
            pairArr[4] = TuplesKt.to("homepage_entrance_status", homePageLandingParam.getHomepageEntranceStatus());
            pairArr[5] = TuplesKt.to("homepage_group_id", homePageLandingParam.getHomepageGroupId());
            pairArr[6] = TuplesKt.to("homepage_biz_id", homePageLandingParam.getHomepageBizId());
            pairArr[7] = TuplesKt.to("homepage_component_id", homePageLandingParam.getHomepageComponentId());
            pairArr[8] = TuplesKt.to("sidebar_card_recommend", homePageLandingParam.getHomepageRightRecommend());
            Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            C20231413zB.LJIIIZ("deep_module", i2, toMiniAppInfo, logExtra, mapMapOf);
            i2 = i2;
            MiniAppLandingPageUtil.LIZLLL(toMiniAppInfo, miniAppLandingPageActivityV2, i2, "deep_module", logExtra, mapMapOf);
        }
        try {
            c20231713zE = (C20231713zE) GsonUtil.fromJson(miniAppOrderInfo.getLogExtra(), C20231713zE.class);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.com.uti.lan3", "mplanpagdeemod2cl", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            c20231713zE = null;
        }
        switch (miniAppOrderInfo.getStyle()) {
            case 1:
                str2 = "order";
                break;
            case 2:
                if (miniAppOrderInfo.getType() == 1) {
                    str2 = "micro_app_use";
                    break;
                } else {
                    str2 = "micro_game_use";
                    break;
                }
            case 3:
            case 4:
            case 5:
            case 6:
                str2 = "coupon";
                break;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("source", C20231413zB.LJII(i2));
        eventMapBuilderNewBuilder2.appendParam("order", miniAppOrderInfo.getIndex());
        eventMapBuilderNewBuilder2.appendParam("mp_tag", miniAppOrderInfo.getTag());
        eventMapBuilderNewBuilder2.appendParam("mp_id", miniAppOrderInfo.getAppId());
        eventMapBuilderNewBuilder2.appendParam("mp_condition", miniAppOrderInfo.getOrderStatusTag());
        if (c20231713zE != null) {
            strLIZIZ = c20231713zE.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        eventMapBuilderNewBuilder2.appendParam("if_insert", strLIZIZ);
        if (c20231713zE != null) {
            strLIZ = c20231713zE.LIZ();
        } else {
            strLIZ = null;
        }
        eventMapBuilderNewBuilder2.appendParam("insert_reason", strLIZ);
        if (c20231713zE != null) {
            strLIZJ = c20231713zE.LIZJ();
        } else {
            strLIZJ = null;
        }
        eventMapBuilderNewBuilder2.appendParam("module_type", strLIZJ);
        eventMapBuilderNewBuilder2.appendParam("_param_for_special", "micro_app");
        eventMapBuilderNewBuilder2.appendParam("show_reason", str2);
        eventMapBuilderNewBuilder2.appendParam("main_title", miniAppOrderInfo.getMainTitle());
        eventMapBuilderNewBuilder2.appendParam("sub_title", miniAppOrderInfo.getSubTitle());
        eventMapBuilderNewBuilder2.appendParam("if_more_detail", "0");
        if (zIsAuto) {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder2.appendParam("if_auto", str3);
        Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
        C20231413zB.LJJIIZI("mp_landing_page_deep_module_click", mapBuilder2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0200000_40.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.lan1.v2.MiniAppLandingPageActivityV2$initUpdateView$3$1$6", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_v2_MiniAppLandingPageActivityV2$initUpdateView$3$1$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS52S0200000_40(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
