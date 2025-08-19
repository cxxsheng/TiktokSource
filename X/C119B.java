package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.119B, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C119B {
    public static InterfaceC1680140tiL LIZ = null;
    public static C119M LIZIZ = null;
    public static C119N LIZJ = null;
    public static String LIZLLL = null;
    public static C119O LJ = null;
    public static Context LJFF = null;
    public static int LJI = 0;
    public static String LJII = "";
    public static String LJIIIIZZ = "";
    public static C1GV9 LJIIIZ;

    public static JSONObject LIZ(HashMap<String, String> map) throws JSONException {
        if (map != null && map.size() != 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry != null && !TextUtils.isEmpty(entry.getKey())) {
                        jSONObject.putOpt(entry.getKey(), entry.getValue());
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.sma15.SmartPhoneGlobalInfo", "getAdExtraJson", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return jSONObject;
        }
        return null;
    }

    public static void onEvent(String str, String str2, String str3, String str4, HashMap<String, String> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("refer", "smartphone");
            jSONObject.put("is_ad_event", ProfileManager.VERSION);
            jSONObject.put("category", "umeng");
            JSONObject jSONObjectLIZ = LIZ(map);
            if (jSONObjectLIZ != null) {
                jSONObject.putOpt("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ));
            }
            LIZ.onEvent(str, str2, str3, str4, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.sma15.SmartPhoneGlobalInfo", "oe", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
