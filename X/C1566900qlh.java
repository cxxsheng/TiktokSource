package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qlh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1566900qlh extends BaseBridgeMethod {
    public final String a;

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1566900qlh(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "getMaskAvailableSpace";
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
    public final void handle(JSONObject params, BaseBridgeMethod.IReturn iReturn) throws JSONException {
        int iLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        InterfaceC1566910qli interfaceC1566910qli = (InterfaceC1566910qli) getContextProviderFactory().provideInstance(InterfaceC1566910qli.class);
        int iLIZIZ = 0;
        if (interfaceC1566910qli != null) {
            iLIZ = interfaceC1566910qli.LIZ();
        } else {
            iLIZ = 0;
        }
        InterfaceC1566910qli interfaceC1566910qli2 = (InterfaceC1566910qli) getContextProviderFactory().provideInstance(InterfaceC1566910qli.class);
        if (interfaceC1566910qli2 != null) {
            iLIZIZ = interfaceC1566910qli2.LIZIZ();
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("top_height", iLIZ);
        jSONObject.put("bottom_height", iLIZIZ);
        iReturn.onSuccess(jSONObject);
    }
}
