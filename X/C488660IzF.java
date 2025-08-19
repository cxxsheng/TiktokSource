package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feature.api.ISmartFullEventService;
import com.ss.android.ugc.aweme.ml.feature.SmartFullEventServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IzF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C488660IzF {
    public static final ISmartFullEventService LIZ;

    static {
        ISmartFullEventService iSmartFullEventServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISmartFullEventService.class, false);
        if (serviceFromMap != null) {
            iSmartFullEventServiceLIZ = (ISmartFullEventService) serviceFromMap;
        } else {
            iSmartFullEventServiceLIZ = SmartFullEventServiceImpl.LIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iSmartFullEventServiceLIZ, "getService(...)");
        LIZ = iSmartFullEventServiceLIZ;
    }
}
