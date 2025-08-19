package X;

import com.bytedance.android.live.initialize.IWTOSingleTask;
import com.bytedance.android.live.initialize.IWTOTask;
import com.bytedance.android.live.initialize.WTOSingleTaskCollection;
import com.bytedance.android.live.initialize.model.WTOTaskProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14SF, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14SF {
    public static final WTOTaskProxy LIZ(IWTOTask iWTOTask) {
        Intrinsics.checkNotNullParameter(iWTOTask, "<this>");
        if (iWTOTask instanceof IWTOSingleTask) {
            WTOSingleTaskCollection wTOSingleTaskCollection = WTOSingleTaskCollection.INSTANCE;
            WTOTaskProxy wTOTaskProxy = wTOSingleTaskCollection.getSingleTask2Proxy$live_initialize_scheduler_release().get(iWTOTask);
            if (wTOTaskProxy == null) {
                WTOTaskProxy wTOTaskProxy2 = new WTOTaskProxy(iWTOTask);
                wTOSingleTaskCollection.getSingleTask2Proxy$live_initialize_scheduler_release().put(iWTOTask, wTOTaskProxy2);
                return wTOTaskProxy2;
            }
            return wTOTaskProxy;
        }
        return new WTOTaskProxy(iWTOTask);
    }
}
