package X;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0mz0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421390mz0 extends BaseStatelessMethod<JSONObject, JSONObject> {
    public final InterfaceC1421370myy a;

    public C1421390mz0(InterfaceC1421370myy control) {
        Intrinsics.checkNotNullParameter(control, "control");
        this.a = control;
    }

    public C1421390mz0(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = (InterfaceC1421370myy) contextProviderFactory.provideInstance(InterfaceC1421370myy.class);
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final JSONObject invoke(JSONObject jSONObject, CallContext context) throws JSONException {
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1421370myy interfaceC1421370myy = this.a;
        if (interfaceC1421370myy != null) {
            interfaceC1421370myy.showLiveFloatWindow(params);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code", 0);
        return jSONObject2;
    }
}
