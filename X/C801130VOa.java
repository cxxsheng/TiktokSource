package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VOa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C801130VOa {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, int i, boolean z, boolean z2, String str2, int i2) throws JSONException {
        String str3;
        String str4;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("source", i);
        jSONObject.put("click_type", str);
        if (z) {
            str3 = "success";
        } else {
            str3 = "fail";
        }
        jSONObject.put("status", str3);
        if (z2) {
            str4 = "yes";
        } else {
            str4 = "no";
        }
        jSONObject.put("is_pass", str4);
        jSONObject.put("error_code", i2);
        jSONObject.put("fail_info", str2);
        C804750Vao.LIZ("login_certification_window_click", jSONObject);
    }
}
