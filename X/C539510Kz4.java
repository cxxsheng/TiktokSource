package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.model.AlbumQrCodeScanResult;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Kz4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C539510Kz4 extends ECBaseBridgeMethod {
    public ECBaseBridgeMethod.IReturn a;
    public final String b = "ecAlbumScan";

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.b;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessage(AlbumQrCodeScanResult result) throws JSONException {
        Intrinsics.checkNotNullParameter(result, "result");
        ECBaseBridgeMethod.IReturn iReturn = this.a;
        if (iReturn != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("qrCode", result.getResult());
            jSONObject.put("status", result.getStatus().getValue());
            iReturn.onSuccess(jSONObject, 1, "");
        }
        this.a = null;
        EventBus.getDefault().unregister(this);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Context context = getContext();
        if (context != null) {
            this.a = iReturn;
            EventBus.getDefault().unregister(this);
            EventBus.getDefault().register(this);
            ECRouterService.INSTANCE.openSchema(context, "sslocal://aweme/scanAlbum");
        }
    }
}
