package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppSchemaParseHelper;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo;
import com.minigame.merge.miniapp.business.ui.BdpTitleBarService;
import com.minigame.merge.miniapp.game.DiversionTool;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.AppBrandLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Iq2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C482950Iq2 {
    public static final JSONObject LIZ = C472780IZd.LIZLLL("mgl_network_info_report");

    public static String LIZJ(BdpAppContext bdpAppContext) throws NumberFormatException {
        IBaseBundleVersionInfo currentVersionInfo;
        if (bdpAppContext == null) {
            return MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionStr();
        }
        BaseBundleModel baseBundle = ((JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)).getBaseBundle();
        if (baseBundle != null) {
            currentVersionInfo = baseBundle.getVersionInfo();
        } else {
            currentVersionInfo = MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo();
        }
        return currentVersionInfo.getUpdateVersionStr();
    }

    public static void LIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null && jSONObject2 != null) {
            try {
                jSONObject2.put("lib_version", jSONObject.opt("lib_version"));
                jSONObject2.put("miniapp_sdk_version", jSONObject.opt("miniapp_sdk_version"));
                jSONObject2.put("js_engine_version", jSONObject.opt("js_engine_version"));
                jSONObject2.put("dora_version", jSONObject.opt("dora_version"));
                jSONObject2.put("_param_for_special", jSONObject.opt("_param_for_special"));
                jSONObject2.put("mp_id", jSONObject.opt("mp_id"));
                jSONObject2.put("mp_gid", jSONObject.opt("mp_gid"));
                jSONObject2.put("mp_name", jSONObject.opt("mp_name"));
                jSONObject2.put("launch_from", jSONObject.opt("launch_from"));
                jSONObject2.put(Scene.SCENE_SERVICE, jSONObject.opt(Scene.SCENE_SERVICE));
                jSONObject2.put("sub_scene", jSONObject.opt("sub_scene"));
                jSONObject2.put("bdp_log", jSONObject.opt("bdp_log"));
                jSONObject2.put("location", jSONObject.opt("location"));
                jSONObject2.put("biz_location", jSONObject.opt("biz_location"));
                jSONObject2.put("tech_type", jSONObject.opt("tech_type"));
                jSONObject2.put("group_id", jSONObject.opt("group_id"));
                jSONObject2.put("room_id", jSONObject.opt("room_id"));
                jSONObject2.put("spu_id", jSONObject.opt("spu_id"));
                jSONObject2.put("ad_id", jSONObject.opt("ad_id"));
                jSONObject2.put("cid", jSONObject.opt("cid"));
                jSONObject2.put("poi_id", jSONObject.opt("poi_id"));
                jSONObject2.put("enter_source", jSONObject.opt("enter_source"));
                jSONObject2.put("poi_enter_page", jSONObject.opt("poi_enter_page"));
                jSONObject2.put("detail_enter_page", jSONObject.opt("detail_enter_page"));
                jSONObject2.put("detail_enter_method", jSONObject.opt("detail_enter_method"));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.EventHelper", "copyBasicCommonParams", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.eWithThrowable("tmg_EventHelper", "fetchCommonParams exp!", e);
            }
        }
    }

    public static JSONObject LIZIZ(BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo, JSONObject jSONObject) {
        boolean zOptBoolean;
        String str;
        JSONObject query;
        int i;
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.EventHelper", "gcomp", "org/json/JSONException", ProfileManager.VERSION);
                JSONObject jSONObject2 = new JSONObject();
                BdpLogger.e("tmg_EventHelper", e);
                return jSONObject2;
            }
        }
        if (schemaInfo != null && schemaInfo.isGame() && !TextUtils.isEmpty(schemaInfo.getAppId())) {
            if (((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).isNewUser(schemaInfo.getAppId())) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("game_new_user", i);
        }
        if (metaInfo != null) {
            if (metaInfo.isScGame) {
                jSONObject.put("engine_code", ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).getEngineCode(metaInfo));
            }
            jSONObject.put("mix_type", metaInfo.mixType);
        }
        jSONObject.put("lib_version", LIZJ(bdpAppContext));
        jSONObject.put("miniapp_sdk_version", MiniAppVersionHelper.INSTANCE.getFullAppSdkVersion());
        jSONObject.put("report_timestamp", System.currentTimeMillis());
        jSONObject.put("plugin_ver", HostAppInfoUtil.getHostInfo().getPluginVersion());
        JSONObject jSONObject3 = LIZ;
        if (jSONObject3 != null) {
            zOptBoolean = jSONObject3.optBoolean("net_quality", true);
        } else {
            zOptBoolean = true;
        }
        if (zOptBoolean) {
            jSONObject.put("net_quality", ((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).getNetQuality());
        }
        if (schemaInfo != null) {
            MiniAppSchemaParseHelper miniAppSchemaParseHelper = MiniAppSchemaParseHelper.INSTANCE;
            jSONObject.put("location", miniAppSchemaParseHelper.getLocation(schemaInfo));
            jSONObject.put("biz_location", miniAppSchemaParseHelper.getBizLocation(schemaInfo));
            jSONObject.put("start_page_url", schemaInfo.getStartPage());
            jSONObject.put("start_page_path", schemaInfo.getStartPagePath());
            if (schemaInfo.getQuery() != null) {
                String strOptString = schemaInfo.getQuery().optString("projectid");
                String strOptString2 = schemaInfo.getQuery().optString("promotionid");
                if (!TextUtils.isEmpty(strOptString)) {
                    jSONObject.put("project_id", strOptString);
                }
                if (!TextUtils.isEmpty(strOptString2)) {
                    jSONObject.put("promotion_id", strOptString2);
                }
            }
            if (schemaInfo.getBdpLog() != null) {
                jSONObject.put("is_soft_ad", schemaInfo.getBdpLog().optString("is_soft_ad"));
                if (schemaInfo.getBdpLog().has("if_dou")) {
                    jSONObject.put("if_dou", schemaInfo.getBdpLog().opt("if_dou"));
                }
            }
        }
        if (bdpAppContext == null) {
            AppBrandLogger.i("tmg_EventHelper", "appContext is null");
            return jSONObject;
        }
        jSONObject.put("unique_id", bdpAppContext.getUniqueId());
        if (bdpAppContext instanceof C484670Iso) {
            jSONObject.put("screen_split_rate", String.valueOf(((MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().getContainerViewInitHeightRate()));
            LaunchScheduler launchScheduler = (LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class);
            jSONObject.put("start_mode", launchScheduler.getStartMode());
            jSONObject.put("start_page_render_type", launchScheduler.getStartPageRenderType());
        }
        GameEngineType gameEngineType = ((LoadStateManager) bdpAppContext.getService(LoadStateManager.class)).curGameEngineType;
        if (gameEngineType != null) {
            String str2 = ((LoadStateManager) bdpAppContext.getService(LoadStateManager.class)).gameEngineVersion;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(gameEngineType.getType());
            sb.append("_");
            sb.append(str2);
            jSONObject.put("dora_version", StringBuilderCache.release(sb));
        }
        String uniqueId = bdpAppContext.getUniqueId();
        String strOptString3 = "";
        if (TextUtils.isEmpty(uniqueId)) {
            uniqueId = "";
        }
        jSONObject.put("session_id", uniqueId);
        jSONObject.put("group_id", ((DiversionTool) bdpAppContext.getService(DiversionTool.class)).getRealtimeGroupId());
        String realtimeRoomId = ((DiversionTool) bdpAppContext.getService(DiversionTool.class)).getRealtimeRoomId();
        if (TextUtils.isEmpty(realtimeRoomId)) {
            realtimeRoomId = "";
        }
        jSONObject.put("room_id", realtimeRoomId);
        jSONObject.put("spu_id", ((DiversionTool) bdpAppContext.getService(DiversionTool.class)).getPOIId());
        String adId = ((DiversionTool) bdpAppContext.getService(DiversionTool.class)).getAdId();
        if (TextUtils.isEmpty(adId)) {
            if (schemaInfo == null) {
                schemaInfo = bdpAppContext.getAppInfo().getSchemeInfo();
            }
            if (schemaInfo != null && (query = schemaInfo.getQuery()) != null) {
                strOptString3 = query.optString("adid", "");
            }
        } else {
            strOptString3 = adId;
        }
        jSONObject.put("ad_id", strOptString3);
        jSONObject.put("cid", ((DiversionTool) bdpAppContext.getService(DiversionTool.class)).getCId());
        jSONObject.put("poi_id", ((DiversionTool) bdpAppContext.getService(DiversionTool.class)).getSpuId());
        jSONObject.put("enter_source", ((DiversionTool) bdpAppContext.getService(DiversionTool.class)).getEnterSource());
        jSONObject.put("poi_enter_page", ((DiversionTool) bdpAppContext.getService(DiversionTool.class)).getPoiEnterPage());
        jSONObject.put("detail_enter_page", ((DiversionTool) bdpAppContext.getService(DiversionTool.class)).getDetailEnterMethod());
        jSONObject.put("detail_enter_method", ((DiversionTool) bdpAppContext.getService(DiversionTool.class)).getDetailEnterPage());
        AbsBdpTitleBar topTitleBar = ((BdpTitleBarService) bdpAppContext.getService(BdpTitleBarService.class)).getTopTitleBar();
        if (topTitleBar != null) {
            if (topTitleBar.isLightBackground()) {
                str = "light";
            } else {
                str = "dark";
            }
            jSONObject.put("menu_btn_display_mode", str);
            return jSONObject;
        }
        return jSONObject;
    }

    public static void LIZLLL(SchemaInfo schemaInfo, String str, String str2, String str3, String str4, long j, String str5, String str6) {
        JSONObject jSONObjectLIZIZ = LIZIZ(null, schemaInfo, null, null);
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObjectLIZIZ.put("mp_id", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                jSONObjectLIZIZ.put("launch_from", str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                jSONObjectLIZIZ.put(Scene.SCENE_SERVICE, str3);
            }
            if (!TextUtils.isEmpty(str4)) {
                jSONObjectLIZIZ.put("sub_scene", str4);
            }
            jSONObjectLIZIZ.put("_param_for_special", "micro_game");
            jSONObjectLIZIZ.put("duration", j);
            jSONObjectLIZIZ.put("result_type", str5);
            jSONObjectLIZIZ.put("error_msg", str6);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.EventHelper", "mpInitResult", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C485620IuL.LJII("mp_init_result", jSONObjectLIZIZ);
    }
}
