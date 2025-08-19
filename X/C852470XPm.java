package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.sidebar.diff.IHomeSideBarDiffService;
import com.ss.android.ugc.aweme.sidebar.service.HomeSideBarDiffServiceImpl;

/* renamed from: X.0XPm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C852470XPm implements IHomeSideBarDiffService {
    public static final C852470XPm LIZIZ = new C852470XPm();
    public final /* synthetic */ IHomeSideBarDiffService LIZ;

    @Override // com.ss.android.ugc.aweme.sidebar.diff.IHomeSideBarDiffService
    public final String LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.diff.IHomeSideBarDiffService
    public final C0XPC LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.diff.IHomeSideBarDiffService
    public final C0XPC LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.diff.IHomeSideBarDiffService
    public final boolean enableLeftSideBar() {
        return this.LIZ.enableLeftSideBar();
    }

    public C852470XPm() {
        IHomeSideBarDiffService iHomeSideBarDiffServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomeSideBarDiffService.class, false);
        if (serviceFromMap != null) {
            iHomeSideBarDiffServiceLIZLLL = (IHomeSideBarDiffService) serviceFromMap;
        } else {
            iHomeSideBarDiffServiceLIZLLL = HomeSideBarDiffServiceImpl.LIZLLL();
        }
        this.LIZ = iHomeSideBarDiffServiceLIZLLL;
    }
}
