package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0p9K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1504670p9K extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "userSelected";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1504670p9K(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        InterfaceC1504680p9L interfaceC1504680p9L = (InterfaceC1504680p9L) getContextProviderFactory().provideInstance(InterfaceC1504680p9L.class);
        if (interfaceC1504680p9L == null) {
            iReturn.onFailed(0, "no receiver");
        } else {
            interfaceC1504680p9L.LIZ(params.optInt("select"));
            iReturn.onSuccess(null);
        }
    }
}
