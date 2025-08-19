package X;

import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0n6s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1426270n6s extends BaseStatelessMethod<JSONObject, JsonObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final JsonObject invoke(JSONObject jSONObject, CallContext callContext) {
        JSONObject param = jSONObject;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        JSONObject jSONObjectOptJSONObject = param.optJSONObject("args");
        int iOptInt = 0;
        if (jSONObjectOptJSONObject != null) {
            iOptInt = jSONObjectOptJSONObject.optInt("pull_down_height", 0);
        }
        RxBus.LIZJ().LIZ(new C2035307rQ(iOptInt));
        return null;
    }
}
