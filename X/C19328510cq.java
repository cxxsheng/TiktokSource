package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.recommend.users.IRecommendUsersDependentServiceImpl;
import com.ss.android.ugc.aweme.recuserdialog.IRecommendUsersDependentService;

/* renamed from: X.10cq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19328510cq implements IRecommendUsersDependentService {
    public static final C19328510cq LIZIZ = new C19328510cq();
    public final /* synthetic */ IRecommendUsersDependentService LIZ;

    @Override // com.ss.android.ugc.aweme.recuserdialog.IRecommendUsersDependentService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    public C19328510cq() {
        IRecommendUsersDependentService iRecommendUsersDependentServiceImpl;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRecommendUsersDependentService.class, false);
        if (serviceFromMap != null) {
            iRecommendUsersDependentServiceImpl = (IRecommendUsersDependentService) serviceFromMap;
        } else {
            iRecommendUsersDependentServiceImpl = new IRecommendUsersDependentServiceImpl();
        }
        this.LIZ = iRecommendUsersDependentServiceImpl;
    }
}
