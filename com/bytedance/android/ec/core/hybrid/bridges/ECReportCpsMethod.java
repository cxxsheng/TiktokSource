package com.bytedance.android.ec.core.hybrid.bridges;

import Y.AConsumerS126S0100000_39;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.common.profilesdk.ProfileManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class ECReportCpsMethod extends ECBaseBridgeMethod {
    public final EcomShowInfoUploadApi a = (EcomShowInfoUploadApi) ECNetworkService.INSTANCE.create("https://report.snssdk.com/", EcomShowInfoUploadApi.class);
    public final String b = "ec.CPSTrack";

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.b;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("cpsTrack");
        if (TextUtils.isEmpty(strOptString)) {
            iReturn.onFailed(0, "cps track empty");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("cps_track", strOptString);
        String strOptString2 = params.optString("roomID");
        if (!TextUtils.isEmpty(strOptString2)) {
            linkedHashMap.put("room_id", strOptString2);
        }
        String strOptString3 = params.optString("productID");
        strOptString3.toString();
        if (!TextUtils.isEmpty(strOptString3)) {
            linkedHashMap.put("product_id", strOptString3);
        }
        linkedHashMap.put("source", ProfileManager.VERSION);
        linkedHashMap.put("client_ts", String.valueOf(System.currentTimeMillis()));
        linkedHashMap.put("sdk_version", "25.7.0.1");
        this.a.requestWithParams(linkedHashMap, 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(iReturn, 2), 2), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(iReturn, 3), 2));
    }
}
