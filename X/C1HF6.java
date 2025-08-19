package X;

import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* renamed from: X.1HF6, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HF6 extends BaseStatelessMethod<JSONObject, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(JSONObject jSONObject, CallContext callContext) {
        JSONObject jSONObject2 = jSONObject;
        String strOptString = jSONObject2.optString("url");
        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("metrics");
        JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject(MiPushMessage.KEY_EXTRA);
        String strOptString2 = "";
        if (jSONObjectOptJSONObject2 != null) {
            strOptString2 = jSONObjectOptJSONObject2.optString("event_name");
        }
        Object objLIZ = C1HF9.LIZ();
        if (C1HFB.LIZJ == null) {
            synchronized (C1HFB.class) {
                if (C1HFB.LIZJ == null) {
                    C1HFB.LIZJ = new C1HFB();
                }
            }
        }
        ((C1HF8) objLIZ).LIZ = C1HFB.LIZJ;
        ((C1HF9) C1HF9.LIZ()).LIZIZ(strOptString, strOptString2, null, jSONObjectOptJSONObject, jSONObjectOptJSONObject2, 3);
        return null;
    }
}
