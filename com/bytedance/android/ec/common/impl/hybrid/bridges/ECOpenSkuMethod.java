package com.bytedance.android.ec.common.impl.hybrid.bridges;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECOpenSkuMethod extends ECBaseBridgeMethod {
    public final String a = "openNativeSKU";

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.a;
    }

    public final BtmModel LIZ(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("btm");
        if (strOptString != null && strOptString.length() != 0) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("bcm");
            BtmModel btmModel = new BtmModel();
            btmModel.setBtm(strOptString);
            PageFinder pageFinderVia = PageFinder.via(getECBaseBridgeExtraParams().getHybridView());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            btmModel.setPageFinder(pageFinderVia);
            btmModel.setBcm(BcmParams.Companion.fromJSON(jSONObjectOptJSONObject));
            return btmModel;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0151  */
    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r146, com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod.IReturn r147) {
        /*
            Method dump skipped, instructions count: 858
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.hybrid.bridges.ECOpenSkuMethod.handle(org.json.JSONObject, com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod$IReturn):void");
    }
}
