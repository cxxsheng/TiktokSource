package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ml.api.ISmartFeedPreloadService;
import com.ss.android.ugc.aweme.ml.impl.feed.SmartFeedPreloadServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tTs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1671170tTs {
    public static final ISmartFeedPreloadService LIZ;

    static {
        ISmartFeedPreloadService iSmartFeedPreloadServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISmartFeedPreloadService.class, false);
        if (serviceFromMap != null) {
            iSmartFeedPreloadServiceLIZ = (ISmartFeedPreloadService) serviceFromMap;
        } else {
            iSmartFeedPreloadServiceLIZ = SmartFeedPreloadServiceImpl.LIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iSmartFeedPreloadServiceLIZ, "getService(...)");
        LIZ = iSmartFeedPreloadServiceLIZ;
    }
}
