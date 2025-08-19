package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fvw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1150410fvw {
    public static void LIZ(String str, String str2) {
        if (!LuckyCatConfigManager.getInstance().isDebug()) {
            return;
        }
        if (str.contains("?")) {
            str = str.substring(0, str.indexOf("?"));
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (!C1142800fjf.LIZ(jSONObject)) {
                C1159330gAK.LIZ(jSONObject.optInt("err_no"), "net_get", O.C("url: ", str, " err_tips: ", jSONObject.optString("err_tips")));
            }
            if (jSONObject.optJSONObject("data") != null) {
                C1159330gAK.LIZJ("net_get", O.C("url: ", str));
            } else {
                C1159330gAK.LIZ(100001, "net_get", O.C("url: ", str, " >>> data empty"));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.ut.CheckUtils", "checkNetRequest", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            C1159330gAK.LIZ(100002, "net_get", O.C("url: ", str, " >>> data empty"));
        }
    }
}
