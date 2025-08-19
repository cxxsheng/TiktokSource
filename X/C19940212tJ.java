package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feature.api.IMLDataCenterService;
import com.ss.android.ugc.aweme.ml.feature.MLDataCenterServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12tJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19940212tJ {
    public static final IMLDataCenterService LIZ;

    static {
        IMLDataCenterService iMLDataCenterServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMLDataCenterService.class, false);
        if (serviceFromMap != null) {
            iMLDataCenterServiceLIZ = (IMLDataCenterService) serviceFromMap;
        } else {
            iMLDataCenterServiceLIZ = MLDataCenterServiceImpl.LIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iMLDataCenterServiceLIZ, "getService(...)");
        LIZ = iMLDataCenterServiceLIZ;
    }
}
