package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.privacy.service.IPrivacyMapRevealService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.spi.PrivacyMapRevealServiceImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.114F, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C114F implements IPrivacyMapRevealService {
    public static final C114F LIZIZ = new C114F();
    public final /* synthetic */ IPrivacyMapRevealService LIZ;

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyMapRevealService
    public final void LIZ(List<User> list, C1758310vkQ privacyMonitorParams) {
        Intrinsics.checkNotNullParameter(privacyMonitorParams, "privacyMonitorParams");
        this.LIZ.LIZ(list, privacyMonitorParams);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyMapRevealService
    public final void LIZIZ(List<User> list, C1758310vkQ privacyMonitorParams) {
        Intrinsics.checkNotNullParameter(privacyMonitorParams, "privacyMonitorParams");
        this.LIZ.LIZIZ(list, privacyMonitorParams);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyMapRevealService
    public final boolean LIZJ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        return this.LIZ.LIZJ(reason);
    }

    public C114F() {
        IPrivacyMapRevealService iPrivacyMapRevealServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPrivacyMapRevealService.class, false);
        if (serviceFromMap != null) {
            iPrivacyMapRevealServiceLIZLLL = (IPrivacyMapRevealService) serviceFromMap;
        } else {
            iPrivacyMapRevealServiceLIZLLL = PrivacyMapRevealServiceImpl.LIZLLL();
        }
        this.LIZ = iPrivacyMapRevealServiceLIZLLL;
    }
}
