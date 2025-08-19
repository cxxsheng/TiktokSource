package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.promotion.api.spi.ISocialPromotionTaskService;
import com.ss.android.ugc.aweme.promotion.impl.SocialPromotionService;

/* renamed from: X.035T, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C035T implements ISocialPromotionTaskService {
    public static final C035T LIZIZ = new C035T();
    public final /* synthetic */ ISocialPromotionTaskService LIZ;

    @Override // com.ss.android.ugc.aweme.promotion.api.spi.ISocialPromotionTaskService
    public final void LIZ(C634002Sp c634002Sp) {
        this.LIZ.LIZ(c634002Sp);
    }

    @Override // com.ss.android.ugc.aweme.promotion.api.spi.ISocialPromotionTaskService
    public final void LIZIZ() {
        this.LIZ.LIZIZ();
    }

    public C035T() {
        ISocialPromotionTaskService iSocialPromotionTaskServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISocialPromotionTaskService.class, false);
        if (serviceFromMap != null) {
            iSocialPromotionTaskServiceLIZJ = (ISocialPromotionTaskService) serviceFromMap;
        } else {
            iSocialPromotionTaskServiceLIZJ = SocialPromotionService.LIZJ();
        }
        this.LIZ = iSocialPromotionTaskServiceLIZJ;
    }
}
