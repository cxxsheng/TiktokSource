package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pH1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1509440pH1 extends BaseBridgeMethod {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "showPlayableEndingMask";
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1509440pH1(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
    public final void handle(JSONObject params, BaseBridgeMethod.IReturn iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        InterfaceC1509480pH5 interfaceC1509480pH5 = (InterfaceC1509480pH5) getContextProviderFactory().provideInstance(InterfaceC1509480pH5.class);
        if (interfaceC1509480pH5 != null) {
            interfaceC1509480pH5.show(params.optInt(MiPushCommandMessage.KEY_REASON));
            iReturn.onSuccess(null, 1, null);
        } else {
            iReturn.onFailed(0, "IShowPlayableEndingMask is not registered");
        }
    }
}
