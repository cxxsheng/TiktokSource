package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.goldbooster_api.HomeEntranceMobServiceDummy;
import com.ss.android.ugc.aweme.goldbooster_api.IHomeEntranceMobService;
import com.ss.android.ugc.aweme.homepage_lite.HomePageDLiteTabServiceDummy;
import com.ss.android.ugc.aweme.homepage_lite.HomePageOptServiceDummy;
import com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService;
import com.ss.android.ugc.aweme.homepage_lite.IHomePageOptService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fle, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1144030fle {
    public static final IHomePageDLiteTabService LIZ;
    public static final IHomeEntranceMobService LIZIZ;
    public static final IHomePageOptService LIZJ;

    static {
        IHomePageOptService iHomePageOptServiceLIZ;
        IHomePageDLiteTabService iHomePageDLiteTabServiceLIZ = HomePageDLiteTabServiceDummy.LIZ();
        Intrinsics.checkNotNullExpressionValue(iHomePageDLiteTabServiceLIZ, "getService(...)");
        LIZ = iHomePageDLiteTabServiceLIZ;
        IHomeEntranceMobService iHomeEntranceMobServiceLIZ = HomeEntranceMobServiceDummy.LIZ();
        Intrinsics.checkNotNullExpressionValue(iHomeEntranceMobServiceLIZ, "getService(...)");
        LIZIZ = iHomeEntranceMobServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomePageOptService.class, false);
        if (serviceFromMap != null) {
            iHomePageOptServiceLIZ = (IHomePageOptService) serviceFromMap;
        } else {
            iHomePageOptServiceLIZ = HomePageOptServiceDummy.LIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iHomePageOptServiceLIZ, "getService(...)");
        LIZJ = iHomePageOptServiceLIZ;
    }
}
