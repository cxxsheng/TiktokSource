package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.cps.CyberProtectionInjector;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0D7Y, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D7Y extends ECBaseBridgeMethod {
    public final String a = "getECTrackParam";

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            String strOptString = params.optString("event_name");
            if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                CyberProtectionInjector.LIZ.getClass();
                String strLIZIZ = CyberProtectionInjector.LIZIZ(strOptString);
                if (strLIZIZ != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", 0);
                    jSONObject.put("data", strLIZIZ);
                    iReturn.onSuccess(jSONObject);
                    return;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", 1);
            iReturn.onSuccess(jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.bri.ecs94", "h", "java/lang/Throwable", ProfileManager.VERSION);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("code", 1);
            iReturn.onSuccess(jSONObject3);
        }
    }
}
