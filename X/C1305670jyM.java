package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.teen.api.quality.ITeenLaunchReportService;
import com.ss.android.ugc.aweme.teen.quality.TeenLaunchReportServiceImpl;

/* renamed from: X.0jyM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305670jyM implements ITeenLaunchReportService {
    public static final C1305670jyM LIZIZ = new C1305670jyM();
    public final /* synthetic */ ITeenLaunchReportService LIZ;

    @Override // com.ss.android.ugc.aweme.teen.api.quality.ITeenLaunchReportService
    public final long LIZ() {
        return this.LIZ.LIZ();
    }

    public C1305670jyM() {
        ITeenLaunchReportService iTeenLaunchReportServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITeenLaunchReportService.class, false);
        if (serviceFromMap != null) {
            iTeenLaunchReportServiceLIZIZ = (ITeenLaunchReportService) serviceFromMap;
        } else {
            iTeenLaunchReportServiceLIZIZ = TeenLaunchReportServiceImpl.LIZIZ();
        }
        this.LIZ = iTeenLaunchReportServiceLIZIZ;
    }
}
