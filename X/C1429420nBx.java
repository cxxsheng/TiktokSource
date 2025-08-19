package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.JsBridgeException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nBx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429420nBx {
    public static boolean LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> JSONObject LIZJ(T t2) {
        if (!(t2 instanceof JSONObject)) {
            return null;
        }
        try {
            ((JSONObject) t2).put("code", 1);
            return (JSONObject) t2;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.jsb2.SerializeHelper", "gsures1j", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public static String LIZ(Throwable th) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            if (th instanceof JsBridgeException) {
                i = ((JsBridgeException) th).code;
            } else {
                i = 0;
            }
            jSONObject.put("code", i);
            if (th != null && !TextUtils.isEmpty(th.getMessage())) {
                jSONObject.put("msg", th.getMessage());
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.jsb2.SerializeHelper", "gerres1", "org/json/JSONException", ProfileManager.VERSION);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> String LIZIZ(C1429430nBy c1429430nBy, T t2) throws JSONException {
        String strSubstring;
        if ((t2 instanceof JSONObject) && LIZ && c1429430nBy.LIZIZ) {
            JSONObject jSONObject = (JSONObject) t2;
            try {
                jSONObject.put("code", 1);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.web.jsb2.SerializeHelper", "getSuccessResponse", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        String strLIZIZ = c1429430nBy.LIZIZ(t2);
        if (TextUtils.isEmpty(strLIZIZ)) {
            return "{\"code\":1}";
        }
        if (LIZ) {
            strSubstring = strLIZIZ.substring(1, strLIZIZ.length() - 1);
        } else {
            strSubstring = "";
        }
        String strConcat = "{\"code\":1,\"__data\":".concat(strLIZIZ);
        if (!strSubstring.isEmpty()) {
            new StringBuilder();
            return O.C(strConcat, Constants.ACCEPT_TIME_SEPARATOR_SP, strSubstring, "}");
        }
        new StringBuilder();
        return O.C(strConcat, "}");
    }
}
