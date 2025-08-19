package X;

import android.os.Build;
import android.util.ArrayMap;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.minigame.merge.app.miniapp.core.MiniAppIniter;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.language.LocaleManager;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.interaction.util.InteractionSdkKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.minigame.merge.miniapp.game.DiversionTool;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.scene.BdpMiniGameSceneService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.event.origin.OriginHelper;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.util.TimeMeter;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ip0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C482310Ip0 extends C482950Iq2 {
    public static final /* synthetic */ int LIZIZ = 0;

    public static JSONArray LJII(BdpAppContext bdpAppContext) {
        if (InteractionSdkKt.openGameUseInteractionSdk(bdpAppContext.getAppInfo().getSchemeInfo())) {
            return null;
        }
        final JSONArray jSONArray = new JSONArray();
        ((PkgSources) bdpAppContext.getService(PkgSources.class)).loadMiniGameFileDao().map(new ICnCall() { // from class: X.0IVx
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow) {
                JSONArray jSONArray2 = jSONArray;
                for (MiniAppPkgInfo miniAppPkgInfo : ((MiniAppFileDao) obj).metaInfo.getPkgList()) {
                    if (miniAppPkgInfo.isSharedPlugin()) {
                        jSONArray2.put(miniAppPkgInfo.root);
                    }
                }
                return null;
            }
        }).start();
        if (jSONArray.length() == 0) {
            return null;
        }
        return jSONArray;
    }

    public static void LJJIIJ(BdpAppContext bdpAppContext) {
        C473260IaP c473260IaP = new C473260IaP("mp_game_run_error", bdpAppContext, null, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Build.BRAND);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        String str = Build.MODEL;
        sb.append(str);
        c473260IaP.LIZ.kv("device_identify", StringBuilderCache.release(sb));
        c473260IaP.LIZ.kv("device_model", str);
        c473260IaP.LIZ.kv("error_msg", "onSetupError");
        c473260IaP.LIZ();
    }

    public static String LJI(BdpAppContext bdpAppContext) {
        LoadStateManager loadStateManager = (LoadStateManager) bdpAppContext.getService(LoadStateManager.class);
        if (!loadStateManager.isLocalMeta) {
            return "";
        }
        if (InteractionSdkKt.openGameUseInteractionSdk(bdpAppContext.getAppInfo().getSchemeInfo())) {
            return "local_meta";
        }
        int i = loadStateManager.startUpSubPkgCount;
        if (i == 1) {
            if (!loadStateManager.isLocalBasePkg) {
                return "local_meta";
            }
            return "restart";
        }
        if (i >= 2) {
            if (loadStateManager.isLocalBasePkg) {
                if (loadStateManager.isLocalSubPkg || loadStateManager.isLocalPlugPkg) {
                    return "restart";
                }
                return "part_cache";
            }
            if (!loadStateManager.isLocalSubPkg || !loadStateManager.isLocalPlugPkg) {
                return "local_meta";
            }
            return "part_cache";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WTF: pkgCount = ");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static void LJIILIIL(final int i, final BdpAppContext bdpAppContext) {
        C0J9U.LJFF(new Runnable() { // from class: X.0Ip4
            public CallbackRunnable _d_p;
            public final /* synthetic */ String b = "create_fans_group";

            @Override // java.lang.Runnable
            public final void run() {
                C473260IaP c473260IaP = new C473260IaP("mp_auth_apply_result", bdpAppContext, null, null);
                c473260IaP.LIZIZ(this.b, "auth_name");
                c473260IaP.LIZIZ(Integer.valueOf(i), "auth_apply_result");
                c473260IaP.LIZ();
            }
        }, ThreadPools.defaults(), true);
    }

    public static void LJJJJIZL(final BdpAppContext bdpAppContext, final String str) {
        C0J9U.LJFF(new Runnable() { // from class: X.0Ip3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_technology_msg", bdpAppContext, null, null);
                c473260IaPLIZ.LIZ.kv("device_model", Build.MODEL);
                c473260IaPLIZ.LIZ.kv("msg", str);
                c473260IaPLIZ.LIZ();
            }
        }, ThreadPools.defaults(), true);
    }

    public static void LJIIIZ(BdpAppContext bdpAppContext, String str) {
        C473260IaP c473260IaP = new C473260IaP("mp_account_follow_result", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("result", str);
        c473260IaP.LIZ();
    }

    public static void LJIIJ(BdpAppContext bdpAppContext, Boolean bool) {
        String str;
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_account_follow_toast_show", bdpAppContext, null, null);
        if (bool.booleanValue()) {
            str = "success";
        } else {
            str = "fail";
        }
        c473260IaPLIZ.LIZ.kv("toast_type", str);
        c473260IaPLIZ.LIZ();
    }

    public static void LJIILJJIL(BdpAppContext bdpAppContext, String str) {
        C473260IaP c473260IaP = new C473260IaP("mp_auth_alert_result", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("result", str);
        c473260IaP.LIZ();
    }

    public static void LJ(BdpAppContext bdpAppContext, C473260IaP c473260IaP) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject = new JSONObject(bdpAppContext.getAppInfo().getBdpLog());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ev.inn18", "apsprtap", "org/json/JSONException", ProfileManager.VERSION);
        }
        if (jSONObject.has("user_task_state")) {
            c473260IaP.LIZIZ(jSONObject.optString("user_task_state"), "user_task_state");
        }
        if (jSONObject.has("btn_state")) {
            c473260IaP.LIZIZ(jSONObject.optString("btn_state"), "btn_state");
        }
    }

    public static void LJIJ(BdpAppContext bdpAppContext, String str) {
        C473260IaP c473260IaP = new C473260IaP("mp_exit_popups_show", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("start_type", str);
        c473260IaP.LIZ.kv("mp_id_list", null);
        if (!"download".equals(str)) {
            c473260IaP.LIZ.kv("launch_from", "in_mp");
            c473260IaP.LIZ.kv("entrance_form", "in_mp");
            c473260IaP.LIZ.kv(Scene.SCENE_SERVICE, ((BdpMiniGameSceneService) BdpManager.getInst().getService(BdpMiniGameSceneService.class)).getScene("in_mp".toUpperCase()));
            c473260IaP.LIZIZ("exit_popups", "location");
        }
        c473260IaP.LIZ();
    }

    public static void LJJIJ(BdpAppContext bdpAppContext, String str) {
        IAppInfo appInfo = bdpAppContext.getAppInfo();
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_popup_show", bdpAppContext, null, null);
        c473260IaPLIZ.LIZ.kv("mp_id", appInfo.getAppId());
        c473260IaPLIZ.LIZ.kv("mp_gid", appInfo.getTtId());
        c473260IaPLIZ.LIZ.kv("mp_name", appInfo.getAppName());
        c473260IaPLIZ.LIZ.kv("popup_name", str);
        c473260IaPLIZ.LIZ.kv(Scene.SCENE_SERVICE, ((BdpMiniGameSceneService) BdpManager.getInst().getService(BdpMiniGameSceneService.class)).getScene("in_mp".toUpperCase()));
        c473260IaPLIZ.LIZ.kv("launch_from", "in_mp");
        c473260IaPLIZ.LIZ.kv("entrance_form", "in_mp");
        c473260IaPLIZ.LIZ.kv("location", "exit_popups");
        c473260IaPLIZ.LIZ();
    }

    public static void LJIIL(BdpAppContext bdpAppContext, int i, String str) {
        C473260IaP c473260IaP = new C473260IaP("mp_notice_pop_show", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("notice_type", str);
        c473260IaP.LIZ.kv("loading_status", Integer.valueOf(i));
        c473260IaP.LIZ();
    }

    public static void LJIJJLI(int i, String str, BdpAppContext bdpAppContext) {
        C473260IaP c473260IaP = new C473260IaP("mp_follow_card_api_callback", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("is_show", str);
        c473260IaP.LIZ.kv("follow_cnt", Integer.valueOf(i));
        c473260IaP.LIZ();
    }

    public static void LJJIL(BdpAppContext bdpAppContext, String str, String str2) {
        C473260IaP c473260IaP = new C473260IaP("mp_share_area_click", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("result_type", str);
        c473260IaP.LIZ.kv("function_from", str2);
        c473260IaP.LIZ();
    }

    public static void LJJJJZI(int i, String str, BdpAppContext bdpAppContext) {
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_wallet_cashier_result", bdpAppContext, null, null);
        c473260IaPLIZ.LIZ.kv("code", Integer.valueOf(i));
        c473260IaPLIZ.LIZ.kv("msg", str);
        c473260IaPLIZ.LIZ();
    }

    public static void LJJIJIL(BdpAppContext bdpAppContext, String str, String str2) {
        C473260IaP c473260IaP = new C473260IaP("mp_publish_popup_click", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("content_type", "screen_record");
        c473260IaP.LIZ.kv("click_result", str);
        c473260IaP.LIZ.kv("position", str2);
        LJ(bdpAppContext, c473260IaP);
        c473260IaP.LIZ();
    }

    public static void LJJIIZI(BdpAppContext bdpAppContext, String str, String str2) {
        IAppInfo appInfo = bdpAppContext.getAppInfo();
        C473260IaP c473260IaP = new C473260IaP("mp_popup_click", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("mp_id", appInfo.getAppId());
        c473260IaP.LIZ.kv("mp_gid", appInfo.getTtId());
        c473260IaP.LIZ.kv("mp_name", appInfo.getAppName());
        c473260IaP.LIZ.kv("popup_name", str);
        c473260IaP.LIZ.kv(Scene.SCENE_SERVICE, ((BdpMiniGameSceneService) BdpManager.getInst().getService(BdpMiniGameSceneService.class)).getScene("in_mp".toUpperCase()));
        c473260IaP.LIZ.kv("launch_from", "in_mp");
        c473260IaP.LIZ.kv("entrance_form", "in_mp");
        c473260IaP.LIZ.kv("location", "exit_popups");
        c473260IaP.LIZ.kv("result_type", str2);
        if ("microgame".equals(str2)) {
            c473260IaP.LIZ.kv("target_mp_id", "");
            c473260IaP.LIZ.kv("target_mp_name", "");
            c473260IaP.LIZIZ(-1, "order");
        }
        c473260IaP.LIZ();
    }

    public static void LJJJJLI(final BdpAppContext bdpAppContext, final boolean z, final String str, final long j) {
        C0J9U.LJFF(new Runnable() { // from class: X.0IYz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_version_info", bdpAppContext, null, null);
                c473260IaPLIZ.LIZ.kv("is_latest_version", Integer.valueOf(z ? 1 : 0));
                c473260IaPLIZ.LIZ.kv("current_version", str);
                c473260IaPLIZ.LIZ.kv("current_version_code", Long.valueOf(j));
                c473260IaPLIZ.LIZ();
            }
        }, ThreadPools.backGround(), true);
    }

    public static void LJIILLIIL(final C484670Iso c484670Iso, final String str, final long j, final String str2) {
        C0J9U.LJFF(new Runnable() { // from class: X.0IaW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_cpjs_load_result", c484670Iso, null, null);
                c473260IaPLIZ.LIZ.kv("duration", Long.valueOf(j));
                c473260IaPLIZ.LIZ.kv("result_type", str);
                c473260IaPLIZ.LIZ.kv("error_msg", str2);
                c473260IaPLIZ.LIZ.kv("load_type", C482310Ip0.LJI(c484670Iso));
                c473260IaPLIZ.LIZ.kv("subpackage", ((LoadStateManager) c484670Iso.getService(LoadStateManager.class)).getStartUpSubPkgType());
                c473260IaPLIZ.LIZ();
            }
        }, ThreadPools.backGround(), true);
    }

    public static void LJIL(final BdpAppContext bdpAppContext, final String str, final long j, final String str2) {
        C0J9U.LJFF(new Runnable() { // from class: X.0IaX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_js_load_result", bdpAppContext, null, null);
                c473260IaPLIZ.LIZ.kv("result_type", str);
                c473260IaPLIZ.LIZ.kv("duration", Long.valueOf(j));
                c473260IaPLIZ.LIZ.kv("error_msg", str2);
                c473260IaPLIZ.LIZ.kv("load_type", C482310Ip0.LJI(bdpAppContext));
                c473260IaPLIZ.LIZ();
            }
        }, ThreadPools.backGround(), true);
    }

    public static void LJJIIZ(BdpAppContext bdpAppContext, String str, String str2, boolean z) {
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ(str, bdpAppContext, null, null);
        c473260IaPLIZ.LIZ.kv("btn_type", str2);
        c473260IaPLIZ.LIZ.kv("isReady", Integer.valueOf(z ? 1 : 0));
        c473260IaPLIZ.LIZ();
    }

    public static void LJJIJL(final BdpAppContext bdpAppContext, final String str, final long j, final String str2) {
        C0J9U.LJFF(new Runnable() { // from class: X.0IZ2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_render_result", bdpAppContext, null, null);
                c473260IaPLIZ.LIZ.kv("result_type", str);
                c473260IaPLIZ.LIZ.kv("duration", Long.valueOf(j));
                c473260IaPLIZ.LIZ.kv("error_msg", str2);
                c473260IaPLIZ.LIZ();
            }
        }, ThreadPools.backGround(), true);
    }

    public static void LJIIIIZZ(BdpAppContext bdpAppContext, String str, String str2, Boolean bool) {
        C473260IaP c473260IaP = new C473260IaP("mp_account_follow_check_result", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("_param_for_special", "micro_game");
        c473260IaP.LIZ.kv("mp_id", str);
        c473260IaP.LIZ.kv("mp_name", str2);
        c473260IaP.LIZ.kv("result", Integer.valueOf(bool.booleanValue() ? 1 : 0));
        c473260IaP.LIZ();
    }

    public static void LJIIJJI(BdpAppContext bdpAppContext, int i, String str, String str2) {
        C473260IaP c473260IaP = new C473260IaP("mp_notice_pop_click", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("notice_type", str);
        c473260IaP.LIZ.kv("btn_type", str2);
        c473260IaP.LIZ.kv("loading_status", Integer.valueOf(i));
        c473260IaP.LIZ();
    }

    public static void LJIILL(BdpAppContext bdpAppContext, int i, int i2, String str) {
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_cloud_play_status", bdpAppContext, null, null);
        c473260IaPLIZ.LIZ.kv("minigame_type", Integer.valueOf(i));
        c473260IaPLIZ.LIZ.kv("play_state", Integer.valueOf(i2));
        c473260IaPLIZ.LIZ.kv("play_state_reason", str);
        c473260IaPLIZ.LIZ();
    }

    public static void LJIJI(BdpAppContext bdpAppContext, String str, String str2, String str3) {
        C473260IaP c473260IaP = new C473260IaP("mp_face_auth_popup_click", bdpAppContext, bdpAppContext.getAppInfo().getSchemeInfo(), null);
        c473260IaP.LIZ.kv("start_type", str);
        c473260IaP.LIZ.kv("click_type", str2);
        c473260IaP.LIZ.kv("pay_type", str3);
        c473260IaP.LIZ();
    }

    public static void LJJIJIIJI(BdpAppContext bdpAppContext, String str, String str2, String str3) {
        C473260IaP c473260IaP = new C473260IaP("mp_privacy_btn_click", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("btn_type", str);
        c473260IaP.LIZ.kv("btn_status", str2);
        c473260IaP.LIZ.kv("click_type", str3);
        c473260IaP.LIZ();
    }

    public static void LJJIJLIJ(BdpAppContext bdpAppContext, String str, Integer num, String str2) {
        C473260IaP c473260IaP = new C473260IaP("mp_mult_request_with_unsafe_param", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("request_url", str);
        c473260IaP.LIZ.kv("unsafe_type", num);
        c473260IaP.LIZ.kv("param_value", str2);
        c473260IaP.LIZ();
    }

    public static void LJJJJI(BdpAppContext bdpAppContext, String str, String str2, String str3) {
        C473260IaP c473260IaP = new C473260IaP("mp_feedplay_auth_click", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("start_type", str);
        c473260IaP.LIZ.kv("start_scene", str2);
        c473260IaP.LIZ.kv("click_type", str3);
        c473260IaP.LIZ();
    }

    public static void LJIJJ(BdpAppContext bdpAppContext, String str, String str2, String str3) {
        IAppInfo appInfo = bdpAppContext.getAppInfo();
        C473260IaP c473260IaP = new C473260IaP(str, bdpAppContext, null, null);
        c473260IaP.LIZ.kv(Constants.APP_ID, HostAppInfoUtil.getHostInfo().getAppId());
        c473260IaP.LIZ.kv("app_name", HostAppInfoUtil.getHostInfo().getAppName());
        c473260IaP.LIZ.kv("_params_for_special", "micro_game");
        c473260IaP.LIZ.kv("mp_id", appInfo.getAppId());
        c473260IaP.LIZ.kv("mp_name", appInfo.getAppName());
        c473260IaP.LIZ.kv(Scene.SCENE_SERVICE, appInfo.getScene());
        c473260IaP.LIZ.kv("launch_from", appInfo.getLaunchFrom());
        c473260IaP.LIZ.kv("location", appInfo.getLocation());
        c473260IaP.LIZ.kv("aweme_uid", str2);
        if (str3 != null) {
            c473260IaP.LIZIZ(str3, "btn_type");
        }
        c473260IaP.LIZ();
    }

    public static void LJJ(BdpAppContext bdpAppContext, long j, boolean z, long j2, long j3) {
        if (bdpAppContext.getAppInfo().isPlayableGame()) {
            return;
        }
        C0J9U.LJFF(new RunnableC482300Ioz(bdpAppContext, j, z, j2, j3), ThreadPools.defaults(), true);
    }

    public static void LJJJJL(BdpAppContext bdpAppContext, String str, String str2, String str3, String str4) {
        C473260IaP c473260IaP = new C473260IaP("mp_urcorner_show", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("mp_id", str);
        c473260IaP.LIZ.kv("mp_gid", str2);
        c473260IaP.LIZ.kv("mp_name", str3);
        c473260IaP.LIZ.kv("target_type", str4);
        c473260IaP.LIZ();
    }

    public static void LJJJJLL(BdpAppContext bdpAppContext, String str, String str2, String str3, String str4) {
        C473260IaP c473260IaP = new C473260IaP("mp_video_ad_no_request_popup_click", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("_param_for_special", "micro_game");
        c473260IaP.LIZ.kv("mp_id", str);
        c473260IaP.LIZ.kv("mp_name", str2);
        c473260IaP.LIZ.kv("ad_unit_id", str3);
        c473260IaP.LIZ.kv("click_result", str4);
        c473260IaP.LIZ();
    }

    public static void LJJJJZ(BdpAppContext bdpAppContext, String str, String str2, String str3, String str4) {
        C473260IaP c473260IaP = new C473260IaP("mp_video_ad_no_request_toast_show", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("_param_for_special", "micro_game");
        c473260IaP.LIZ.kv("mp_id", str);
        c473260IaP.LIZ.kv("mp_name", str2);
        c473260IaP.LIZ.kv("ad_unit_id", str3);
        c473260IaP.LIZ.kv("toast_type", str4);
        c473260IaP.LIZ();
    }

    public static void LJJJJJ(MiniAppFileDao miniAppFileDao, long j, int i, int i2, String str) {
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_unity_depends_load_duration", null, null, null);
        c473260IaPLIZ.LIZ.kv("duration", Long.valueOf(j));
        c473260IaPLIZ.LIZ.kv("type", Integer.valueOf(i2));
        c473260IaPLIZ.LIZ.kv("files", Integer.valueOf(i));
        c473260IaPLIZ.LIZ.kv("load_type", str);
        c473260IaPLIZ.LIZ.kv("mp_id", miniAppFileDao.metaInfo.appId);
        c473260IaPLIZ.LIZ.kv("mp_name", miniAppFileDao.metaInfo.appName);
        c473260IaPLIZ.LIZ.kv("_param_for_special", "micro_game");
        c473260IaPLIZ.LIZ();
    }

    public static void LJJJI(final BdpAppContext bdpAppContext, final String str, long j, final String str2, final String str3, final boolean z) {
        if (j == 0) {
            return;
        }
        final long jCurrentMillis = TimeMeter.currentMillis() - j;
        C0J9U.LJFF(new Runnable() { // from class: X.0Ip2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str4;
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_share_upload", bdpAppContext, null, null);
                c473260IaPLIZ.LIZ.kv("position", str);
                if (z) {
                    str4 = "token";
                } else {
                    str4 = "link";
                }
                c473260IaPLIZ.LIZ.kv("share_type", str4);
                c473260IaPLIZ.LIZ.kv("result_type", str2);
                c473260IaPLIZ.LIZ.kv("duration", Long.valueOf(jCurrentMillis));
                c473260IaPLIZ.LIZ.kv("error_msg", str3);
                c473260IaPLIZ.LIZ();
            }
        }, ThreadPools.backGround(), true);
    }

    public static void LJJJIL(final BdpAppContext bdpAppContext, final String str, final String str2, final String str3, final String str4, long j) {
        if (j == 0) {
            return;
        }
        final long jCurrentMillis = TimeMeter.currentMillis() - j;
        C0J9U.LJFF(new Runnable() { // from class: X.0Ip1
            public CallbackRunnable _d_p;
            public final /* synthetic */ String e = "cancel";
            public final /* synthetic */ String h = null;

            @Override // java.lang.Runnable
            public final void run() {
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_share_window", bdpAppContext, null, null);
                c473260IaPLIZ.LIZ.kv("platform", str4);
                c473260IaPLIZ.LIZ.kv("position", str2);
                c473260IaPLIZ.LIZ.kv("share_method", str);
                c473260IaPLIZ.LIZ.kv("result_type", this.e);
                c473260IaPLIZ.LIZ.kv("duration", Long.valueOf(jCurrentMillis));
                c473260IaPLIZ.LIZ.kv("content_type", str3);
                c473260IaPLIZ.LIZ.kv("error_msg", this.h);
                c473260IaPLIZ.LIZ();
            }
        }, ThreadPools.backGround(), true);
    }

    public static void LJIIZILJ(BdpAppContext bdpAppContext, String str, String str2, String str3, int i, String str4) {
        C473260IaP c473260IaP = new C473260IaP("mp_exit_popups_click", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("start_type", str);
        c473260IaP.LIZ.kv("click_type", str2);
        if ("microgame".equals(str2)) {
            c473260IaP.LIZ.kv("target_mp_id", str3);
            c473260IaP.LIZ.kv("target_mp_name", str4);
            c473260IaP.LIZIZ(Integer.valueOf(i), "order");
        }
        if (!"download".equals(str)) {
            c473260IaP.LIZ.kv(Scene.SCENE_SERVICE, ((BdpMiniGameSceneService) BdpManager.getInst().getService(BdpMiniGameSceneService.class)).getScene("in_mp".toUpperCase()));
            c473260IaP.LIZ.kv("launch_from", "in_mp");
            c473260IaP.LIZ.kv("entrance_form", "in_mp");
            c473260IaP.LIZIZ("exit_popups", "location");
        }
        c473260IaP.LIZ();
    }

    public static void LJJIFFI(final BdpAppContext bdpAppContext, final SchemaInfo schemaInfo, final long j, final long j2, final long j3, final boolean z, final boolean z2) {
        C0J9U.LJFF(new Runnable() { // from class: X.0Ior
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:23:0x00f6  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x0163  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 396
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC482220Ior.run():void");
            }
        }, ThreadPools.defaults(), true);
    }

    public static void LJJI(BdpAppContext bdpAppContext, Integer num, Integer num2, Integer num3, Integer num4, String str, boolean z) {
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_launch_result", bdpAppContext, null, null);
        c473260IaPLIZ.LIZ.kv("block_gid", ((DiversionTool) bdpAppContext.getService(DiversionTool.class)).getBlockGid());
        c473260IaPLIZ.LIZ.kv("is_real_launch", num);
        c473260IaPLIZ.LIZ.kv("is_req_failed", num2);
        c473260IaPLIZ.LIZ.kv("login_type", num3);
        c473260IaPLIZ.LIZ.kv("is_after_auth", num4);
        c473260IaPLIZ.LIZ.kv("intercept_type", str);
        c473260IaPLIZ.LIZ.kv("lang", LocaleManager.getInst().getCurrentLang(BdpBaseApp.getApplication()));
        c473260IaPLIZ.LIZ.kv("__inner_handled", Boolean.valueOf(z));
        c473260IaPLIZ.LIZ.addKVJsonObject(((OriginHelper) bdpAppContext.getService(OriginHelper.class)).getOriginJson());
        JSONArray jSONArrayLJII = LJII(bdpAppContext);
        if (jSONArrayLJII != null) {
            c473260IaPLIZ.LIZ.kv("plugins", jSONArrayLJII);
        }
        c473260IaPLIZ.LIZ();
    }

    public static void LJJJJ(BdpAppContext bdpAppContext, int i, int i2, int i3, int i4, long j, int i5) {
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_sidebar_deformation_component_trigger_result", bdpAppContext, null, null);
        c473260IaPLIZ.LIZ.kv("is_qualified", Integer.valueOf(i));
        c473260IaPLIZ.LIZ.kv("is_2ad", Integer.valueOf(i2));
        c473260IaPLIZ.LIZ.kv("is_20s", Integer.valueOf(i3));
        c473260IaPLIZ.LIZ.kv("ad_count", Integer.valueOf(i4));
        c473260IaPLIZ.LIZ.kv("duration", Long.valueOf(j));
        c473260IaPLIZ.LIZ.kv("trigger_result", Integer.valueOf(i5));
        c473260IaPLIZ.LIZ();
    }

    public static void LJJII(final BdpAppContext bdpAppContext, final long j, final String str, final String str2, final long j2, final long j3, final boolean z, final boolean z2) {
        C0J9U.LJFF(new Runnable() { // from class: X.0IbM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C482310Ip0.LJFF(bdpAppContext, j, str, str2, j2, j3, z, z2).LIZ();
            }
        }, ThreadPools.defaults(), true);
    }

    public static void LJJIIJZLJL(BdpAppContext bdpAppContext, String str, long j, long j2, String str2, boolean z, long j3, long j4) {
        IAppInfo appInfo = bdpAppContext.getAppInfo();
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ(str, bdpAppContext, null, null);
        c473260IaPLIZ.LIZ.kv("_param_for_special", "micro_game");
        c473260IaPLIZ.LIZ.kv("mp_id", appInfo.getAppId());
        c473260IaPLIZ.LIZ.kv("mp_gid", appInfo.getTtId());
        c473260IaPLIZ.LIZ.kv("mp_name", appInfo.getAppName());
        c473260IaPLIZ.LIZ.kv(Scene.SCENE_SERVICE, appInfo.getScene());
        c473260IaPLIZ.LIZ.kv("launch_from", appInfo.getLaunchFrom());
        c473260IaPLIZ.LIZ.kv("location", appInfo.getLocation());
        c473260IaPLIZ.LIZ.kv("duration", Long.valueOf(j));
        c473260IaPLIZ.LIZ.kv("client_time", Long.valueOf(j2));
        c473260IaPLIZ.LIZ.kv("result_type", str2);
        c473260IaPLIZ.LIZ.kv("plugin_ready_before_prepare", Boolean.valueOf(z));
        c473260IaPLIZ.LIZ.kv("prepare_plugin_cost", Long.valueOf(j3));
        c473260IaPLIZ.LIZ.kv("launch_cost", Long.valueOf(j4));
        c473260IaPLIZ.LIZ.kv("miniapk_runtime_process", Integer.valueOf(ProcessUtils.isMainProcess(bdpAppContext.getApplicationContext()) ? 1 : 0));
        c473260IaPLIZ.LIZ();
    }

    public static C473260IaP LJFF(BdpAppContext bdpAppContext, long j, String str, String str2, long j2, long j3, boolean z, boolean z2) {
        String strRelease;
        String strRelease2;
        int i;
        int i2;
        Boolean orNull;
        int i3;
        int i4;
        C473260IaP c473260IaP = new C473260IaP("mp_load_result", bdpAppContext, null, null);
        LoadStateManager loadStateManager = (LoadStateManager) bdpAppContext.getService(LoadStateManager.class);
        ArrayMap<String, Long> durationForOpen = ((LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)).getDurationForOpen();
        for (Map.Entry<String, Long> entry : durationForOpen.entrySet()) {
            c473260IaP.LIZIZ(entry.getValue(), entry.getKey());
        }
        IAppInfo appInfo = bdpAppContext.getAppInfo();
        int i5 = 0;
        if (appInfo != null && appInfo.getSchemeInfo() != null) {
            if (appInfo.getSchemeInfo().getHost() == SchemaInfo.Host.MICROGAME) {
                if (durationForOpen.containsKey("st_load_tmg_core") && durationForOpen.get("st_load_tmg_core").longValue() < -1) {
                    i4 = 1;
                } else {
                    i4 = 0;
                }
                c473260IaP.LIZIZ(Integer.valueOf(i4), "use_preload_jsc");
            } else {
                if (durationForOpen.containsKey("st_load_tma_core") && durationForOpen.get("st_load_tma_core").longValue() < -1) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                c473260IaP.LIZIZ(Integer.valueOf(i3), "use_preload_jsc");
            }
        }
        JSONArray jSONArrayLJII = LJII(bdpAppContext);
        if (jSONArrayLJII != null) {
            c473260IaP.LIZ.kv("plugins", jSONArrayLJII);
        }
        if (appInfo.getAppId() != null) {
            c473260IaP.LIZIZ(Long.valueOf(IOUtils.getFileSize(MiniAppFileManager.getAppDir(bdpAppContext.getApplicationContext(), appInfo.getAppId()))), "app_cache_size");
        }
        c473260IaP.LIZ.kv("duration", Long.valueOf(j));
        c473260IaP.LIZ.kv("launch_type", appInfo.getLaunchType());
        c473260IaP.LIZ.kv("result_type", str);
        c473260IaP.LIZ.kv("ever_stopped", Boolean.valueOf(z));
        c473260IaP.LIZ.kv("activity_recreate", Boolean.valueOf(z2));
        c473260IaP.LIZ.kv("load_type", LJI(bdpAppContext));
        c473260IaP.LIZ.kv("error_msg", str2);
        c473260IaP.LIZ.kv("total_duration", Long.valueOf(j3));
        c473260IaP.LIZ.kv("open_duration", Long.valueOf(j2));
        c473260IaP.LIZ.kv("load_state", loadStateManager.getLoadState());
        LoadStateManager loadStateManager2 = (LoadStateManager) bdpAppContext.getService(LoadStateManager.class);
        int i6 = loadStateManager2.startUpSubPkgCount;
        int iValueOf = -1;
        if (i6 == 1) {
            RequestType requestType = loadStateManager2.basePkgSource;
            if (requestType != null) {
                iValueOf = Integer.valueOf(requestType.getIntType());
            }
        } else if (i6 == 2) {
            RequestType requestType2 = loadStateManager2.basePkgSource;
            RequestType requestType3 = loadStateManager2.subPkgSource;
            if (requestType2 != null && requestType3 != null) {
                iValueOf = Integer.valueOf(Math.max(requestType2.getIntType(), requestType3.getIntType()));
            }
        }
        c473260IaP.LIZ.kv("load_pkg_source", iValueOf);
        if (InteractionSdkKt.openGameUseInteractionSdk(bdpAppContext.getAppInfo().getSchemeInfo())) {
            strRelease = "interaction_sdk";
        } else {
            LoadStateManager loadStateManager3 = (LoadStateManager) bdpAppContext.getService(LoadStateManager.class);
            int i7 = loadStateManager3.startUpSubPkgCount;
            strRelease = "unknown";
            if (i7 == 1) {
                RequestType requestType4 = loadStateManager3.basePkgSource;
                if (requestType4 != null) {
                    strRelease = requestType4.name();
                }
            } else if (i7 == 2) {
                RequestType requestType5 = loadStateManager3.basePkgSource;
                RequestType requestType6 = loadStateManager3.subPkgSource;
                if (requestType5 == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("");
                    sb.append("unknown_");
                    strRelease2 = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("");
                    sb2.append(requestType5.name());
                    sb2.append("_");
                    strRelease2 = StringBuilderCache.release(sb2);
                }
                if (requestType6 == null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease2);
                    sb3.append("unknown");
                    strRelease = StringBuilderCache.release(sb3);
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease2);
                    sb4.append(requestType6.name());
                    strRelease = StringBuilderCache.release(sb4);
                }
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("WTF: pkgCount = ");
                sb5.append(i7);
                strRelease = StringBuilderCache.release(sb5);
            }
        }
        c473260IaP.LIZ.kv("load_subpkg_source", strRelease);
        c473260IaP.LIZ.kv("render_type", loadStateManager.getRenderType());
        c473260IaP.LIZ.kv("load_image", loadStateManager.getLoadingBgState());
        c473260IaP.LIZ.kv("subpackage", loadStateManager.getStartUpSubPkgType());
        c473260IaP.LIZ.kv("plugin_ready_before_prepare", Boolean.valueOf(loadStateManager.isMglPluginReadyBeforeOpen()));
        MiniAppFileDao orNull2 = ((PkgSources) bdpAppContext.getService(PkgSources.class)).loadMiniGameFileDao().getOrNull();
        if (orNull2 != null && (orNull = orNull2.isFirstLaunch().getOrNull()) != null && !orNull.booleanValue()) {
            i = 0;
        } else {
            i = 1;
        }
        c473260IaP.LIZ.kv("load_first_launch", Integer.valueOf(i));
        c473260IaP.LIZ.kv("init_from", MiniAppIniter.INSTANCE.getInitFrom());
        if (durationForOpen.containsKey("st_load_template_html") && durationForOpen.get("st_load_template_html").longValue() < -1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        c473260IaP.LIZ.kv("use_preload_webview", Integer.valueOf(i2));
        if (durationForOpen.containsKey("st_init") && durationForOpen.get("st_init").longValue() < -1) {
            i5 = 1;
        }
        c473260IaP.LIZ.kv("use_preload_process", Integer.valueOf(i5));
        return c473260IaP;
    }

    public static void LJJIII(final C484670Iso c484670Iso, final long j, final long j2, final long j3, final boolean z, final boolean z2, final boolean z3, final long j4, final long j5) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0IbL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C473260IaP c473260IaPLJFF = C482310Ip0.LJFF(c484670Iso, j, "success", "", j2, j3, z, z2);
                c473260IaPLJFF.LIZ.kv("plugin_ready_before_prepare", Boolean.valueOf(z3));
                c473260IaPLJFF.LIZ.kv("prepare_plugin_cost", Long.valueOf(j4));
                c473260IaPLJFF.LIZ.kv("launch_cost", Long.valueOf(j5));
                c473260IaPLJFF.LIZ.kv("user_feel_cost", Long.valueOf(j + j5 + j4));
                if (c484670Iso.getAppInfo().isSCGame()) {
                    c473260IaPLJFF.LIZ.addKVJsonObject(((LoadStateManager) c484670Iso.getService(LoadStateManager.class)).getUnityLoadResultParams());
                }
                c473260IaPLJFF.LIZ();
            }
        });
    }

    public static void LJJIZ(BdpAppContext bdpAppContext, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i) {
        LJJJ(bdpAppContext, str, str2, str3, str4, str5, null, str6, str7, i, null);
    }

    public static void LJJJJJL(BdpAppContext bdpAppContext, Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        C473260IaP c473260IaP = new C473260IaP("mp_urcorner_click", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("mp_id", str);
        c473260IaP.LIZ.kv("mp_gid", str2);
        c473260IaP.LIZ.kv("mp_name", str3);
        c473260IaP.LIZ.kv("target_type", str4);
        c473260IaP.LIZ.kv("target_mp_id", str5);
        c473260IaP.LIZ.kv("target_mp_gid", str6);
        c473260IaP.LIZ.kv("target_mp_name", str7);
        c473260IaP.LIZ.kv("isReady", Integer.valueOf(bool.booleanValue() ? 1 : 0));
        c473260IaP.LIZ();
    }

    public static void LJJJ(final BdpAppContext bdpAppContext, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final int i, final String str9) {
        C0J9U.LJFF(new Runnable() { // from class: X.0Ip5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_share_result", bdpAppContext, null, null);
                c473260IaPLIZ.LIZ.kv("platform", str4);
                c473260IaPLIZ.LIZ.kv("position", str2);
                c473260IaPLIZ.LIZ.kv("share_method", str);
                c473260IaPLIZ.LIZ.kv("result_type", str5);
                c473260IaPLIZ.LIZ.kv("content_type", str3);
                c473260IaPLIZ.LIZ.kv("error_msg", str6);
                c473260IaPLIZ.LIZ.kv("share_type", str7);
                c473260IaPLIZ.LIZ.kv("to_user_id", str8);
                c473260IaPLIZ.LIZ.kv("share_num", Integer.valueOf(i));
                c473260IaPLIZ.LIZ.kv("share_id", str9);
                c473260IaPLIZ.LIZ();
            }
        }, ThreadPools.backGround(), true);
    }

    public static void LJJIJIIJIL(final int i, final BdpAppContext bdpAppContext, final Integer num, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final boolean z, final boolean z2) {
        C0J9U.LJFF(new Runnable() { // from class: X.0IpR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str11;
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_publish_done", bdpAppContext, null, null);
                c473260IaPLIZ.LIZ.kv("position", str);
                c473260IaPLIZ.LIZ.kv("content_type", str2);
                c473260IaPLIZ.LIZ.kv("alias_id", str3);
                c473260IaPLIZ.LIZ.kv("filter_id", str4);
                c473260IaPLIZ.LIZ.kv("result_type", str5);
                c473260IaPLIZ.LIZ.kv("is_silent", num);
                c473260IaPLIZ.LIZ.kv("filter_result", str6);
                c473260IaPLIZ.LIZ.kv("auto_music", Integer.valueOf(i));
                c473260IaPLIZ.LIZ.kv("music_id", str7);
                c473260IaPLIZ.LIZ.kv("publish_method", str10);
                c473260IaPLIZ.LIZ.kv("mark_config", str8);
                c473260IaPLIZ.LIZ.kv("group_id", str9);
                c473260IaPLIZ.LIZ.kv("is_private", Boolean.valueOf(z));
                if (z2) {
                    str11 = ProfileManager.VERSION;
                } else {
                    str11 = "0";
                }
                c473260IaPLIZ.LIZ.kv("is_fast_shoot", str11);
                C482310Ip0.LJ(bdpAppContext, c473260IaPLIZ);
                c473260IaPLIZ.LIZ();
            }
        }, ThreadPools.backGround(), true);
    }
}
