package X;

import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.11Nt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19533811Nt {
    public static boolean LJI() {
        if (LIZ() == 2) {
            return true;
        }
        return false;
    }

    public static Map<String, Object> LIZIZ() {
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null) {
            return iGameCPService.getLiveSettings();
        }
        return null;
    }

    public static JSONObject LIZJ() {
        Map<String, Object> mapLIZIZ = LIZIZ();
        if (mapLIZIZ != null) {
            try {
                Object obj = mapLIZIZ.get("live_gamecp_download_sup_multi_cdn_abtest");
                if (obj == null) {
                    return null;
                }
                return (JSONObject) obj;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ut.GameOrderDownloadSettingUtils", "gmulcdcon", "java/lang/Exception", ProfileManager.VERSION);
                C11LO.LIZ("MultiCdn", "cdnConfig  e = " + e);
            }
        }
        C11LO.LIZ("MultiCdn", "cdnConfig is null ");
        return null;
    }

    public static int LIZLLL() {
        JSONObject jSONObjectLIZJ = LIZJ();
        if (jSONObjectLIZJ == null) {
            return 0;
        }
        int iOptInt = jSONObjectLIZJ.optInt("strategy", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("strategy = ");
        sb.append(iOptInt);
        C11LO.LIZ("MultiCdn", StringBuilderCache.release(sb));
        return iOptInt;
    }

    public static JSONObject LJFF() {
        try {
            Map<String, Object> mapLIZIZ = LIZIZ();
            if (mapLIZIZ != null) {
                return (JSONObject) mapLIZIZ.get("live_gamecp_ws_message_intercept_config");
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ut.GameOrderDownloadSettingUtils", "getWsMessageInterceptConfig", "java/lang/Exception", ProfileManager.VERSION);
            C11LO.LIZ("GPreDownloadRes", "opt  e = " + e);
            return null;
        }
    }

    public static boolean LJII() {
        JSONObject jSONObjectLIZ = C11LQ.LIZ();
        boolean z = true;
        if (jSONObjectLIZ != null && jSONObjectLIZ.optInt("game_order_download_context_opt", 1) != 1) {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前是否开启context优化openContextOpt = ");
        sb.append(z);
        C11LO.LIZ("GameCP_ContextOpt", StringBuilderCache.release(sb));
        return z;
    }

    public static boolean LJIIIIZZ() {
        JSONObject jSONObjectLIZ = C11LQ.LIZ();
        boolean z = true;
        if (jSONObjectLIZ != null && jSONObjectLIZ.optInt("game_order_download_event_opt_switch", 1) != 1) {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Settings 上报联运预约链路埋点开关 : ");
        sb.append(z);
        C11LO.LIZ("OrderTrigger", StringBuilderCache.release(sb));
        return z;
    }

    public static int LIZ() {
        Map<String, Object> mapLIZIZ = LIZIZ();
        JSONObject jSONObject = null;
        if (mapLIZIZ != null) {
            try {
                Object obj = mapLIZIZ.get("live_gamecp_order_download_im_or_timer_abtest");
                if (obj != null) {
                    jSONObject = (JSONObject) obj;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ut.GameOrderDownloadSettingUtils", "gimandtim4optcon", "java/lang/Exception", ProfileManager.VERSION);
                C11LO.LIZ("GameCP_WebSocket", "orderImAndTimerConfig  e = " + e);
            }
        } else {
            C11LO.LIZ("GameCP_WebSocket", "orderImAndTimerConfig is null ");
        }
        if (jSONObject != null) {
            try {
                int iOptInt = jSONObject.optInt("download_trigger_type", 2);
                C11LO.LIZ("GameCP_WebSocket", "imAndTimerOpt = " + iOptInt);
                return iOptInt;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.orderdownload.ut.GameOrderDownloadSettingUtils", "gimandtim4opt", "java/lang/Exception", ProfileManager.VERSION);
                C11LO.LIZ("GameCP_WebSocket", "imAndTimerOpt  e = " + e2);
            }
        }
        C11LO.LIZ("GameCP_WebSocket", "imAndTimerOpt is default v0");
        return 2;
    }

    public static int LJ() {
        Map<String, Object> mapLIZIZ = LIZIZ();
        int iIntValue = 0;
        if (mapLIZIZ != null) {
            try {
                Object obj = mapLIZIZ.get("live_gamecp_multi_cdn_download_sup_all_game_abtest");
                C11LO.LIZ("MultiCdn", "live_gamecp_multi_cdn_download_sup_all_game_abtest:" + obj);
                if (obj == null) {
                    return 0;
                }
                iIntValue = ((Integer) obj).intValue();
                return iIntValue;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ut.GameOrderDownloadSettingUtils", "gmulcdsup5gamopt", "java/lang/Exception", ProfileManager.VERSION);
                C11LO.LIZ("MultiCdn", "opt  e = " + e);
            }
        }
        C11LO.LIZ("MultiCdn", "opt is null");
        return iIntValue;
    }

    public static boolean LJIIIZ() {
        Map<String, Object> mapLIZIZ = LIZIZ();
        if (mapLIZIZ != null) {
            try {
                Object obj = mapLIZIZ.get("live_gamecp_res_pre_download_abtest");
                C11LO.LIZ("GPreDownloadRes", "live_gamecp_res_pre_download_abtest:" + obj);
                if (obj != null) {
                    if (((Integer) obj).intValue() == 1) {
                        return true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ut.GameOrderDownloadSettingUtils", "gres4pre1dowopt", "java/lang/Exception", ProfileManager.VERSION);
                C11LO.LIZ("GPreDownloadRes", "opt  e = " + e);
            }
        } else {
            C11LO.LIZ("GPreDownloadRes", "opt is null");
        }
        return false;
    }
}
