package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.apm.ApmAgent;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0D7H, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D7H extends ECBaseBridgeMethod {
    public final String a = "getMegaObject";
    public JSONObject b;

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.a;
    }

    static {
        new Object() { // from class: X.0CPe
        };
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
        int i;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("id");
        JSONObject jSONObject = new JSONObject();
        if (strOptString != null) {
            this.b = ECMegaUrlDataUtils.INSTANCE.getMegaObjectById(strOptString);
        }
        if (this.b == null) {
            i = 0;
        } else {
            i = 1;
        }
        jSONObject.put("code", i);
        jSONObject.put("data", this.b);
        iReturn.onRawSuccess(jSONObject);
        Intrinsics.checkNotNull(strOptString);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("id", strOptString);
        jSONObject2.put("is_rifle", true);
        ApmAgent.monitorStatusAndEvent("ec_get_rifle_mega_object", i, jSONObject2, null, null);
    }
}
