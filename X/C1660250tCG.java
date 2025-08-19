package X;

import com.bytedance.ies.ugc.aweme.horizon.log.CommonHorizonLogInitServiceImpl;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonLogInitService;

/* renamed from: X.0tCG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1660250tCG implements ICommonHorizonLogInitService {
    public static final C1660250tCG LIZIZ = new C1660250tCG();
    public final /* synthetic */ ICommonHorizonLogInitService LIZ;

    @Override // com.ss.android.ugc.aweme.horizon.api.ICommonHorizonLogInitService
    public final void init() {
        this.LIZ.init();
    }

    public C1660250tCG() {
        ICommonHorizonLogInitService iCommonHorizonLogInitServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommonHorizonLogInitService.class, false);
        if (serviceFromMap != null) {
            iCommonHorizonLogInitServiceLIZ = (ICommonHorizonLogInitService) serviceFromMap;
        } else {
            iCommonHorizonLogInitServiceLIZ = CommonHorizonLogInitServiceImpl.LIZ();
        }
        this.LIZ = iCommonHorizonLogInitServiceLIZ;
    }
}
