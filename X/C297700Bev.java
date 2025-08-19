package X;

import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Bev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C297700Bev extends BaseStatelessMethod<JSONObject, JSONObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final JSONObject invoke(JSONObject jSONObject, CallContext callContext) throws JSONException {
        JSONObject jSONObject2 = jSONObject;
        C297690Beu.LIZ(callContext).putString(jSONObject2.optString("key"), jSONObject2.optString("value")).apply();
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("code", 1);
        return jSONObject3;
    }
}
