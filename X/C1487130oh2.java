package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IPerformanceEventKitService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oh2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1487130oh2 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String event, Object obj) {
        Intrinsics.checkNotNullParameter(event, "event");
        IPerformanceEventKitService iPerformanceEventKitService = (IPerformanceEventKitService) ServiceManager.getService(IPerformanceEventKitService.class);
        if (iPerformanceEventKitService != null) {
            iPerformanceEventKitService.trigger(event, obj);
        }
    }
}
