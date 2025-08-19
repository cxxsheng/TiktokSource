package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ml.api.ISmartFeedLoadMoreService;
import com.ss.android.ugc.aweme.ml.impl.feed.SmartFeedLoadMoreServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.136C, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C136C {
    public static final C136C LIZ = new C136C();
    public static final ISmartFeedLoadMoreService LIZIZ;

    static {
        ISmartFeedLoadMoreService iSmartFeedLoadMoreServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISmartFeedLoadMoreService.class, false);
        if (serviceFromMap != null) {
            iSmartFeedLoadMoreServiceLIZIZ = (ISmartFeedLoadMoreService) serviceFromMap;
        } else {
            iSmartFeedLoadMoreServiceLIZIZ = SmartFeedLoadMoreServiceImpl.LIZIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iSmartFeedLoadMoreServiceLIZIZ, "getService(...)");
        LIZIZ = iSmartFeedLoadMoreServiceLIZIZ;
    }
}
