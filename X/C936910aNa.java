package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.monitor.LiveEventMonitorUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aNa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936910aNa {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC936960aNf LIZLLL() {
        return (InterfaceC936960aNf) C937400aON.LIZ(InterfaceC936960aNf.class);
    }

    public static JSONObject LIZ(long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("duration", j);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.liv119", "duj", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public static JSONObject LIZIZ(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("tag", "ttlive_sdk");
            jSONObject2.put("ttlive_sdk_version", String.valueOf(C468020IGv.LIZ));
            if (jSONObject != null) {
                jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject);
                return jSONObject2;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.liv119", "gefin3ex", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject2;
    }

    public static JSONObject LIZJ(Map<String, ?> map) throws JSONException {
        if (map == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            try {
                jSONObject.put(entry.getKey(), entry.getValue());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.liv119", "matj", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONObject;
    }

    public static void LJFF(long j, String str, JSONObject jSONObject) throws JSONException {
        if (LiveEventMonitorUtils.LIZ(str)) {
            return;
        }
        JSONObject jSONObjectLIZ = LIZ(j);
        JSONObject jSONObjectLIZIZ = LIZIZ(jSONObject);
        InterfaceC936960aNf interfaceC936960aNfLIZLLL = LIZLLL();
        if (interfaceC936960aNfLIZLLL != null) {
            interfaceC936960aNfLIZLLL.monitorDuration(str, jSONObjectLIZ, jSONObjectLIZIZ);
        }
    }

    public static void LJII(String str, int i, Map<String, ?> map) {
        if (LIZLLL() == null || LiveEventMonitorUtils.LIZ(str)) {
            return;
        }
        LJIIIIZZ(str, i, LIZJ(map));
    }

    public static void LJIIIIZZ(String str, int i, JSONObject jSONObject) throws JSONException {
        if (LIZLLL() == null || LiveEventMonitorUtils.LIZ(str)) {
            return;
        }
        JSONObject jSONObjectLIZIZ = LIZIZ(jSONObject);
        InterfaceC936920aNb interfaceC936920aNbLJIIIZ = C936980aNh.LJIIIZ();
        if (interfaceC936920aNbLJIIIZ != null) {
            interfaceC936920aNbLJIIIZ.monitorStatusRate(str, i, jSONObjectLIZIZ);
        }
    }

    public static void LJIIL(String str, int i, JSONObject jSONObject) {
        InterfaceC936920aNb interfaceC936920aNbLJIIIZ;
        if (LIZLLL() != null && !LiveEventMonitorUtils.LIZ(str) && (interfaceC936920aNbLJIIIZ = C936980aNh.LJIIIZ()) != null) {
            interfaceC936920aNbLJIIIZ.monitorStatusRate(str, i, jSONObject);
        }
    }

    public static void LJ(String str, String str2, JSONObject jSONObject) throws JSONException {
        if (LIZLLL() == null || LiveEventMonitorUtils.LIZ(str2)) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("service", str2);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.liv119", "mocoml", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        InterfaceC936920aNb interfaceC936920aNbLJIIIZ = C936980aNh.LJIIIZ();
        if (interfaceC936920aNbLJIIIZ != null) {
            interfaceC936920aNbLJIIIZ.monitorCommonLog(str, jSONObject);
        }
    }

    public static void LJIIJ(String str, int i, long j, JSONObject jSONObject) throws JSONException {
        if (LiveEventMonitorUtils.LIZ(str)) {
            return;
        }
        LJIIJJI(str, i, LIZ(j), jSONObject);
    }

    public static void LJI(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        InterfaceC936920aNb interfaceC936920aNbLJIIIZ;
        if (!LiveEventMonitorUtils.LIZ(str) && (interfaceC936920aNbLJIIIZ = C936980aNh.LJIIIZ()) != null) {
            interfaceC936920aNbLJIIIZ.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        }
    }

    public static void LJIIIZ(int i, String str, long j, Map map) throws JSONException {
        if (LiveEventMonitorUtils.LIZ(str)) {
            return;
        }
        LJIIJJI(str, i, LIZ(j), LIZJ(map));
    }

    public static void LJIIJJI(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (LIZLLL() == null || LiveEventMonitorUtils.LIZ(str)) {
            return;
        }
        JSONObject jSONObjectLIZIZ = LIZIZ(jSONObject2);
        InterfaceC936920aNb interfaceC936920aNbLJIIIZ = C936980aNh.LJIIIZ();
        if (interfaceC936920aNbLJIIIZ != null) {
            interfaceC936920aNbLJIIIZ.monitorStatusAndDuration(str, i, jSONObject, jSONObjectLIZIZ);
        }
    }
}
