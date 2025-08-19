package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ht1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1225480ht1 extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "getAdFeedbackInfo";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1225480ht1(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        JSONObject info;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        InterfaceC1225490ht2 interfaceC1225490ht2 = (InterfaceC1225490ht2) getContextProviderFactory().provideInstance(InterfaceC1225490ht2.class);
        if (interfaceC1225490ht2 != null && (info = interfaceC1225490ht2.getInfo()) != null) {
            iReturn.onSuccess(info);
        } else {
            iReturn.onFailed(-1, "empty feedback info");
        }
    }
}
