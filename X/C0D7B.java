package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D7B, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D7B extends ECBaseBridgeMethod {
    public static final C317330CPg a = new Object() { // from class: X.0CPg
    };
    public static WeakReference<Function1<Boolean, Unit>> b;

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return "ec.mallBackViewAnim";
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
        Function1<Boolean, Unit> function1;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        boolean zOptBoolean = params.optBoolean("isExpand", false);
        WeakReference<Function1<Boolean, Unit>> weakReference = b;
        if (weakReference != null && (function1 = weakReference.get()) != null) {
            function1.invoke(Boolean.valueOf(zOptBoolean));
        }
    }
}
