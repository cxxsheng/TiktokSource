package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService;
import com.ss.android.ugc.aweme.ml.feature.track.SmartDataTrackerServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.131S, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C131S {
    public static final ISmartDataTrackerService LIZ;

    static {
        ISmartDataTrackerService iSmartDataTrackerServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISmartDataTrackerService.class, false);
        if (serviceFromMap != null) {
            iSmartDataTrackerServiceLIZ = (ISmartDataTrackerService) serviceFromMap;
        } else {
            iSmartDataTrackerServiceLIZ = SmartDataTrackerServiceImpl.LIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iSmartDataTrackerServiceLIZ, "getService(...)");
        LIZ = iSmartDataTrackerServiceLIZ;
    }
}
