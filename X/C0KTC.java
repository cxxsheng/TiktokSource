package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IGrootService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0KTC, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KTC extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "touchAwemeToolAction";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0KTC(ContextProviderFactory providerFactory) {
        super(providerFactory);
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        IGrootService iGrootServiceGrootService;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Context context = getContext();
        if (context == null) {
            iReturn.onFailed(0, "context is Null");
        }
        IExternalService orNull = IExternalService.Companion.getOrNull();
        JSONObject jSONObjectHandle = null;
        if (orNull != null && (iGrootServiceGrootService = orNull.grootService()) != null) {
            Intrinsics.checkNotNull(context);
            jSONObjectHandle = iGrootServiceGrootService.handle(params, context);
        }
        iReturn.onSuccess(jSONObjectHandle);
    }
}
