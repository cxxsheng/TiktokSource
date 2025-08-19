package X;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0myz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421380myz extends BaseStatelessMethod<JSONObject, JSONObject> {
    public final InterfaceC1421370myy a;

    public C1421380myz(InterfaceC1421370myy control) {
        Intrinsics.checkNotNullParameter(control, "control");
        this.a = control;
    }

    public C1421380myz(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = (InterfaceC1421370myy) contextProviderFactory.provideInstance(InterfaceC1421370myy.class);
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final JSONObject invoke(JSONObject params, CallContext context) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1421370myy interfaceC1421370myy = this.a;
        if (interfaceC1421370myy != null) {
            interfaceC1421370myy.hideLiveFloatWindow();
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        return jSONObject;
    }
}
