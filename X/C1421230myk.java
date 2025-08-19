package X;

import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0myk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421230myk extends BaseStatefulMethod<JSONObject, Object> {
    public final IHybridComponent a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    public C1421230myk(IHybridComponent iHybridComponent) {
        this.a = iHybridComponent;
    }

    public C1421230myk(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        IHybridComponent iHybridComponent = (IHybridComponent) contextProviderFactory.provideInstance(IHybridComponent.class);
        if (iHybridComponent != null) {
            this.a = iHybridComponent;
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject params, CallContext context) throws JSONException {
        String strContainerId;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObject = new JSONObject();
        IHybridComponent iHybridComponent = this.a;
        if (iHybridComponent == null || (strContainerId = iHybridComponent.containerId()) == null) {
            strContainerId = "";
        }
        jSONObject.put("containerID", strContainerId);
        jSONObject.put("msg", "SUCCESS");
        finishWithResult(jSONObject);
    }
}
