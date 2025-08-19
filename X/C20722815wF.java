package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.IConsumerPermissionService;
import com.ss.android.ugc.aweme.spi.ConsumerPermissionServiceImp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15wF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20722815wF implements IConsumerPermissionService {
    public static final C20722815wF LIZIZ = new C20722815wF();
    public final /* synthetic */ IConsumerPermissionService LIZ;

    @Override // com.ss.android.ugc.aweme.privacy.service.IConsumerPermissionService
    public final boolean LIZ(C1093390eRy longPressPanelCheckParams) {
        Intrinsics.checkNotNullParameter(longPressPanelCheckParams, "longPressPanelCheckParams");
        return this.LIZ.LIZ(longPressPanelCheckParams);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IConsumerPermissionService
    public final void LIZIZ(Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ.LIZIZ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IConsumerPermissionService
    public final boolean LIZJ(C20690415r1 challengeCheckParams) {
        Intrinsics.checkNotNullParameter(challengeCheckParams, "challengeCheckParams");
        return this.LIZ.LIZJ(challengeCheckParams);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IConsumerPermissionService
    public final boolean LIZLLL(C20690315r0 thirdShareCheckParams) {
        Intrinsics.checkNotNullParameter(thirdShareCheckParams, "thirdShareCheckParams");
        return this.LIZ.LIZLLL(thirdShareCheckParams);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IConsumerPermissionService
    public final C20723115wI LJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.LJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IConsumerPermissionService
    public final boolean LJFF(C20690415r1 checkParams) {
        Intrinsics.checkNotNullParameter(checkParams, "checkParams");
        return this.LIZ.LJFF(checkParams);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IConsumerPermissionService
    public final boolean LJI(C1088590eKE sharePanelCheckParams) {
        Intrinsics.checkNotNullParameter(sharePanelCheckParams, "sharePanelCheckParams");
        return this.LIZ.LJI(sharePanelCheckParams);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IConsumerPermissionService
    public final C20723115wI LJII(C1088590eKE sharePanelCheckParams) {
        Intrinsics.checkNotNullParameter(sharePanelCheckParams, "sharePanelCheckParams");
        return this.LIZ.LJII(sharePanelCheckParams);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IConsumerPermissionService
    public final boolean LJIIIIZZ(C1093390eRy longPressPanelCheckParams) {
        Intrinsics.checkNotNullParameter(longPressPanelCheckParams, "longPressPanelCheckParams");
        return this.LIZ.LJIIIIZZ(longPressPanelCheckParams);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IConsumerPermissionService
    public final void LJIIIZ(Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ.LJIIIZ(aweme, str);
    }

    public C20722815wF() {
        IConsumerPermissionService iConsumerPermissionServiceLJIIJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IConsumerPermissionService.class, false);
        if (serviceFromMap != null) {
            iConsumerPermissionServiceLJIIJ = (IConsumerPermissionService) serviceFromMap;
        } else {
            iConsumerPermissionServiceLJIIJ = ConsumerPermissionServiceImp.LJIIJ();
        }
        this.LIZ = iConsumerPermissionServiceLJIIJ;
    }
}
