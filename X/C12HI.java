package X;

import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.ALambdaS262S0300000_39;
import org.json.JSONObject;

/* renamed from: X.12HI, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12HI extends BaseStatelessMethod<JSONObject, JSONObject> {
    public final C12HV a;

    public C12HI(C12HV c12hv) {
        this.a = c12hv;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final JSONObject invoke(JSONObject jSONObject, CallContext callContext) {
        C19769412Gj.LIZIZ("outertest_jsb_call", "outertest_toast", null, null, null, 28);
        JSONObject jSONObject2 = new JSONObject();
        C19770212Gr.LIZ(jSONObject2, new ALambdaS262S0300000_39(this, jSONObject, callContext, 21));
        return jSONObject2;
    }
}
