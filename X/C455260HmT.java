package X;

import com.huawei.hms.kit.awareness.internal.hmscore.AwarenessInBean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HmT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455260HmT {
    public final void LIZ(JSONArray jSONArray) throws JSONException {
        if (jSONArray != null && jSONArray.length() > 0) {
            JSONArray jSONArray2 = new JSONArray();
            JSONArray jSONArray3 = new JSONArray();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    JSONObject jSONObject = new JSONObject();
                    C455040Hm7.LIZ(jSONObject, "packageName", jSONObjectOptJSONObject.optString("packageName"));
                    C455040Hm7.LIZ(jSONObject, "lastUpdateTime", Long.valueOf(jSONObjectOptJSONObject.optLong("lastUpdateTime")));
                    C455040Hm7.LIZ(jSONObject, "firstInstallTime", Long.valueOf(jSONObjectOptJSONObject.optLong("firstInstallTime")));
                    C455040Hm7.LIZ(jSONObject, AwarenessInBean.VERSION_NAME, jSONObjectOptJSONObject.optString(AwarenessInBean.VERSION_NAME));
                    C455040Hm7.LIZ(jSONObject, "longVersionCode", Long.valueOf(jSONObjectOptJSONObject.optLong("longVersionCode")));
                    C455040Hm7.LIZ(jSONObject, "appVersionCode", Integer.valueOf(jSONObjectOptJSONObject.optInt("appVersionCode")));
                    C455040Hm7.LIZ(jSONObject, "appName", jSONObjectOptJSONObject.optString("appName"));
                    C455040Hm7.LIZ(jSONObject, "appType", Integer.valueOf(jSONObjectOptJSONObject.optInt("appType")));
                    C455040Hm7.LIZ(jSONObject, "appSigningMD5", jSONObjectOptJSONObject.optString("appSigningMD5"));
                    C455040Hm7.LIZ(jSONObject, "isInstalled", Integer.valueOf(jSONObjectOptJSONObject.optInt("isInstalled")));
                    C455040Hm7.LIZ(jSONObject, "appScheme", jSONObjectOptJSONObject.optString("appScheme"));
                    jSONArray2.put(jSONObject);
                    if (jSONObjectOptJSONObject.optInt("appType") == 0 || jSONObjectOptJSONObject.optInt("appType") == 2) {
                        jSONArray3.put(jSONObject);
                    }
                }
            }
            InterfaceC455270HmU interfaceC455270HmU = (InterfaceC455270HmU) C455520Hmt.LIZ(InterfaceC455270HmU.class);
            if (interfaceC455270HmU != null) {
                interfaceC455270HmU.LIZIZ();
            }
        }
    }
}
