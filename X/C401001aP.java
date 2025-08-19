package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01aP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C401001aP {
    public static void LIZJ(String str, JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put(str, 1);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.cr.NpthCheckUtils", "doErr", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void LIZ(String str, String str2, JSONObject jSONObject) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("err_empty_");
            sb.append(str2);
            LIZJ(StringBuilderCache.release(sb), jSONObject);
        }
    }

    public static void LIZIZ(String str, Object obj, JSONObject jSONObject) throws JSONException {
        if (obj == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("err_null_");
            sb.append(str);
            LIZJ(StringBuilderCache.release(sb), jSONObject);
        }
    }
}
