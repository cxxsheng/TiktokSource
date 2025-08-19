package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.pad_api.experiment.IPadSideBarLoginService;
import com.ss.android.ugc.aweme.pad_impl.sidebar.experiment.PadSideBarLoginServiceImpl;

/* renamed from: X.0huI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1226270huI implements IPadSideBarLoginService {
    public static final C1226270huI LIZIZ = new C1226270huI();
    public final /* synthetic */ IPadSideBarLoginService LIZ;

    @Override // com.ss.android.ugc.aweme.pad_api.experiment.IPadSideBarLoginService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.experiment.IPadSideBarLoginService
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.experiment.IPadSideBarLoginService
    public final void LIZJ() {
        this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.experiment.IPadSideBarLoginService
    public final void LIZLLL() {
        this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.experiment.IPadSideBarLoginService
    public final boolean LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.experiment.IPadSideBarLoginService
    public final void LJI() {
        this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.experiment.IPadSideBarLoginService
    public final Integer getStyle() {
        return this.LIZ.getStyle();
    }

    public C1226270huI() {
        IPadSideBarLoginService iPadSideBarLoginServiceLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadSideBarLoginService.class, false);
        if (serviceFromMap != null) {
            iPadSideBarLoginServiceLJFF = (IPadSideBarLoginService) serviceFromMap;
        } else {
            iPadSideBarLoginServiceLJFF = PadSideBarLoginServiceImpl.LJFF();
        }
        this.LIZ = iPadSideBarLoginServiceLJFF;
    }
}
