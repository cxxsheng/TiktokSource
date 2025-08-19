package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.apm.ApmAgent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cq5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031460cq5 extends AbstractC1506330pC0 {
    public final String a;
    public JSONObject b;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1031460cq5(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "getMegaObject";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        int i;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = C337610D5g.LIZ.get(strOptString);
        this.b = jSONObject2;
        if (jSONObject2 == null) {
            i = 0;
        } else {
            i = 1;
        }
        jSONObject.put("code", i);
        jSONObject.put("data", this.b);
        iReturn.onRawSuccess(jSONObject);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("id", strOptString);
        jSONObject3.put("is_rifle", false);
        ApmAgent.monitorStatusAndEvent("ec_get_rifle_mega_object", i, jSONObject3, null, null);
    }
}
