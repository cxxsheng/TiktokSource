package X;

import com.bytedance.android.live.core.monitor.BaseMonitor;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451130nky {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static String LJ;

    public static void LIZJ(boolean z) {
        if (!LIZLLL && z) {
            LIZLLL = z;
            LIZ("ttlive_anchor_screenshot_float_window_drag_all", z);
        } else {
            LIZLLL = z;
        }
    }

    public static void LIZ(String str, boolean z) {
        JSONObject jSONObject = new JSONObject();
        String str2 = LJ;
        if (str2 != null) {
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", str2);
        }
        C936910aNa.LJIIIIZZ(str, !z ? 1 : 0, jSONObject);
    }

    public static void LIZIZ(int i, int i2) throws JSONException {
        String str;
        String str2 = LJ;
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
                default:
                    str = "examine";
                    break;
            }
            BaseMonitor.LJIILJJIL(jSONObject, "msg_type", str);
            C936910aNa.LJIIIIZZ("ttlive_anchor_screenshot_float_msg_click_all", i2, jSONObject);
        }
    }
}
