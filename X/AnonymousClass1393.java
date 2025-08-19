package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ml.api.SmartByteNNService;
import com.ss.android.ugc.aweme.ml.bytenn.SmartByteNNServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1393, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1393 {
    public static final SmartByteNNService LIZ;

    static {
        SmartByteNNService smartByteNNServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(SmartByteNNService.class, false);
        if (serviceFromMap != null) {
            smartByteNNServiceLIZ = (SmartByteNNService) serviceFromMap;
        } else {
            smartByteNNServiceLIZ = SmartByteNNServiceImpl.LIZ();
        }
        Intrinsics.checkNotNullExpressionValue(smartByteNNServiceLIZ, "getService(...)");
        LIZ = smartByteNNServiceLIZ;
    }
}
