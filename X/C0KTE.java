package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0KTE, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KTE extends AbstractC1506330pC0 {
    public static final ConcurrentHashMap<String, Integer> a = new ConcurrentHashMap<>();

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "check_follow_status";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0KTE(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONObject jSONObject = new JSONObject();
        ConcurrentHashMap<String, Integer> concurrentHashMap = a;
        String strOptString = params.optString("uid");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        jSONObject.put("follow_status", concurrentHashMap.get(C501110JeE.LIZ(strOptString)));
        iReturn.onSuccess(jSONObject);
    }
}
