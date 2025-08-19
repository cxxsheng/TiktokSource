package X;

import com.bytedance.ies.outertest.web.OuterTestWebActivity;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import org.json.JSONObject;

/* renamed from: X.12HP, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12HP extends BaseStatelessMethod<JSONObject, JSONObject> {
    public final OuterTestWebActivity a;

    public C12HP(OuterTestWebActivity outerTestWebActivity) {
        this.a = outerTestWebActivity;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final JSONObject invoke(JSONObject jSONObject, CallContext callContext) {
        C19769412Gj.LIZIZ("outertest_jsb_call", "outertest_back_mode", null, null, null, 28);
        JSONObject jSONObject2 = new JSONObject();
        C19770212Gr.LIZ(jSONObject2, new ALambdaS512S0200000_39(this, jSONObject, 158));
        return jSONObject2;
    }
}
