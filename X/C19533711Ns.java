package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Ns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19533711Ns {
    public static boolean LJFF() {
        if (LIZ() == 2) {
            return true;
        }
        return false;
    }

    public static int LIZJ() {
        JSONObject jSONObjectLIZIZ = LIZIZ();
        if (jSONObjectLIZIZ == null) {
            return 0;
        }
        int iOptInt = jSONObjectLIZIZ.optInt("strategy", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("strategy = ");
        sb.append(iOptInt);
        StringBuilderCache.release(sb);
        return iOptInt;
    }

    public static int LIZ() {
        Map<String, Object> map = GameCenterBase.LJIIIIZZ().LJFF;
        JSONObject jSONObject = null;
        if (map != null) {
            try {
                Object obj = map.get("live_gamecp_order_download_im_or_timer_abtest");
                if (obj != null) {
                    jSONObject = (JSONObject) obj;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gam1.ba.set9", "gimandtim4optcon", "java/lang/Exception", ProfileManager.VERSION);
                e.toString();
            }
        }
        if (jSONObject != null) {
            try {
                return jSONObject.optInt("download_trigger_type", 2);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.gam1.ba.set9", "gimandtim4opt", "java/lang/Exception", ProfileManager.VERSION);
                e2.toString();
            }
        }
        return 2;
    }

    public static JSONObject LIZIZ() {
        Map<String, Object> map = GameCenterBase.LJIIIIZZ().LJFF;
        if (map != null) {
            try {
                Object obj = map.get("live_gamecp_download_sup_multi_cdn_abtest");
                if (obj == null) {
                    return null;
                }
                return (JSONObject) obj;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gam1.ba.set9", "gmulcdcon", "java/lang/Exception", ProfileManager.VERSION);
                e.toString();
            }
        }
        return null;
    }

    public static int LIZLLL() {
        Map<String, Object> map = GameCenterBase.LJIIIIZZ().LJFF;
        int iIntValue = 0;
        if (map != null) {
            try {
                Object obj = map.get("live_gamecp_multi_cdn_download_sup_all_game_abtest");
                Objects.toString(obj);
                if (obj == null) {
                    return 0;
                }
                iIntValue = ((Integer) obj).intValue();
                return iIntValue;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gam1.ba.set9", "gmulcdsup5gamopt", "java/lang/Exception", ProfileManager.VERSION);
                e.toString();
            }
        }
        return iIntValue;
    }

    public static JSONObject LJ() {
        try {
            Map<String, Object> map = GameCenterBase.LJIIIIZZ().LJFF;
            if (map != null) {
                return (JSONObject) map.get("live_gamecp_ws_message_intercept_config");
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gam1.ba.set9", "getWsMessageInterceptConfig", "java/lang/Exception", ProfileManager.VERSION);
            e.toString();
            return null;
        }
    }

    public static boolean LJI() {
        JSONObject jSONObjectLJFF = GameCenterBase.LJIIIIZZ().LJFF();
        boolean z = true;
        if (jSONObjectLJFF != null && jSONObjectLJFF.optInt("game_order_download_context_opt", 1) != 1) {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前是否开启context优化openContextOpt = ");
        sb.append(z);
        StringBuilderCache.release(sb);
        return z;
    }

    public static boolean LJII() {
        JSONObject jSONObjectLJFF = GameCenterBase.LJIIIIZZ().LJFF();
        boolean z = true;
        if (jSONObjectLJFF != null && jSONObjectLJFF.optInt("game_order_download_event_opt_switch", 1) != 1) {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Settings 上报联运预约链路埋点开关 : ");
        sb.append(z);
        StringBuilderCache.release(sb);
        return z;
    }

    public static boolean LJIIIIZZ() {
        JSONObject jSONObjectLJFF = GameCenterBase.LJIIIIZZ().LJFF();
        boolean z = true;
        if (jSONObjectLJFF != null && jSONObjectLJFF.optInt("game_order_download_opt_switch", 1) != 1) {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Settings 开关 : ");
        sb.append(z);
        StringBuilderCache.release(sb);
        return z;
    }

    public static boolean LJIIIZ() {
        Map<String, Object> map = GameCenterBase.LJIIIIZZ().LJFF;
        if (map != null) {
            try {
                Object obj = map.get("live_gamecp_res_pre_download_abtest");
                Objects.toString(obj);
                if (obj != null) {
                    if (((Integer) obj).intValue() == 1) {
                        return true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gam1.ba.set9", "gres4pre1dowopt", "java/lang/Exception", ProfileManager.VERSION);
                e.toString();
            }
        }
        return false;
    }

    public static boolean LJIIJ() {
        Map<String, Object> map = GameCenterBase.LJIIIIZZ().LJFF;
        if (map != null) {
            try {
                Object obj = map.get("live_gamecp_order_download_check_log_service_opt");
                if (obj == null) {
                    return true;
                }
                if (((Integer) obj).intValue() == 1) {
                    return true;
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gam1.ba.set9", "isWaitDownloadSdkInitOpt", "java/lang/Exception", ProfileManager.VERSION);
                e.toString();
            }
        }
        return true;
    }

    public static JSONObject LJIIJJI(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObject.opt(next));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.gam1.ba.set9", "merjsonob", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return jSONObject2;
    }
}
