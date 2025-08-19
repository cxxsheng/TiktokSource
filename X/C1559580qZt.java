package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qZt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1559580qZt extends BaseBridgeMethod {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "feedInteractionState";
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1559580qZt(ContextProviderFactory factory) {
        super(factory);
        Intrinsics.checkNotNullParameter(factory, "factory");
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
    public final void handle(JSONObject params, BaseBridgeMethod.IReturn iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        int iOptInt = params.optInt("state");
        int iOptInt2 = params.optInt("from");
        InterfaceC1559590qZu interfaceC1559590qZu = (InterfaceC1559590qZu) getContextProviderFactory().provideInstance(InterfaceC1559590qZu.class);
        if (interfaceC1559590qZu != null) {
            interfaceC1559590qZu.LIZ(iOptInt, iOptInt2);
        }
    }
}
