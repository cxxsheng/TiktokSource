package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.sdk.ECSdk;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D74, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D74 extends ECBaseBridgeMethod {
    public final String a = "stopShowFloatNext";

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.a;
    }

    static {
        new Object() { // from class: X.0CPl
        };
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
        IVideoFloatWindowAdapter liveWindowService;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            liveWindowService.stopShowFloatInNextLifecycle();
        }
        iReturn.onSuccess(new JSONObject());
    }
}
