package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qSs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555230qSs extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1555230qSs(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "setScrollableRect";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        int iOptInt = params.optInt("left");
        int iOptInt2 = params.optInt("right");
        int iOptInt3 = params.optInt("top");
        int iOptInt4 = params.optInt("bottom");
        InterfaceC1555250qSu interfaceC1555250qSu = (InterfaceC1555250qSu) getContextProviderFactory().provideInstance(InterfaceC1555250qSu.class);
        if (interfaceC1555250qSu != null) {
            interfaceC1555250qSu.LIZ(iOptInt, iOptInt3, iOptInt2, iOptInt4);
            iReturn.onSuccess(null);
        } else {
            iReturn.onFailed(0, "no receiver");
        }
    }
}
