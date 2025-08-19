package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.service.HomeGuideDataStoreServiceImpl;
import com.ss.android.ugc.aweme.service.IHomeGuideDataStoreService;

/* renamed from: X.14LF, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14LF implements IHomeGuideDataStoreService {
    public static final C14LF LIZIZ = new C14LF();
    public final /* synthetic */ IHomeGuideDataStoreService LIZ;

    @Override // com.ss.android.ugc.aweme.service.IHomeGuideDataStoreService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeGuideDataStoreService
    public final int LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeGuideDataStoreService
    public final void LIZJ() {
        this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeGuideDataStoreService
    public final void LIZLLL() {
        this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeGuideDataStoreService
    public final void LJ() {
        this.LIZ.LJ();
    }

    public C14LF() {
        IHomeGuideDataStoreService iHomeGuideDataStoreServiceLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomeGuideDataStoreService.class, false);
        if (serviceFromMap != null) {
            iHomeGuideDataStoreServiceLJFF = (IHomeGuideDataStoreService) serviceFromMap;
        } else {
            iHomeGuideDataStoreServiceLJFF = HomeGuideDataStoreServiceImpl.LJFF();
        }
        this.LIZ = iHomeGuideDataStoreServiceLJFF;
    }
}
