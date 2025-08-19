package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.impl.MLCommonServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03W1, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03W1 {
    public static final IMLCommonService LIZ;

    static {
        IMLCommonService iMLCommonServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMLCommonService.class, false);
        if (serviceFromMap != null) {
            iMLCommonServiceLIZ = (IMLCommonService) serviceFromMap;
        } else {
            iMLCommonServiceLIZ = MLCommonServiceImpl.LIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iMLCommonServiceLIZ, "getService(...)");
        LIZ = iMLCommonServiceLIZ;
    }
}
