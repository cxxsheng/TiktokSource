package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ubo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779890Ubo {
    public static final void LIZ(String str, JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            jSONObject.put("code", 1);
            if (str == null) {
                str = "";
            }
            jSONObject.put("button", str);
        }
    }

    public static final void LIZIZ(String str, JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            jSONObject.put("code", 0);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("msg", "unknown");
            jSONObject.put("data", jSONObject2);
            if (str == null) {
                str = "";
            }
            jSONObject.put("button", str);
        }
    }
}
