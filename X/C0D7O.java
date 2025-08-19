package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.hybrid.events.ECOpenShopEvent;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.commerce.base.string.StringUtilKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D7O, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D7O extends ECBaseBridgeMethod {
    public final String a = "openShop";

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.a;
    }

    static {
        new Object() { // from class: X.0CPj
        };
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        int iIntValue = 0;
        Integer numValueOf = Integer.valueOf(params.optInt("tab", 0));
        if (numValueOf.intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            iIntValue = numValueOf.intValue();
        }
        String strOptString = params.optString("product_tab_params");
        if (!StringUtilKt.isNotNullOrEmpty(strOptString) || strOptString == null) {
            strOptString = "";
        }
        String strOptString2 = params.optString("product_tab_pass_through_api");
        if (!StringUtilKt.isNotNullOrEmpty(strOptString2) || strOptString2 == null) {
            strOptString2 = null;
        }
        String strOptString3 = params.optString("toast_msg");
        if (iIntValue != 0) {
            EventBusWrapper.post(new ECOpenShopEvent(iIntValue, strOptString, strOptString2, true, strOptString3, null));
        }
    }
}
