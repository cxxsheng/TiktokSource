package X;

import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nkx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451120nkx {
    public static final LiveTracingMonitor.EventModule LIZ = LiveTracingMonitor.EventModule.GAME_LIVE;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static String LJFF;

    public static void LIZJ(boolean z) {
        if (!LJ && z) {
            LJ = z;
            LIZ("ttlive_anchor_gamelive_float_window_drag_all", z);
        } else {
            LJ = z;
        }
    }

    public static void LIZ(String str, boolean z) {
        JSONObject jSONObject = new JSONObject();
        String str2 = LJFF;
        if (str2 != null) {
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", str2);
        }
        LiveTracingMonitor.LJIIIIZZ(str, LIZ, !z ? 1 : 0, 0L, jSONObject);
    }

    public static void LIZIZ(int i, int i2) throws JSONException {
        String str;
        String str2 = LJFF;
        if (str2 != null) {
            JSONObject jSONObject = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", str2);
            switch (i) {
                case 1000:
                    str = "accessibility";
                    break;
                case 1001:
                    str = "headset";
                    break;
                case 1002:
                    str = "low_volume";
                    break;
                case 1003:
                    str = "verify_code";
                    break;
                case 1004:
                    str = "install_tips";
                    break;
                default:
                    str = "examine";
                    break;
            }
            BaseMonitor.LJIILJJIL(jSONObject, "msg_type", str);
            LiveTracingMonitor.LJIIIIZZ("ttlive_anchor_gamelive_float_msg_click_all", LIZ, i2, 0L, jSONObject);
        }
    }
}
