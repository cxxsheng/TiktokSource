package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D7D, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D7D extends ECBaseBridgeMethod {
    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return "ecomHideTaskBanner";
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
        boolean z;
        Function1<String, Unit> function1;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("containerID");
        if (strOptString != null) {
            Map<String, C337640D5j> map = C337640D5j.i;
            C337640D5j c337640D5j = (C337640D5j) ((LinkedHashMap) map).get(strOptString);
            if (c337640D5j != null) {
                c337640D5j.release();
                z = true;
            } else {
                z = false;
            }
            map.remove(strOptString);
            if (z) {
                iReturn.onSuccess(new JSONObject());
                WeakReference<Function1<String, Unit>> weakReference = C0D7C.LIZIZ;
                if (weakReference != null && (function1 = weakReference.get()) != null) {
                    Intrinsics.checkNotNull(strOptString);
                    function1.invoke(strOptString);
                    return;
                }
                return;
            }
        }
        iReturn.onFailed(0, "invalid containerID");
    }
}
