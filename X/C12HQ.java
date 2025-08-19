package X;

import android.view.Window;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import org.json.JSONObject;

/* renamed from: X.12HQ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12HQ extends BaseStatelessMethod<JSONObject, JSONObject> {
    public final Window a;

    public C12HQ(Window window) {
        this.a = window;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final JSONObject invoke(JSONObject jSONObject, CallContext callContext) {
        C19769412Gj.LIZIZ("outertest_jsb_call", "set_status_bar", null, null, null, 28);
        JSONObject jSONObject2 = new JSONObject();
        C19770212Gr.LIZ(jSONObject2, new ALambdaS512S0200000_39(this, jSONObject, BalanceExecutionNormalLow.ID));
        return jSONObject2;
    }
}
