package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.alien_card.FeedAlienCardServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.IFeedAlienCardService;

/* renamed from: X.1DgS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2266331DgS implements IFeedAlienCardService {
    public static final C2266331DgS LIZIZ = new C2266331DgS();
    public final /* synthetic */ IFeedAlienCardService LIZ;

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedAlienCardService
    public final Long LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedAlienCardService
    public final boolean LIZIZ(Aweme aweme) {
        return this.LIZ.LIZIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedAlienCardService
    public final String LIZJ(Aweme aweme) {
        return this.LIZ.LIZJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedAlienCardService
    public final Long LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedAlienCardService
    public final boolean LJ(Aweme aweme) {
        return this.LIZ.LJ(aweme);
    }

    public C2266331DgS() {
        IFeedAlienCardService iFeedAlienCardServiceLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedAlienCardService.class, false);
        if (serviceFromMap != null) {
            iFeedAlienCardServiceLJFF = (IFeedAlienCardService) serviceFromMap;
        } else {
            iFeedAlienCardServiceLJFF = FeedAlienCardServiceImpl.LJFF();
        }
        this.LIZ = iFeedAlienCardServiceLJFF;
    }
}
