package X;

import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.depend.IAppLogDepend;
import com.bytedance.android.btm.api.model.EventModelV1;
import com.bytedance.android.btm.api.model.EventModelV3;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dpi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2272071Dpi implements IAppLogDepend {
    @Override // com.bytedance.android.btm.api.depend.IAppLogDepend
    public void onEventV1(EventModelV1 model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // com.bytedance.android.btm.api.depend.IAppLogDepend
    public void onEventV3(EventModelV3 model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.getEvent() == null) {
            return;
        }
        BtmSDK.INSTANCE.addBtmEventParam(new EventModelV3(model.getEvent(), model.getParams()));
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(model.getEvent(), model.getParams(), "com.ss.android.ugc.aweme.init.runnable.BtmDefaultConfigImpl", "com.ss.android.ugc.aweme.init.runnable.BtmDefaultConfigImpl$getAppLogDepend$1", "onEventV3", "(Lcom/bytedance/android/btm/api/model/EventModelV3;)V", "0");
    }
}
