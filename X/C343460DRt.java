package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.data.api.IECCartService;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DRt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C343460DRt extends ECBaseBridgeMethod {
    public final String a = "ec.cartOpenCustomPopup";

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
        Pair<Boolean, String> pairLIZ;
        IECCartService cartService;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Context context = getContext();
        if (context != null) {
            IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
            String second = null;
            if (iEShoppingService != null && (cartService = iEShoppingService.getCartService()) != null) {
                pairLIZ = cartService.LIZ(context, params);
            } else {
                pairLIZ = null;
            }
            if (pairLIZ != null) {
                if (pairLIZ.getFirst().booleanValue()) {
                    iReturn.onSuccess("success");
                    return;
                }
                second = pairLIZ.getSecond();
            }
            iReturn.onFailed(0, second);
        }
    }
}
