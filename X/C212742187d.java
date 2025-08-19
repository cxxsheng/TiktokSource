package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.187d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212742187d extends C187Z {
    public C212742187d(boolean z, String str) throws JSONException {
        super("promotions");
        JSONObject jSONObject = this.LIZ;
        jSONObject.put("log_id", "");
        if (str != null) {
            jSONObject.put("error", str);
        }
        jSONObject.put("show_cart", z ? 1 : 0);
    }
}
