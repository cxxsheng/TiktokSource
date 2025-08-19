package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ml.api.ISmartVirtualPreloadService;
import com.ss.android.ugc.aweme.ml.impl.train_virtual.SmartVirtualPreloadServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.132G, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C132G {
    public static final ISmartVirtualPreloadService LIZ;

    static {
        ISmartVirtualPreloadService iSmartVirtualPreloadServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISmartVirtualPreloadService.class, false);
        if (serviceFromMap != null) {
            iSmartVirtualPreloadServiceLIZIZ = (ISmartVirtualPreloadService) serviceFromMap;
        } else {
            iSmartVirtualPreloadServiceLIZIZ = SmartVirtualPreloadServiceImpl.LIZIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iSmartVirtualPreloadServiceLIZIZ, "getService(...)");
        LIZ = iSmartVirtualPreloadServiceLIZIZ;
    }
}
