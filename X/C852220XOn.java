package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.pad_api.business.homepage.slideBar.IPadBusinessSlideBarService;
import com.ss.android.ugc.aweme.pad_impl.sidebar.PadBusinessSlideBarServiceImpl;

/* renamed from: X.0XOn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C852220XOn implements IPadBusinessSlideBarService {
    public static final C852220XOn LIZIZ = new C852220XOn();
    public final /* synthetic */ IPadBusinessSlideBarService LIZ;

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.slideBar.IPadBusinessSlideBarService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.slideBar.IPadBusinessSlideBarService
    public final Class<?> LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.slideBar.IPadBusinessSlideBarService
    public final int LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.slideBar.IPadBusinessSlideBarService
    public final Class<?> LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.slideBar.IPadBusinessSlideBarService
    public final Class<?> LJ() {
        return this.LIZ.LJ();
    }

    public C852220XOn() {
        IPadBusinessSlideBarService iPadBusinessSlideBarServiceLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadBusinessSlideBarService.class, false);
        if (serviceFromMap != null) {
            iPadBusinessSlideBarServiceLJFF = (IPadBusinessSlideBarService) serviceFromMap;
        } else {
            iPadBusinessSlideBarServiceLJFF = PadBusinessSlideBarServiceImpl.LJFF();
        }
        this.LIZ = iPadBusinessSlideBarServiceLJFF;
    }
}
