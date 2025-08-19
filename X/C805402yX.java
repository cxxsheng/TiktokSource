package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ShareVideoAnalyticsServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.service.IShareVideoAnalyticsService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02yX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C805402yX implements IShareVideoAnalyticsService {
    public static final C805402yX LIZIZ = new C805402yX();
    public final /* synthetic */ IShareVideoAnalyticsService LIZ;

    @Override // com.ss.android.ugc.aweme.share.service.IShareVideoAnalyticsService
    public final boolean LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.LIZ(aweme);
    }

    public C805402yX() {
        IShareVideoAnalyticsService iShareVideoAnalyticsServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IShareVideoAnalyticsService.class, false);
        if (serviceFromMap != null) {
            iShareVideoAnalyticsServiceLIZIZ = (IShareVideoAnalyticsService) serviceFromMap;
        } else {
            iShareVideoAnalyticsServiceLIZIZ = ShareVideoAnalyticsServiceImpl.LIZIZ();
        }
        this.LIZ = iShareVideoAnalyticsServiceLIZIZ;
    }
}
