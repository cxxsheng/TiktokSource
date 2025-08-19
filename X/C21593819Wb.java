package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19Wb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21593819Wb extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "tryRefreshWithTrigger";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21593819Wb(ContextProviderFactory cpf) {
        super(cpf);
        Intrinsics.checkNotNullParameter(cpf, "cpf");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        InterfaceC2253781D3d interfaceC2253781D3d = (InterfaceC2253781D3d) getContextProviderFactory().provideInstance(FamiliarTabService.INSTANCE.baseService().LLIIZ());
        if (interfaceC2253781D3d != null) {
            interfaceC2253781D3d.Qt(params.optInt("refresh_type"));
        }
        iReturn.onSuccess("");
    }
}
