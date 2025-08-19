package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterGeneralServiceImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterGeneralService;
import kotlin.jvm.functions.Function4;

/* renamed from: X.0fdL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1138880fdL implements IGoldBoosterGeneralService {
    public static final C1138880fdL LIZIZ = new C1138880fdL();
    public final /* synthetic */ IGoldBoosterGeneralService LIZ;

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterGeneralService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterGeneralService
    public final void LIZIZ(boolean z, Function4 function4) {
        this.LIZ.LIZIZ(z, function4);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterGeneralService
    public final void tryInit() {
        this.LIZ.tryInit();
    }

    public C1138880fdL() {
        IGoldBoosterGeneralService iGoldBoosterGeneralServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGoldBoosterGeneralService.class, false);
        if (serviceFromMap != null) {
            iGoldBoosterGeneralServiceLIZJ = (IGoldBoosterGeneralService) serviceFromMap;
        } else {
            iGoldBoosterGeneralServiceLIZJ = GoldBoosterGeneralServiceImpl.LIZJ();
        }
        this.LIZ = iGoldBoosterGeneralServiceLIZJ;
    }
}
