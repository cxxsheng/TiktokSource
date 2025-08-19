package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0D7W, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D7W extends ECBaseBridgeMethod {
    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return "ec.getHomePageMallSource";
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", 1);
            IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
            if (iEShoppingHostService != null) {
                numValueOf = Integer.valueOf(iEShoppingHostService.getHomePageMallSource());
            } else {
                numValueOf = null;
            }
            jSONObject.put("mallSourceType", numValueOf);
            iReturn.onRawSuccess(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.bri.ecg4", "h", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject.put("code", 0);
            jSONObject.put("msg", e.getMessage());
            iReturn.onRawSuccess(jSONObject);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }
}
