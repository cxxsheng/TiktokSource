package X;

import com.bytedance.applog.isolate.DataIsolateKey;
import org.json.JSONObject;

/* renamed from: X.12qj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19924212qj {
    public static String LIZ(DataIsolateKey dataIsolateKey, JSONObject jSONObject) {
        if (jSONObject != null && dataIsolateKey != null && dataIsolateKey == DataIsolateKey.USER_ID) {
            return jSONObject.optString("user_id", "0");
        }
        return "";
    }
}
