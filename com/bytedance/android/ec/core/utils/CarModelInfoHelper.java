package com.bytedance.android.ec.core.utils;

import X.C349970Dh2;
import com.bytedance.android.ec.core.utils.CarModelSelectInfo;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.RefreshSelectedCarModelEvent;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class CarModelInfoHelper {
    public static final CarModelInfoHelper INSTANCE = new CarModelInfoHelper();
    public static final C349970Dh2 LIZ = new IECJsEventSubscriber() { // from class: X.0Dh2
        @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
        public void onReceiveJsEvent(JSONObject params) {
            Intrinsics.checkNotNullParameter(params, "params");
            CarModelSelectInfo carModelSelectInfo = new CarModelSelectInfo();
            carModelSelectInfo.setId(params.optString("id", ""));
            carModelSelectInfo.setModel(params.optString("model", ""));
            EventBusWrapper.post(new RefreshSelectedCarModelEvent(carModelSelectInfo));
        }
    };

    public final void clearCarData() {
    }

    public final IECJsEventSubscriber getJsEventSubscriber() {
        return LIZ;
    }
}
