package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.service.HomepageApiBridgeServiceImpl;
import com.ss.android.ugc.aweme.service.IHomepageApiBridgeService;

/* renamed from: X.15Ak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20518315Ak implements IHomepageApiBridgeService {
    public static final C20518315Ak LIZIZ = new C20518315Ak();
    public final /* synthetic */ IHomepageApiBridgeService LIZ;

    @Override // com.ss.android.ugc.aweme.service.IHomepageApiBridgeService
    public final Class<? extends C20517915Ag> LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomepageApiBridgeService
    public final Class<? extends C20517915Ag> LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomepageApiBridgeService
    public final Class<? extends C20517915Ag> LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomepageApiBridgeService
    public final Class<? extends C20517915Ag> LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomepageApiBridgeService
    public final C1BSG LJ() {
        return this.LIZ.LJ();
    }

    public C20518315Ak() {
        IHomepageApiBridgeService iHomepageApiBridgeServiceLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomepageApiBridgeService.class, false);
        if (serviceFromMap != null) {
            iHomepageApiBridgeServiceLJFF = (IHomepageApiBridgeService) serviceFromMap;
        } else {
            iHomepageApiBridgeServiceLJFF = HomepageApiBridgeServiceImpl.LJFF();
        }
        this.LIZ = iHomepageApiBridgeServiceLJFF;
    }
}
