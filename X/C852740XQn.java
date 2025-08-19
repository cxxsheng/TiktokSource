package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.operation.business.ISideBarOfflineService;
import com.ss.android.ugc.aweme.homepage.operation.business.SideBarOfflineBizType;
import com.ss.android.ugc.aweme.homepage.operation.business.lottie.sidebar.HomeSideBarOfflineServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XQn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C852740XQn implements ISideBarOfflineService {
    public static final C852740XQn LIZIZ = new C852740XQn();
    public final /* synthetic */ ISideBarOfflineService LIZ;

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.ISideBarOfflineService
    public final void LIZ(InterfaceC2308308uM listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LIZ(listener);
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.ISideBarOfflineService
    public final void LIZIZ(InterfaceC2308308uM listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LIZIZ(listener);
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.ISideBarOfflineService
    public final boolean LIZJ(String bizId, SideBarOfflineBizType bizType) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        return this.LIZ.LIZJ(bizId, bizType);
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.ISideBarOfflineService
    public final boolean isEnable() {
        return this.LIZ.isEnable();
    }

    public C852740XQn() {
        ISideBarOfflineService iSideBarOfflineServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISideBarOfflineService.class, false);
        if (serviceFromMap != null) {
            iSideBarOfflineServiceLIZLLL = (ISideBarOfflineService) serviceFromMap;
        } else {
            iSideBarOfflineServiceLIZLLL = HomeSideBarOfflineServiceImpl.LIZLLL();
        }
        this.LIZ = iSideBarOfflineServiceLIZLLL;
    }
}
