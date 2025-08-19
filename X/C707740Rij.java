package X;

import android.app.Activity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.closefriends.service.FamiliarNowTabPublishLandingServiceImpl;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarNowTabPublishLandingService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rij, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C707740Rij implements IFamiliarNowTabPublishLandingService {
    public static final C707740Rij LIZIZ = new C707740Rij();
    public final /* synthetic */ IFamiliarNowTabPublishLandingService LIZ;

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarNowTabPublishLandingService
    public final void LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.LIZ(activity);
    }

    public C707740Rij() {
        IFamiliarNowTabPublishLandingService iFamiliarNowTabPublishLandingServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFamiliarNowTabPublishLandingService.class, false);
        if (serviceFromMap != null) {
            iFamiliarNowTabPublishLandingServiceLIZIZ = (IFamiliarNowTabPublishLandingService) serviceFromMap;
        } else {
            iFamiliarNowTabPublishLandingServiceLIZIZ = FamiliarNowTabPublishLandingServiceImpl.LIZIZ();
        }
        this.LIZ = iFamiliarNowTabPublishLandingServiceLIZIZ;
    }
}
