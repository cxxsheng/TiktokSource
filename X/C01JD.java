package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemepaas_adapt.douyin.AppLogFlavorServiceImplForDouyin;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLogFlavorService;

/* renamed from: X.01JD, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01JD implements IAppLogFlavorService {
    public static final C01JD LIZIZ = new C01JD();
    public final /* synthetic */ IAppLogFlavorService LIZ;

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLogFlavorService
    public final boolean localTestReportAppLogFunCaller() {
        return this.LIZ.localTestReportAppLogFunCaller();
    }

    public C01JD() {
        IAppLogFlavorService iAppLogFlavorServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAppLogFlavorService.class, false);
        if (serviceFromMap != null) {
            iAppLogFlavorServiceLIZ = (IAppLogFlavorService) serviceFromMap;
        } else {
            iAppLogFlavorServiceLIZ = AppLogFlavorServiceImplForDouyin.LIZ();
        }
        this.LIZ = iAppLogFlavorServiceLIZ;
    }
}
