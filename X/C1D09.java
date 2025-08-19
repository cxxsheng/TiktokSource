package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.familiar.tab.ISocialProfileTabService;
import com.ss.android.ugc.aweme.tab.SocialProfileTabServiceImp;

/* renamed from: X.1D09, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D09 implements ISocialProfileTabService {
    public static final C1D09 LIZIZ = new C1D09();
    public final /* synthetic */ ISocialProfileTabService LIZ;

    @Override // com.ss.android.ugc.aweme.familiar.tab.ISocialProfileTabService
    public final C10VN LIZ() {
        return this.LIZ.LIZ();
    }

    public C1D09() {
        ISocialProfileTabService iSocialProfileTabServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISocialProfileTabService.class, false);
        if (serviceFromMap != null) {
            iSocialProfileTabServiceLIZIZ = (ISocialProfileTabService) serviceFromMap;
        } else {
            iSocialProfileTabServiceLIZIZ = SocialProfileTabServiceImp.LIZIZ();
        }
        this.LIZ = iSocialProfileTabServiceLIZIZ;
    }
}
