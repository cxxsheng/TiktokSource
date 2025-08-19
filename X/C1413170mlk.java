package X;

import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0mlk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1413170mlk extends BaseStatefulMethod<JSONObject, Object> {
    public final InterfaceC1413200mln a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    public C1413170mlk(InterfaceC1413200mln interfaceC1413200mln) {
        this.a = interfaceC1413200mln;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject params, CallContext context) throws JSONException {
        String containerId;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObject = new JSONObject();
        InterfaceC1413200mln interfaceC1413200mln = this.a;
        if (interfaceC1413200mln == null || (containerId = interfaceC1413200mln.getContainerId()) == null) {
            containerId = "";
        }
        jSONObject.put("containerID", containerId);
        finishWithResult(jSONObject);
    }
}
