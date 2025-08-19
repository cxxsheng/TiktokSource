package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.groot.legacy.GrootFeedService;
import com.ss.android.ugc.aweme.groot.service.IGrootFeedService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tTo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1671130tTo {
    public static final /* synthetic */ C1671130tTo LIZ = new C1671130tTo();
    public static final IGrootFeedService LIZIZ;

    static {
        IGrootFeedService iGrootFeedServiceLJII;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGrootFeedService.class, false);
        if (serviceFromMap != null) {
            iGrootFeedServiceLJII = (IGrootFeedService) serviceFromMap;
        } else {
            iGrootFeedServiceLJII = GrootFeedService.LJII();
        }
        Intrinsics.checkNotNullExpressionValue(iGrootFeedServiceLJII, "getService(...)");
        LIZIZ = iGrootFeedServiceLJII;
    }
}
