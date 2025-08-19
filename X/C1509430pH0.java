package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pH0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1509430pH0 extends BaseBridgeMethod {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "setCurrentVideo";
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1509430pH0(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
    public final void handle(JSONObject params, BaseBridgeMethod.IReturn iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        InterfaceC1509460pH3 interfaceC1509460pH3 = (InterfaceC1509460pH3) getContextProviderFactory().provideInstance(InterfaceC1509460pH3.class);
        if (interfaceC1509460pH3 != null) {
            String strOptString = params.optString("videoId");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            interfaceC1509460pH3.LIZ(strOptString, params.optBoolean("isAuto", true));
            iReturn.onSuccess(null, 1, null);
            return;
        }
        iReturn.onFailed(0, "ISetCurrentVideo is not registered");
    }
}
