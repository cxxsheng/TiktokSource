package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.operation.business.activity.IHomeTabOfflineService;
import com.ss.android.ugc.aweme.homepage.operation.business.lottie.activity.HomeTabOfflineServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CtP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248881CtP implements IHomeTabOfflineService {
    public static final C2248881CtP LIZIZ = new C2248881CtP();
    public final /* synthetic */ IHomeTabOfflineService LIZ;

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.activity.IHomeTabOfflineService
    public final void LIZ(C2248821CtJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LIZ(listener);
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.activity.IHomeTabOfflineService
    public final boolean LIZIZ(String tabIds) {
        Intrinsics.checkNotNullParameter(tabIds, "tabIds");
        return this.LIZ.LIZIZ(tabIds);
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.activity.IHomeTabOfflineService
    public final void LIZJ(C2248821CtJ listener, boolean z) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LIZJ(listener, z);
    }

    public C2248881CtP() {
        IHomeTabOfflineService iHomeTabOfflineServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomeTabOfflineService.class, false);
        if (serviceFromMap != null) {
            iHomeTabOfflineServiceLIZLLL = (IHomeTabOfflineService) serviceFromMap;
        } else {
            iHomeTabOfflineServiceLIZLLL = HomeTabOfflineServiceImpl.LIZLLL();
        }
        this.LIZ = iHomeTabOfflineServiceLIZLLL;
    }
}
