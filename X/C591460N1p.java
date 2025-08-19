package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridECSdkService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.shopping.mall.dialog.NativeDialogConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0N1p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591460N1p {
    public final InterfaceC591520N1v LIZ;
    public final C591470N1q LIZIZ;
    public final InterfaceC582490MmC LIZJ;
    public final C591500N1t LIZLLL;
    public boolean LJ;
    public final C591490N1s LJFF;
    public final C591510N1u LJI;
    public final NativeDialogConfig LJII;
    public final C582770Mme LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;

    public final String LIZ() {
        IHybridECSdkService hybridECSdkService;
        if (Intrinsics.areEqual(this.LIZ.getPageName(), "order_homepage")) {
            return "global";
        }
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hybridECSdkService = iHybridHostServiceObtainECHostService.getHybridECSdkService()) != null) {
            int homePageMallSource = hybridECSdkService.getHomePageMallSource();
            if (homePageMallSource == 2 || homePageMallSource == 3 || (20000 <= homePageMallSource && homePageMallSource < 20100)) {
                return "global";
            }
            return "custom";
        }
        return "custom";
    }

    public final void LJFF() {
        String strLIZ;
        if (StringsKt__StringsJVMKt.startsWith$default(C591470N1q.LJ("schema", this.LIZIZ.LIZIZ), this.LJIIJJI, false, 2, null)) {
            JSONObject jSONObjectLIZJ = C591470N1q.LIZJ("view_config", this.LIZIZ.LIZIZ);
            if (jSONObjectLIZJ == null) {
                jSONObjectLIZJ = new JSONObject();
            }
            strLIZ = C591470N1q.LJ("message", jSONObjectLIZJ);
        } else if (this.LIZIZ.LIZ().length() > 0) {
            strLIZ = this.LIZIZ.LIZ();
        } else {
            strLIZ = "";
        }
        C591440N1n.LIZIZ.showToast(this.LIZ.getContext(), strLIZ);
    }

    public final void LIZIZ() {
        boolean z;
        if (this.LJ) {
            LIZJ("重复 open");
            return;
        }
        this.LJI.LIZLLL = System.currentTimeMillis();
        LIZJ("setup");
        try {
            if (this.LIZJ != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                LIZJ("没有ready return");
                C591490N1s c591490N1s = this.LJFF;
                c591490N1s.getClass();
                c591490N1s.LIZLLL = false;
                c591490N1s.LJ = "popupManager_not_ready";
                c591490N1s.LIZ();
                C582770Mme c582770Mme = this.LJIIIIZZ;
                c582770Mme.LIZ = 0;
                c582770Mme.LIZIZ = "client error";
                return;
            }
            C591470N1q c591470N1q = this.LIZIZ;
            if (!c591470N1q.LIZLLL) {
                LIZJ("数据无效 return");
                C591490N1s c591490N1s2 = this.LJFF;
                c591490N1s2.getClass();
                c591490N1s2.LIZLLL = false;
                c591490N1s2.LJ = "api data error";
                c591490N1s2.LIZ();
                C582770Mme c582770Mme2 = this.LJIIIIZZ;
                c582770Mme2.LIZ = 0;
                c582770Mme2.LIZIZ = "api data error";
                return;
            }
            if (C591470N1q.LIZIZ("native_open_ab", c591470N1q.LIZJ) == 1 && C591470N1q.LIZIZ("popup_optimize_ab", this.LIZIZ.LIZJ) == 1) {
                List<String> enablePageName = this.LJII.getEnablePageName();
                if (enablePageName == null) {
                    enablePageName = CollectionsKt__CollectionsKt.emptyList();
                }
                if (!enablePageName.contains(this.LIZLLL.LIZIZ)) {
                    LIZJ("没有命中配置的PageName return");
                    C582770Mme c582770Mme3 = this.LJIIIIZZ;
                    c582770Mme3.LIZ = 0;
                    c582770Mme3.LIZIZ = "disable page name";
                    return;
                }
                List<String> disableComponent = this.LJII.getDisableComponent();
                if (disableComponent == null) {
                    disableComponent = CollectionsKt__CollectionsKt.emptyList();
                }
                if (!(!disableComponent.contains(C591470N1q.LJ("component", this.LIZIZ.LIZIZ)))) {
                    LIZJ("component在黑名单里 return");
                    C582770Mme c582770Mme4 = this.LJIIIIZZ;
                    c582770Mme4.LIZ = 0;
                    c582770Mme4.LIZIZ = "disable component";
                    return;
                }
                List<Integer> disablePlanId = this.LJII.getDisablePlanId();
                if (disablePlanId == null) {
                    disablePlanId = CollectionsKt__CollectionsKt.emptyList();
                }
                if (!(!disablePlanId.contains(Integer.valueOf(C591470N1q.LIZIZ("plan_id", this.LIZIZ.LIZIZ))))) {
                    LIZJ("planId在黑名单里 return");
                    C582770Mme c582770Mme5 = this.LJIIIIZZ;
                    c582770Mme5.LIZ = 0;
                    c582770Mme5.LIZIZ = "disable plan id";
                    return;
                }
                if (this.LIZLLL.LJFF) {
                    LIZJ("引流场景 return");
                    C582770Mme c582770Mme6 = this.LJIIIIZZ;
                    c582770Mme6.LIZ = -2;
                    c582770Mme6.LIZIZ = "guide scene";
                    return;
                }
                if (this.LIZIZ.LIZ().length() <= 0 && !StringsKt__StringsJVMKt.startsWith$default(C591470N1q.LJ("schema", this.LIZIZ.LIZIZ), this.LJIIJJI, false, 2, null)) {
                    if (!this.LIZ.w2()) {
                        LIZJ("当前页面不可见");
                        C591490N1s c591490N1s3 = this.LJFF;
                        c591490N1s3.LIZLLL = false;
                        c591490N1s3.LJ = "break_by_native_jsb";
                        c591490N1s3.LIZ();
                        C582770Mme c582770Mme7 = this.LJIIIIZZ;
                        c582770Mme7.LIZ = -1;
                        c582770Mme7.LIZIZ = "page not visible";
                        return;
                    }
                    LIZLLL();
                    C582770Mme c582770Mme8 = this.LJIIIIZZ;
                    c582770Mme8.LIZ = 1;
                    c582770Mme8.LIZIZ = "success";
                    return;
                }
                LIZJ("只弹Toast return");
                LJFF();
                C591490N1s c591490N1s4 = this.LJFF;
                c591490N1s4.LIZLLL = false;
                c591490N1s4.LJ = "break_by_toast";
                c591490N1s4.LIZ();
                C582770Mme c582770Mme9 = this.LJIIIIZZ;
                c582770Mme9.LIZ = -3;
                c582770Mme9.LIZIZ = "toast scene";
                return;
            }
            LIZJ("没有命中实验 return");
            C591490N1s c591490N1s5 = this.LJFF;
            c591490N1s5.getClass();
            c591490N1s5.LIZLLL = false;
            c591490N1s5.LJ = "not hit ab";
            c591490N1s5.LIZ();
            C582770Mme c582770Mme10 = this.LJIIIIZZ;
            c582770Mme10.LIZ = 0;
            c582770Mme10.LIZIZ = "no hit AB";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.di.nat12", "trop", "java/lang/Exception", ProfileManager.VERSION);
            C582770Mme c582770Mme11 = this.LJIIIIZZ;
            c582770Mme11.LIZ = 0;
            c582770Mme11.LIZIZ = "client error";
        }
    }

    public final void LIZLLL() throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        String strLJ;
        JSONObject jSONObjectLIZJ;
        JSONObject jSONObjectLIZJ2;
        String strLJ2;
        LIZJ("realOpen");
        int i = 1;
        this.LJ = true;
        InterfaceC582490MmC interfaceC582490MmC = this.LIZJ;
        if (interfaceC582490MmC != null) {
            C591470N1q c591470N1q = this.LIZIZ;
            c591470N1q.getClass();
            try {
                jSONObjectLIZJ = C591470N1q.LIZJ("view_config", c591470N1q.LIZIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.di.api2", "gtacon", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (jSONObjectLIZJ != null && (jSONObjectLIZJ2 = C591470N1q.LIZJ("$conf", jSONObjectLIZJ)) != null && (strLJ2 = C591470N1q.LJ("taskConfig", jSONObjectLIZJ2)) != null) {
                jSONObject = new JSONObject(strLJ2);
            } else {
                jSONObject = null;
            }
            if (this.LJII.getDefaultTaskConfig() != null) {
                jSONObject2 = new JSONObject(this.LJII.getDefaultTaskConfig());
            } else {
                jSONObject2 = new JSONObject(this.LJIIIZ);
            }
            if (jSONObject != null && jSONObject.length() > 0) {
                LJ(jSONObject2, jSONObject);
            }
            if (Intrinsics.areEqual(this.LJII.getNeedAdaptiveParentType(), Boolean.TRUE)) {
                jSONObject2.putOpt("parent", LIZ());
            }
            C0N2Q.LIZ.getClass();
            C0N2L c0n2lLIZJ = C0N2Q.LIZJ(jSONObject2);
            if (this.LJII.getDefaultPopupConfig() != null) {
                jSONObject3 = new JSONObject(this.LJII.getDefaultPopupConfig());
            } else {
                jSONObject3 = new JSONObject(this.LJIIJ);
            }
            if (jSONObject != null) {
                try {
                    JSONObject jSONObject4 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "popup_config");
                    if (jSONObject4 != null && jSONObject4.length() > 0) {
                        LJ(jSONObject3, jSONObject4);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.sh.ma.di.nat12", "gjobsaf", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            JSONObject jSONObjectLIZJ3 = C591470N1q.LIZJ(MiPushMessage.KEY_EXTRA, this.LIZIZ.LIZJ);
            if (jSONObjectLIZJ3 == null || (strLJ = C591470N1q.LJ("enable_gray_popup", jSONObjectLIZJ3)) == null) {
                strLJ = "0";
            }
            jSONObject3.putOpt("gray_enable", Boolean.valueOf(Intrinsics.areEqual(strLJ, ProfileManager.VERSION)));
            C0N2Q.LIZ.getClass();
            C0N2V c0n2vLIZ = C0N2Q.LIZ(jSONObject3);
            if (c0n2vLIZ != null) {
                JSONObject jSONObject5 = new JSONObject();
                Iterator<String> itKeys = this.LIZIZ.LIZIZ.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object jSONObject6 = this.LIZIZ.LIZIZ.get(next);
                    if (jSONObject6 == null) {
                        jSONObject6 = new JSONObject();
                    }
                    jSONObject5.putOpt(next, jSONObject6);
                }
                JSONObject jSONObjectLIZJ4 = C591470N1q.LIZJ("view_config", this.LIZIZ.LIZIZ);
                if (jSONObjectLIZJ4 == null) {
                    jSONObjectLIZJ4 = new JSONObject();
                }
                jSONObject5.putOpt("ui_config", jSONObjectLIZJ4);
                jSONObject5.putOpt("currentEcomSceneID", C591470N1q.LJ("ecom_scene_id", this.LIZIZ.LIZ));
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("parent_type", LIZ());
                jSONObject7.put("source", "native");
                Iterator<String> itKeys2 = this.LIZIZ.LIZJ.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    jSONObject7.putOpt(next2, this.LIZIZ.LIZJ.get(next2));
                }
                jSONObject5.putOpt("popup_extra", jSONObject7);
                try {
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.sh.ma.di.nat12", "gdevper2gra4", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (this.LIZLLL.LIZLLL <= 7.3f) {
                    i = 3;
                }
                jSONObject5.put("devicePerfGrade", i);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C591470N1q.LJ("schema", this.LIZIZ.LIZIZ));
                String appendSchemaParams = this.LJII.getAppendSchemaParams();
                if (appendSchemaParams == null) {
                    appendSchemaParams = "";
                }
                sb.append(appendSchemaParams);
                C0N2P c0n2p = new C0N2P(c0n2vLIZ, StringBuilderCache.release(sb), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                this.LJI.LJ = System.currentTimeMillis();
                C0N2Q c0n2q = C0N2Q.LIZ;
                C0N17 c0n17 = new C0N17() { // from class: X.0N1r
                    @Override // X.C0N17
                    public final void onLoadSuccess() throws JSONException {
                        C591490N1s c591490N1s = this.LIZ.LJFF;
                        c591490N1s.LIZLLL = true;
                        c591490N1s.LJ = "";
                        c591490N1s.LIZ();
                        C591510N1u c591510N1u = this.LIZ.LJI;
                        if (!c591510N1u.LJI) {
                            c591510N1u.LJI = true;
                            c591510N1u.LJFF = System.currentTimeMillis();
                            JSONObject jSONObject8 = new JSONObject();
                            jSONObject8.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                            jSONObject8.put("enter_from", c591510N1u.LIZIZ.LIZJ);
                            jSONObject8.put("page_name", c591510N1u.LIZIZ.LIZIZ);
                            jSONObject8.put(Scene.SCENE_SERVICE, "popup");
                            jSONObject8.put("api_key", "marketing_resource_get");
                            jSONObject8.put("component", C591470N1q.LJ("component", c591510N1u.LIZJ.LIZIZ));
                            jSONObject8.put("plan_id", C591470N1q.LIZIZ("plan_id", c591510N1u.LIZJ.LIZIZ));
                            jSONObject8.put("card_source", "native");
                            jSONObject8.put("is_first_screen_finished", c591510N1u.LIZ.LIZ());
                            jSONObject8.put("data_on_result_time", c591510N1u.LIZ.LIZIZ() - c591510N1u.LIZIZ.LJ);
                            jSONObject8.put("data_parse_time", c591510N1u.LIZJ.LJ);
                            jSONObject8.put("load_data_time", c591510N1u.LIZLLL - c591510N1u.LIZIZ.LJ);
                            jSONObject8.put("card_logic_time", c591510N1u.LJ - c591510N1u.LIZLLL);
                            jSONObject8.put("load_dialog_time", c591510N1u.LJFF - c591510N1u.LJ);
                            jSONObject8.put("total_time", c591510N1u.LJFF - c591510N1u.LIZIZ.LJ);
                            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("homepage_coupon_popup_time", jSONObject8, "com.bytedance.android.shopping.mall.dialog.HomepageCouponPopupTime", "com.bytedance.android.shopping.mall.dialog.HomepageCouponPopupTime", "report", "()V", "0");
                        }
                    }

                    @Override // X.C0N17
                    public final void onLoadFailed(String str) {
                        C591490N1s c591490N1s = this.LIZ.LJFF;
                        c591490N1s.LIZLLL = false;
                        if (str != null) {
                            c591490N1s.LJ = str;
                        } else {
                            c591490N1s.LJ = "loadFailed unknown";
                        }
                        c591490N1s.LIZ();
                    }
                };
                c0n2q.getClass();
                C0N2Q.LIZIZ(interfaceC582490MmC, c0n2lLIZJ, c0n2p, c0n17);
            }
        }
    }

    public static void LIZJ(String... strArr) {
        for (int i = 0; i < strArr.length; i++) {
        }
    }

    public static void LJ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                jSONObject.put(next, jSONObject2.opt(next));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.di.nat12", "safpual", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C591460N1p(C583160MnH mallAbility, C591470N1q apiDataHelper, InterfaceC582490MmC interfaceC582490MmC, C591500N1t queryMapHelper) {
        NativeDialogConfig nativeDialogConfig;
        IHybridHostABService hostAB;
        Object value;
        Intrinsics.checkNotNullParameter(mallAbility, "mallAbility");
        Intrinsics.checkNotNullParameter(apiDataHelper, "apiDataHelper");
        Intrinsics.checkNotNullParameter(queryMapHelper, "queryMapHelper");
        this.LIZ = mallAbility;
        this.LIZIZ = apiDataHelper;
        this.LIZJ = interfaceC582490MmC;
        this.LIZLLL = queryMapHelper;
        this.LJFF = new C591490N1s(apiDataHelper, mallAbility, queryMapHelper);
        this.LJI = new C591510N1u(apiDataHelper, mallAbility, queryMapHelper);
        HybridAppInfoService.INSTANCE.getClass();
        if (HybridAppInfoService.LJIIJJI()) {
            try {
                nativeDialogConfig = (NativeDialogConfig) new Gson().fromJson("{\"enable_page_name\":[\"xtab_homepage\"],\"disable_component\":[\"redpack_rain_561124\"],\"disable_plan_id\":[],\"need_adaptive_parent_type\":true,\"default_task_config\":\"{\\\"group\\\":{\\\"name\\\":\\\"default\\\",\\\"strategy\\\":0},\\\"parent\\\":\\\"custom\\\",\\\"z_index\\\":0,\\\"priority\\\":0,\\\"must_show_on_visible\\\":true}\",\"default_popup_config\":\"{\\\"type\\\":1,\\\"width_percent\\\":100,\\\"height_percent\\\":100,\\\"enter_type\\\":\\\"center\\\",\\\"mask_intercept_event\\\":false,\\\"use_anim\\\":false,\\\"gray_enable\\\":false}\",\"append_schema_params\":\"&enable_animax=1&enable_canvas=true&enable_canvas_optimize=true&enable_dynamic_v8=true&disable_auto_expose=1\"}", NativeDialogConfig.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.di.nat12", "getLegouDefaultConfig", "java/lang/Exception", ProfileManager.VERSION);
                nativeDialogConfig = new NativeDialogConfig(null, null, null, null, null, null, null);
            }
            Intrinsics.checkNotNull(nativeDialogConfig);
        } else {
            nativeDialogConfig = new NativeDialogConfig(null, null, null, null, null, null, null);
        }
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ecom_mall_native_dailog_config", nativeDialogConfig)) != 0) {
            nativeDialogConfig = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ecom_mall_native_dailog_config");
        sb.append(", Value: ");
        sb.append(nativeDialogConfig);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        this.LJII = nativeDialogConfig;
        this.LJIIIIZZ = new C582770Mme();
        this.LJIIIZ = "{\"group\":{\"name\":\"default\",\"strategy\":0},\"parent\":\"custom\",\"z_index\":0,\"priority\":0,\"must_show_on_visible\":true}";
        this.LJIIJ = "{\"type\":1,\"width_percent\":100,\"height_percent\":100,\"enter_type\":\"center\",\"mask_intercept_event\":false,\"use_anim\":false,\"gray_enable\":false}";
        this.LJIIJJI = "__ECOM_INTERNAL_NO_POPUP_BUT_TOAST_SCHEMA__";
    }
}
