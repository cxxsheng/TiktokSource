package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11UP, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11UP {
    public static String LIZIZ(String... strArr) {
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return "";
    }

    public static boolean LIZJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String lastPathSegment = Uri.parse(str).getLastPathSegment();
        if (TextUtils.isEmpty(lastPathSegment)) {
            return true;
        }
        return lastPathSegment.endsWith(".apk");
    }

    public static JSONObject LIZLLL(JSONObject... jSONObjectArr) {
        JSONObject jSONObject = new JSONObject();
        if (jSONObjectArr.length != 0) {
            for (JSONObject jSONObject2 : jSONObjectArr) {
                if (jSONObject2 != null) {
                    LIZ(jSONObject2, jSONObject);
                }
            }
        }
        return jSONObject;
    }

    public static long LJ(JSONObject jSONObject, String str) {
        long jLongValue = 0;
        if (jSONObject == null) {
            return 0L;
        }
        try {
            jLongValue = Long.valueOf(jSONObject.optString(str)).longValue();
            return jLongValue;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.api.ut.ToolUtils", "optlon", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return jLongValue;
        }
    }

    public static void LIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null && jSONObject2 != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject.get(next));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.api.ut.ToolUtils", "copyJson", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
