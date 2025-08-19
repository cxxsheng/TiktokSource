package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15vV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20718215vV extends AbstractC1506330pC0 {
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
    public C20718215vV(ContextProviderFactory contextFactory) {
        super(contextFactory);
        Intrinsics.checkNotNullParameter(contextFactory, "contextFactory");
        this.a = "stampLoadSuccess";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        C1D82 c1d82 = (C1D82) getContextProviderFactory().provideInstance(C1D82.class);
        if (c1d82 != null) {
            c1d82.LIZ(iReturn, this.a, params);
        }
    }
}
