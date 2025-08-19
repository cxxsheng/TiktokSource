package X;

import android.text.TextUtils;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Bet, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C297680Bet extends BaseStatelessMethod<JSONObject, JSONObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final JSONObject invoke(JSONObject jSONObject, CallContext callContext) throws JSONException {
        JSONObject jSONObject2 = jSONObject;
        boolean zEquals = TextUtils.equals(jSONObject2.optString("type", ""), "all");
        JSONObject jSONObject3 = new JSONObject();
        if (zEquals) {
            C297690Beu.LIZ(callContext).clear().apply();
        } else {
            C297690Beu.LIZ(callContext).remove(jSONObject2.optString("key")).apply();
        }
        jSONObject3.put("code", 1);
        return jSONObject3;
    }
}
