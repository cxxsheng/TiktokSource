package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D7F, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D7F extends ECBaseBridgeMethod {
    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return "ecomSwtichTaskBannerVisible";
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
        boolean z;
        Function1<String, Unit> function1;
        Function3<JSONObject, String, Boolean, Unit> function3;
        View view;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("containerID");
        int i = 0;
        if (params.optInt("visible", 0) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (strOptString != null && (view = (View) ((LinkedHashMap) C337640D5j.i).get(strOptString)) != null) {
            if (!z) {
                i = 8;
            }
            view.setVisibility(i);
        }
        if (z) {
            WeakReference<Function3<JSONObject, String, Boolean, Unit>> weakReference = C0D7C.LIZ;
            if (weakReference != null && (function3 = weakReference.get()) != null) {
                Intrinsics.checkNotNull(strOptString);
                function3.invoke(null, strOptString, Boolean.TRUE);
                return;
            }
            return;
        }
        WeakReference<Function1<String, Unit>> weakReference2 = C0D7C.LIZIZ;
        if (weakReference2 == null || (function1 = weakReference2.get()) == null) {
            return;
        }
        Intrinsics.checkNotNull(strOptString);
        function1.invoke(strOptString);
    }
}
