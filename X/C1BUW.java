package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.api.IHomepageMonitorService;
import com.ss.android.ugc.aweme.homepage.monitor.HomepageMonitorServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BUW, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BUW implements IHomepageMonitorService {
    public static final C1BUW LIZIZ = new C1BUW();
    public final /* synthetic */ IHomepageMonitorService LIZ;

    @Override // com.ss.android.ugc.aweme.api.IHomepageMonitorService
    public final void LIZ(String tabName, String scene, String str) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ.LIZ(tabName, scene, str);
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageMonitorService
    public final boolean LIZIZ(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        return this.LIZ.LIZIZ(tabName);
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageMonitorService
    public final void LIZJ(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.LIZ.LIZJ(tabName);
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageMonitorService
    public final void LIZLLL(String target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ.LIZLLL(target);
    }

    public C1BUW() {
        IHomepageMonitorService iHomepageMonitorServiceLJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomepageMonitorService.class, false);
        if (serviceFromMap != null) {
            iHomepageMonitorServiceLJ = (IHomepageMonitorService) serviceFromMap;
        } else {
            iHomepageMonitorServiceLJ = HomepageMonitorServiceImpl.LJ();
        }
        this.LIZ = iHomepageMonitorServiceLJ;
    }
}
