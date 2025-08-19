package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01ZZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01ZZ {
    public static Map<String, String> LIZ(JSONObject jSONObject) {
        String string;
        HashMap map = new HashMap();
        if (jSONObject == null) {
            return map;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt != null) {
                string = objOpt.toString();
            } else {
                string = "";
            }
            if (!TextUtils.isEmpty(string)) {
                map.put(next, string);
            }
        }
        return map;
    }

    public static void LIZIZ(String str, Object obj, JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                jSONObject.put(str, obj);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.ut.JsonUtils", "putValue", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
