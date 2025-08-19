package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feature.api.IPitayaFeatureCenterService;
import com.ss.android.ugc.aweme.ml.feature.pitaya.PitayaFeatureCenterServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.135a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199947135a {
    public static final IPitayaFeatureCenterService LIZ;

    static {
        IPitayaFeatureCenterService iPitayaFeatureCenterServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPitayaFeatureCenterService.class, false);
        if (serviceFromMap != null) {
            iPitayaFeatureCenterServiceLIZ = (IPitayaFeatureCenterService) serviceFromMap;
        } else {
            iPitayaFeatureCenterServiceLIZ = PitayaFeatureCenterServiceImpl.LIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iPitayaFeatureCenterServiceLIZ, "getService(...)");
        LIZ = iPitayaFeatureCenterServiceLIZ;
    }
}
