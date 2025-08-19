package X;

import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import org.json.JSONObject;

/* renamed from: X.0mrs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1416970mrs extends BaseStatelessMethod<JSONObject, Object> {
    public final InterfaceC1416960mrr a = C1GJ7.LIZ("webcast_jsb_local_data");

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(JSONObject jSONObject, CallContext callContext) {
        JSONObject jSONObject2 = jSONObject;
        String strOptString = jSONObject2.optString("key");
        String strOptString2 = jSONObject2.optString("data");
        InterfaceC1416960mrr interfaceC1416960mrr = this.a;
        if (interfaceC1416960mrr != null) {
            interfaceC1416960mrr.putString(strOptString, strOptString2);
            return null;
        }
        return null;
    }
}
