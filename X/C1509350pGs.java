package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pGs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1509350pGs extends BaseBridgeMethod {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "playVoice";
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1509350pGs(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
    public final void handle(JSONObject params, BaseBridgeMethod.IReturn iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        InterfaceC1509360pGt interfaceC1509360pGt = (InterfaceC1509360pGt) getContextProviderFactory().provideInstance(InterfaceC1509360pGt.class);
        if (interfaceC1509360pGt != null) {
            String strOptString = params.optString("url");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            interfaceC1509360pGt.LIZ(strOptString, params.optBoolean("needVolumeDown", false));
            iReturn.onSuccess(null);
            return;
        }
        iReturn.onFailed(0, "IPlayVoice is not registered");
    }
}
