package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0J5F, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J5F {
    @JvmStatic
    public static Map LIZJ() {
        JSONObject jSONObjectOptJSONObject;
        int iOptInt;
        int iOptInt2;
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.MGL_CUSTOM_GAME_CONFIG.toString());
        if (jSONObjectLIZLLL != null) {
            jSONObjectOptJSONObject = jSONObjectLIZLLL.optJSONObject("tiger_firecracker");
        } else {
            jSONObjectOptJSONObject = null;
        }
        HashMap map = new HashMap();
        if (jSONObjectOptJSONObject != null) {
            try {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "tigerFireCrackerSettings.keys()");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                    C0J5G c0j5g = new C0J5G();
                    int iOptInt3 = 0;
                    if (jSONObjectOptJSONObject2 == null) {
                        iOptInt = 0;
                    } else {
                        iOptInt = jSONObjectOptJSONObject2.optInt(GameSettings.CustomGameConfig.BAN_GESTURE.toString());
                    }
                    c0j5g.LIZ = iOptInt;
                    if (jSONObjectOptJSONObject2 == null) {
                        iOptInt2 = 0;
                    } else {
                        iOptInt2 = jSONObjectOptJSONObject2.optInt(GameSettings.CustomGameConfig.SCROLL_UP.toString());
                    }
                    c0j5g.LIZIZ = iOptInt2;
                    if (jSONObjectOptJSONObject2 != null) {
                        iOptInt3 = jSONObjectOptJSONObject2.optInt(GameSettings.CustomGameConfig.DISMISS_LIVE_WINDOW.toString());
                    }
                    c0j5g.LIZJ = iOptInt3;
                    map.put(next, c0j5g);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.uti.cus42", "gtigfir2cra3conma", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return map;
    }

    public static boolean LIZ(String str) {
        C0J5G c0j5g;
        if (str != null && str.length() != 0 && ((HashMap) LIZJ()).containsKey(str) && (c0j5g = (C0J5G) ((HashMap) LIZJ()).get(str)) != null && c0j5g.LIZ > 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(String str) {
        C0J5G c0j5g;
        if (str != null && str.length() != 0 && ((HashMap) LIZJ()).containsKey(str) && (c0j5g = (C0J5G) ((HashMap) LIZJ()).get(str)) != null && c0j5g.LIZJ > 0) {
            return true;
        }
        return false;
    }
}
