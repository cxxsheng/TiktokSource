package X;

import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import org.json.JSONObject;

/* renamed from: X.0mrz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1417040mrz extends BaseStatelessMethod<JSONObject, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(JSONObject jSONObject, CallContext callContext) {
        JSONObject jSONObject2 = jSONObject;
        jSONObject2.optString("type");
        jSONObject2.optString("url");
        jSONObject2.optInt("level");
        RxBus.LIZJ().LIZ(new C1417050ms0());
        return null;
    }
}
