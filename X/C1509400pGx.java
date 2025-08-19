package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pGx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1509400pGx extends BaseBridgeMethod {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "interactiveVideoGeneralMethod";
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1509400pGx(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
    public final void handle(JSONObject params, BaseBridgeMethod.IReturn iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        InterfaceC1509410pGy interfaceC1509410pGy = (InterfaceC1509410pGy) getContextProviderFactory().provideInstance(InterfaceC1509410pGy.class);
        if (interfaceC1509410pGy != null) {
            String strOptString = params.optString("name");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            interfaceC1509410pGy.LIZ(strOptString, params.optJSONObject("params"));
            iReturn.onSuccess(null, 1, null);
            return;
        }
        iReturn.onFailed(0, "IInteractiveVideoGeneralHandler is not registered");
    }
}
