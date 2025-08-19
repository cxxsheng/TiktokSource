package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.socialrelation.ISocialRelationService;
import com.ss.android.ugc.aweme.socialrelation.SocialRelationServiceImpl;

/* renamed from: X.1DCZ, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DCZ implements ISocialRelationService {
    public static final C1DCZ LIZIZ = new C1DCZ();
    public final /* synthetic */ ISocialRelationService LIZ;

    @Override // com.ss.android.ugc.aweme.socialrelation.ISocialRelationService
    public final InterfaceC19380410lD LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.socialrelation.ISocialRelationService
    public final C10YD LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.socialrelation.ISocialRelationService
    public final C10WR LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.socialrelation.ISocialRelationService
    public final InterfaceC382680Esh LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.socialrelation.ISocialRelationService
    public final C032Q getMobService() {
        return this.LIZ.getMobService();
    }

    public C1DCZ() {
        ISocialRelationService iSocialRelationServiceLJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISocialRelationService.class, false);
        if (serviceFromMap != null) {
            iSocialRelationServiceLJ = (ISocialRelationService) serviceFromMap;
        } else {
            iSocialRelationServiceLJ = SocialRelationServiceImpl.LJ();
        }
        this.LIZ = iSocialRelationServiceLJ;
    }
}
