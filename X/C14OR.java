package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.c2feed.api.FeedC2RecommendEntryServiceImpl;
import com.ss.android.ugc.aweme.feed.c2service.IFeedC2RecommendEntryService;

/* renamed from: X.14OR, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14OR implements IFeedC2RecommendEntryService {
    public static final C14OR LIZIZ = new C14OR();
    public final /* synthetic */ IFeedC2RecommendEntryService LIZ;

    @Override // com.ss.android.ugc.aweme.feed.c2service.IFeedC2RecommendEntryService
    public final void LIZ(boolean z) {
        this.LIZ.LIZ(z);
    }

    @Override // com.ss.android.ugc.aweme.feed.c2service.IFeedC2RecommendEntryService
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    public C14OR() {
        IFeedC2RecommendEntryService iFeedC2RecommendEntryServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedC2RecommendEntryService.class, false);
        if (serviceFromMap != null) {
            iFeedC2RecommendEntryServiceLIZJ = (IFeedC2RecommendEntryService) serviceFromMap;
        } else {
            iFeedC2RecommendEntryServiceLIZJ = FeedC2RecommendEntryServiceImpl.LIZJ();
        }
        this.LIZ = iFeedC2RecommendEntryServiceLIZJ;
    }
}
