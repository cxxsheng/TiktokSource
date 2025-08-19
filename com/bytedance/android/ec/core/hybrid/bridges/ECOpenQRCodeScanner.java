package com.bytedance.android.ec.core.hybrid.bridges;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECOpenQRCodeScanner extends ECBaseBridgeMethod {
    public static final Companion Companion = new Companion();
    public static ECBaseBridgeMethod.IReturn lastCallback;
    public final String name = "openQRCodeScanner";

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public String getName() {
        return this.name;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        ECRouterService.INSTANCE.openSchema(getContext(), "sslocal://aweme/scan?page_from=2147483640&enter_from=false");
        lastCallback = iReturn;
    }

    public static final class Companion {
        public final boolean onGetQrResult(String result, int i, int i2, String str) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (i == 2147483640) {
                ECBaseBridgeMethod.IReturn iReturn = ECOpenQRCodeScanner.lastCallback;
                if (iReturn != null) {
                    iReturn.onSuccess(result, 1, "");
                }
                ECOpenQRCodeScanner.lastCallback = null;
                return true;
            }
            return false;
        }
    }
}
