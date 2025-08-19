package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.edit.HomepageTabEditServiceImpl;
import com.ss.android.ugc.aweme.homepage.edit.IHomepageTabEditService;
import kotlin.Pair;

/* renamed from: X.1BP6, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BP6 implements IHomepageTabEditService {
    public static final C1BP6 LIZIZ = new C1BP6();
    public final /* synthetic */ IHomepageTabEditService LIZ;

    @Override // com.ss.android.ugc.aweme.homepage.edit.IHomepageTabEditService
    public final void LIZ() {
        this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.edit.IHomepageTabEditService
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.edit.IHomepageTabEditService
    public final boolean LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.edit.IHomepageTabEditService
    public final Pair<Integer, String> LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.homepage.edit.IHomepageTabEditService
    public final void LJ() {
        this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.edit.IHomepageTabEditService
    public final boolean LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.homepage.edit.IHomepageTabEditService
    public final boolean LJI() {
        return this.LIZ.LJI();
    }

    public C1BP6() {
        IHomepageTabEditService iHomepageTabEditServiceLJII;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomepageTabEditService.class, false);
        if (serviceFromMap != null) {
            iHomepageTabEditServiceLJII = (IHomepageTabEditService) serviceFromMap;
        } else {
            iHomepageTabEditServiceLJII = HomepageTabEditServiceImpl.LJII();
        }
        this.LIZ = iHomepageTabEditServiceLJII;
    }
}
