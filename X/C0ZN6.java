package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.vs.IVSHistoryProgressService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZN6, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZN6 {
    @JvmStatic
    public static final Long LIZ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IVSHistoryProgressService iVSHistoryProgressService = (IVSHistoryProgressService) ServiceManager.getService(IVSHistoryProgressService.class);
        if (iVSHistoryProgressService != null) {
            Long firstShowTime = iVSHistoryProgressService.getFirstShowTime(dataCenter);
            if (firstShowTime != null) {
                return Long.valueOf(firstShowTime.longValue() / 1000);
            }
            return firstShowTime;
        }
        return null;
    }
}
