package X;

import java.util.LinkedHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YGC, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YGC {
    public final void LIZ(String str, JSONObject jSONObject) throws JSONException {
        C21403318ii c21403318ii;
        Integer numValueOf;
        if (str != null && jSONObject != null && (c21403318ii = (C21403318ii) ((LinkedHashMap) C21403418ij.LIZ).get(str)) != null && c21403318ii.LIZ == 40016) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ad_extra_data");
            if (jSONObjectOptJSONObject != null && (numValueOf = Integer.valueOf(jSONObjectOptJSONObject.optInt("ad_rit"))) != null && (numValueOf.intValue() == 40006 || numValueOf.intValue() == 40066 || numValueOf.intValue() == 40086)) {
                return;
            }
            C21403418ij.LIZLLL(str, jSONObject);
        }
    }
}
