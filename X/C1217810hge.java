package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.FeedSearchBarConfigServiceImpl;
import com.ss.android.ugc.aweme.search.IFeedSearchBarConfigService;

/* renamed from: X.0hge, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217810hge implements IFeedSearchBarConfigService {
    public static final C1217810hge LIZIZ = new C1217810hge();
    public final /* synthetic */ IFeedSearchBarConfigService LIZ;

    @Override // com.ss.android.ugc.aweme.search.IFeedSearchBarConfigService
    public final String LIZ() {
        return this.LIZ.LIZ();
    }

    public C1217810hge() {
        IFeedSearchBarConfigService iFeedSearchBarConfigServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedSearchBarConfigService.class, false);
        if (serviceFromMap != null) {
            iFeedSearchBarConfigServiceLIZIZ = (IFeedSearchBarConfigService) serviceFromMap;
        } else {
            iFeedSearchBarConfigServiceLIZIZ = FeedSearchBarConfigServiceImpl.LIZIZ();
        }
        this.LIZ = iFeedSearchBarConfigServiceLIZIZ;
    }
}
