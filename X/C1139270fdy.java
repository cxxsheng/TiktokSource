package X;

import O.O;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeActivitySettingsManager;
import com.ss.android.ugc.aweme.experiment.LiteTaskExperiment;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.goldbooster_api.ICoinAwardExitService;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.dummy.ProxySchemaDummyServiceImpl;
import com.ss.android.ugc.aweme.utils.BoeUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.campaign.log.UGAllLinksManager;
import com.ss.android.ugc.pendant_base.impl.PendantTypeService;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0fdy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1139270fdy implements InterfaceC1138870fdK {
    public static long LIZ;
    public static String LIZIZ;
    public static String LIZJ;
    public static C1139290fe0 LIZLLL;
    public static long LJ;
    public static String LJFF;

    public static boolean LJII() {
        C1139290fe0 c1139290fe0LIZJ = LIZJ();
        if (c1139290fe0LIZJ != null) {
            return c1139290fe0LIZJ.LIZIZ();
        }
        return true;
    }

    static {
        C1139270fdy c1139270fdy = new C1139270fdy();
        LIZ = -1L;
        DowngradeActivitySettingsManager.LIZIZ().LIZ(c1139270fdy);
        LIZIZ = "";
        LIZJ = "";
        LIZLLL = InterfaceC1139280fdz.LIZ;
        LJ = System.currentTimeMillis();
        LJFF = "";
    }

    public static C1139290fe0 LIZJ() {
        if (System.currentTimeMillis() > LJ) {
            ABManager aBManager = ABManager.getInstance();
            C1139290fe0 c1139290fe0 = InterfaceC1139280fdz.LIZ;
            C1139290fe0 c1139290fe02 = (C1139290fe0) aBManager.getValueSafely(true, "task_page_config", 31744, C1139290fe0.class, c1139290fe0);
            if (c1139290fe02 != null) {
                LJ = System.currentTimeMillis() + 60000;
                LIZLLL = c1139290fe02;
                return c1139290fe02;
            }
            return c1139290fe0;
        }
        return LIZLLL;
    }

    public static String LJ() {
        if (TextUtils.isEmpty(LJFF)) {
            LJFF = LIZLLL(true, false, false);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJFF);
        sb.append(LIZJ);
        return StringBuilderCache.release(sb);
    }

    public static long LIZIZ() {
        ALog.i("TaskPageExperiment", "getCurLastGeckoVersion() 执行 mLastGeckoVersion = " + LIZ);
        long jLongValue = 0;
        if (LIZ >= 0) {
            ALog.i("TaskPageExperiment", "getCurLastGeckoVersion() gecko版本已经赋值过，直接return: " + LIZ);
            return LIZ;
        }
        try {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath() + "/offlineX/f223c6c03fc71345c464c6bac69ed8a8/gecko_hybrid_prefetch_config");
            if (file.isDirectory()) {
                ALog.i("TaskPageExperiment", "getPrefetchConfig() channelFolder 为一个目录");
                Long lLIZ = C1540780q5Z.LIZ(file);
                if (lLIZ != null && lLIZ.longValue() > 0) {
                    jLongValue = lLIZ.longValue();
                }
                LIZ = jLongValue;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ab.tas4", "gcur1lasgecve", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.i("TaskPageExperiment", "getPrefetchConfig() 异常了: " + th.getLocalizedMessage());
        }
        return LIZ;
    }

    public static void LJIIIZ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (sessionId.length() > 0) {
            UGAllLinksManager.INSTANCE.getClass();
            LIZJ = UGAllLinksManager.LIZIZ(sessionId);
        }
    }

    public static String LIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (!PendantTypeService.LJIIJ().LJI()) {
            return schema;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(schema);
        sb.append("&show_allowance_tab=");
        String strRelease = StringBuilderCache.release(sb);
        if (C1139240fdv.LIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("ALLOWANCE");
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append("COIN");
        return StringBuilderCache.release(sb3);
    }

    public static boolean LJI(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                Uri uri = Uri.parse(str);
                if (uri != null && Intrinsics.areEqual(ProfileManager.VERSION, uri.getQueryParameter("use_ug_container"))) {
                    ALog.i("TaskPageExperiment", "isUseUGContainer() 为ug容器");
                    return true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ab.tas4", "isugtatabcon4sc", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.i("TaskPageExperiment", O.C("isUseUGContainer() 异常，走旧容器逻辑，", th.getLocalizedMessage()));
            }
        }
        ALog.i("TaskPageExperiment", "isUseUGContainer() 不是ug容器");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(android.net.Uri.Builder r15) {
        /*
            com.ss.android.ugc.aweme.aweme_luckydog_api.settings.UgTaskPageData r0 = X.C1147950fry.LIZ()
            if (r0 == 0) goto Lc
            boolean r0 = r0.LJIIIZ()
            if (r0 == 0) goto Lbd
        Lc:
            java.lang.String r4 = "TaskPageExperiment"
            java.lang.String r0 = "replaceTaskUrlToContainerUG() 开启了gecko兼容appVersion参数"
            com.ss.android.agilelogger.ALog.i(r4, r0)
            long r2 = LIZIZ()
            com.ss.android.ugc.aweme.aweme_luckydog_api.settings.UgTaskPageData r0 = X.C1147950fry.LIZ()
            r6 = 0
            if (r0 == 0) goto L27
            long r0 = r0.LJII()
            int r5 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r5 > 0) goto L2a
        L27:
            r0 = 388541891(0x1728adc3, double:1.919652003E-315)
        L2a:
            java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r5 = "replaceTaskUrlToContainerUG() gecko版本信息，curGeckoVersion = "
            r6.append(r5)
            r6.append(r2)
            java.lang.String r7 = ", targetGeckoVersion = "
            r6.append(r7)
            r6.append(r0)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r6)
            com.ss.android.agilelogger.ALog.i(r4, r5)
            int r5 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r5 >= 0) goto Lbd
            com.bytedance.ies.ugc.appcontext.AppContextManager r5 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            java.lang.String r6 = r5.getVersionName()
            java.lang.StringBuilder r8 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r5 = "replaceTaskUrlToContainerUG() isUseUGContainer() 为ug容器，gecko版本过低，增加参数兼容appVersion参数，防止页面异常，versionCodeStr = "
            r8.append(r5)
            r8.append(r6)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r8)
            com.ss.android.agilelogger.ALog.i(r4, r5)
            java.lang.String r5 = "dy_lite_version_code"
            r15.appendQueryParameter(r5, r6)
            java.lang.String r8 = "onDyLiteAppVersionCompatible() cur_gecko_version = "
            org.json.JSONObject r10 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Laa
            r10.<init>()     // Catch: java.lang.Throwable -> Laa
            java.lang.String r5 = "cur_gecko_version"
            r10.put(r5, r2)     // Catch: java.lang.Throwable -> Laa
            java.lang.String r5 = "target_gecko_version"
            r10.put(r5, r0)     // Catch: java.lang.Throwable -> Laa
            java.lang.String r5 = "dylite_app_version"
            r10.put(r5, r6)     // Catch: java.lang.Throwable -> Laa
            java.lang.String r9 = "dy_lite_app_version"
            java.lang.String r11 = "com.ss.android.ugc.aweme.abtest.TaskPageExperimentHelper"
            java.lang.String r12 = "com.ss.android.ugc.aweme.abtest.TaskPageExperimentHelper"
            java.lang.String r13 = "onDyLiteAppVersionEvent"
            java.lang.String r14 = "(JJLjava/lang/String;)V"
            java.lang.String r15 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.appLogNewUtilsOnEventV3(r9, r10, r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> Laa
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Laa
            r5.<init>(r8)     // Catch: java.lang.Throwable -> Laa
            r5.append(r2)     // Catch: java.lang.Throwable -> Laa
            r5.append(r7)     // Catch: java.lang.Throwable -> Laa
            r5.append(r0)     // Catch: java.lang.Throwable -> Laa
            java.lang.String r0 = ", dyLiteAppVersion = "
            r5.append(r0)     // Catch: java.lang.Throwable -> Laa
            r5.append(r6)     // Catch: java.lang.Throwable -> Laa
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> Laa
            com.ss.android.agilelogger.ALog.i(r4, r0)     // Catch: java.lang.Throwable -> Laa
            return
        Laa:
            r5 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ab.tas4"
            java.lang.String r0 = "odylitappvee"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r3, r2)
            java.lang.String r0 = r5.getLocalizedMessage()
            com.ss.android.agilelogger.ALog.i(r4, r0)
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1139270fdy.LJFF(android.net.Uri$Builder):void");
    }

    public static String LJIIIIZZ(String str) {
        if (str == null) {
            return str;
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "://polaris/lynx", false, 2, (Object) null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("replaceTaskUrlToContainerUG() 已经是polaris的schema, return; url = ");
            sb.append(str);
            ALog.i("TaskPageExperiment", StringBuilderCache.release(sb));
            return str;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri != null && Intrinsics.areEqual(ProfileManager.VERSION, uri.getQueryParameter("use_ug_container"))) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("isUseUGContainer() 为ug容器，替换schema, ori_url = ");
                sb2.append(str);
                ALog.i("TaskPageExperiment", StringBuilderCache.release(sb2));
                Uri.Builder builderBuildUpon = Uri.parse("sslocal://polaris/lynxview").buildUpon();
                Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                for (String str2 : queryParameterNames) {
                    builderBuildUpon.appendQueryParameter(str2, uri.getQueryParameter(str2));
                }
                builderBuildUpon.appendQueryParameter("use_bullet_container", ProfileManager.VERSION);
                LJFF(builderBuildUpon);
                String string = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("isUseUGContainer() 为ug容器，替换schema, new_url = ");
                sb3.append(string);
                ALog.i("TaskPageExperiment", StringBuilderCache.release(sb3));
                return string;
            }
            ALog.i("TaskPageExperiment", "isUseUGContainer() 没有标记，不是ug容器");
            return str;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ab.tas4", "reptaurtcon4ug", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.i("TaskPageExperiment", th.getLocalizedMessage());
            return str;
        }
    }

    public static String LIZLLL(boolean z, boolean z2, boolean z3) {
        String strRelease;
        String str;
        String strLJ;
        ICoinAwardExitService coinAwardExitService;
        C1139330fe4.LIZ("task_page_get_url", "getTaskPageUrl START", "TaskPageExperiment");
        C1139310fe2 c1139310fe2 = C1139320fe3.LIZ;
        if (c1139310fe2.LIZJ()) {
            C1139330fe4.LIZ("task_page_get_url", "GoldContainerExperiment is open. use experiment url", "TaskPageExperiment");
            strRelease = c1139310fe2.LIZIZ();
        } else {
            C1139330fe4.LIZ("task_page_get_url", "GoldContainerExperiment 实验关闭，走default", "TaskPageExperiment");
            BoeUtils.inst().isEnableBoe();
            if (LJII()) {
                if (!TextUtils.isEmpty(LIZIZ) && !z2) {
                    C1139330fe4.LIZIZ("task_page_get_url", "getDefaultUrl. UseBulletContainerExperiment is open, 本身有值，使用缓存", "TaskPageExperiment");
                } else {
                    C1139330fe4.LIZIZ("task_page_get_url", "getDefaultUrl. UseBulletContainerExperiment is open, redirect by proxy", "TaskPageExperiment");
                    if (!z3) {
                        str = "sslocal://router/proxy?_proxy_id_=luckycat_task_page";
                    } else {
                        str = "sslocal://router/proxy?_proxy_id_=luckycat_task_page_half_screen";
                    }
                    String strReplaceSchema = ProxySchemaDummyServiceImpl.LIZ().replaceSchema(str);
                    LIZIZ = strReplaceSchema;
                    if (TextUtils.isEmpty(strReplaceSchema) || Intrinsics.areEqual("sslocal://router/proxy?_proxy_id_=luckycat_task_page", LIZIZ)) {
                        LIZIZ = "sslocal://polaris/lynxview?surl=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fgrowth%2Fluckycat%2Flynx%2Fdlite-incentive-center%2Ftask_page%2Ftemplate.js&bdx_launch_mode=clear_top&send_clear_top_event=1&bdx_tag=task_v2&bundle=task_page%2Ftemplate.js&campaign_shake_disable=1&channel=dlite-incentive-center&ab_params=dlite_fe_libra&disable_auto_expose=1&disable_share=1&enable_advanced_monitor=1&enable_canvas=1&enable_canvas_optimize=1&enable_fe_injection=1&enable_perf_collection=1&group=-1&hide_nav_bar=1&memory_cache_priority=high&prefetch_business=lucky_page&prefetch_to_props=1&share_group=0&should_full_screen=1&show_loading=1&show_native_tab_close=0&user_domain_storage_keys=__resourceList%2C__metaData%2C__TEMP_BUSINESS_DATA%2C__mango25_luckycards__boostify_storage_data%2C__mango25_cards_detail_video_muted_key%2C__mango25_cards__tooltip__show%2C__mango25_cards__cache__data_v1%2C__mango25_luckytrain__boostify_storage_data%2C__mango25_unionflavor__boostify_storage_data%2C__mango25_unionflavor__tooltip__show&trans_status_bar=1&use_bdx=1&use_bullet_container=1&use_xbridge3=1&activate_builtin=1&accessKey=5732db7721bbec6f51a3dde6714837a2&static_settings_keys_decoded=activity_info.task_page_entrance.activity_common.fe_resource,activity_info.ug_fund.dy_custom.fe,activity_info.mango25.activity_common.fe_resource,activity_info.mango25_luckycards.activity_common.fe_resource,activity_info.mango25_luckytrain.activity_common.fe_resource,activity_info.mango25_unionflavor.activity_common.fe_resource,activity_info.pitaya24_lottery.activity_common.fe_resource&dynamic_settings_keys=activity_info.nation24_journey.activity_common,activity_info.mango25.activity_common,entry_info.entry_items,activity_info.mango25_luckycards.activity_common,activity_info.mango25_luckytrain.activity_common,activity_info.mango25_unionflavor.activity_common&bullet_storage_keys=__activity_sdk_storage,TASKIT_MODAL_DISPLAY_STORAGE,__sdk_mango25_luckycards_injection,__sdk_mango25_luckycards_storage,TASKIT_MODAL_DISPLAY_STORAGE,__mango25_cards__tooltip__show,__mango25_luckytrain_local_extra,__mango25_luckytrain_local_main_state,__mango25_unionflavor_storage_main&pivot_in_task_page=1&enable_dynamic_v8=1&use_ktx2_transcoder=1&enable_preload=all&enable_prefetch=1&enable_vsync_aligned_message_loop=1&use_ug_container=1&loader_name=forest&hot_spot_optimization=1";
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("task_page_get_url getDefaultUrl() taskPage proxy没有找到真实schema, 设置默认schema: taskPageUrl = ");
                        sb.append(LIZIZ);
                        ALog.i("TaskPageExperiment", StringBuilderCache.release(sb));
                    }
                }
                C1139330fe4.LIZ("task_page_get_url", "getDefaultUrl. UseBulletContainerExperiment is open. use cached url", "TaskPageExperiment");
                strRelease = LIZIZ;
            } else {
                C1139330fe4.LIZ("task_page_get_url", "getDefaultUrl. UseBulletContainerExperiment is closed. use default web url", "TaskPageExperiment");
                strRelease = "https://aweme.snssdk.com/luckycat/aweme_fission/page/task/?hide_bar=1&hide_back_btn=1&page_keep_alive=1";
            }
        }
        if (!z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(LIZJ);
            strRelease = StringBuilderCache.release(sb2);
        }
        JsonObject jsonObject = LiteTaskExperiment.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<String> setKeySet = ((JsonObject) LiteTaskExperiment.LIZIZ.getValue()).keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        for (String str2 : setKeySet) {
            String asString = ((JsonObject) LiteTaskExperiment.LIZIZ.getValue()).get(str2).getAsString();
            Intrinsics.checkNotNull(str2);
            if (str2.length() > 0) {
                Intrinsics.checkNotNull(asString);
                if (asString.length() > 0) {
                    linkedHashMap.put(str2, asString);
                }
            }
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append('&');
            sb3.append((String) entry.getKey());
            sb3.append('=');
            sb3.append((String) entry.getValue());
            strRelease = StringBuilderCache.release(sb3);
        }
        IGoldBoosterService iGoldBoosterService = (IGoldBoosterService) ServiceManagerExt.getOrNull(IGoldBoosterService.class);
        if (iGoldBoosterService != null && (coinAwardExitService = iGoldBoosterService.getCoinAwardExitService()) != null) {
            strLJ = coinAwardExitService.LJ();
        } else {
            strLJ = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(strLJ)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            sb4.append(strLJ);
            strRelease = StringBuilderCache.release(sb4);
        }
        String strLIZ = LIZ(strRelease);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("getTaskPageUrl END. url=");
        sb5.append(strLIZ);
        C1139330fe4.LIZ("task_page_get_url", StringBuilderCache.release(sb5), "TaskPageExperiment");
        return strLIZ;
    }
}
