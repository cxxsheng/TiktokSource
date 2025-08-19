package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ml.api.ISmartProfilePreloadService;
import com.ss.android.ugc.aweme.ml.impl.profile.SmartProfilePreloadServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.132c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199871132c {
    public static final ISmartProfilePreloadService LIZ;

    static {
        ISmartProfilePreloadService iSmartProfilePreloadServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISmartProfilePreloadService.class, false);
        if (serviceFromMap != null) {
            iSmartProfilePreloadServiceLIZIZ = (ISmartProfilePreloadService) serviceFromMap;
        } else {
            iSmartProfilePreloadServiceLIZIZ = SmartProfilePreloadServiceImpl.LIZIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iSmartProfilePreloadServiceLIZIZ, "getService(...)");
        LIZ = iSmartProfilePreloadServiceLIZIZ;
    }
}
