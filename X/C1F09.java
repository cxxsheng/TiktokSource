package X;

import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.depend.IAppLogDepend;
import com.bytedance.android.btm.api.inner.IAppLog;
import com.bytedance.android.btm.api.model.EventModelV1;
import com.bytedance.android.btm.api.model.EventModelV3;

/* renamed from: X.1F09, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F09 implements IAppLog {
    @Override // com.bytedance.android.btm.api.inner.IAppLog
    public void onEventV1(EventModelV1 eventModelV1) {
        IAppLogDepend appLogDepend = BtmHostDependManager.INSTANCE.getAppLogDepend();
        if (appLogDepend != null) {
            appLogDepend.onEventV1(eventModelV1);
        }
    }

    @Override // com.bytedance.android.btm.api.inner.IAppLog
    public void onEventV3(EventModelV3 eventModelV3) {
        IAppLogDepend appLogDepend = BtmHostDependManager.INSTANCE.getAppLogDepend();
        if (appLogDepend != null) {
            appLogDepend.onEventV3(eventModelV3);
        }
    }
}
