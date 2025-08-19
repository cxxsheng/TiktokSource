package X;

import com.GlobalProxyLancet;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IQN, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IQN {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        if (jSONObject != null && jSONObject.length() != 0) {
            if (str != null && str.length() != 0) {
                jSONObject2 = new JSONObject(str);
            } else {
                jSONObject2 = new JSONObject();
            }
            jSONObject2.put("series_info", jSONObject);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        }
        return str;
    }
}
