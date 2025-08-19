package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.payment.api.IADChargeReqIdMapService;
import com.ss.android.ugc.aweme.payment.service.ADChargeReqIdMapService;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Yp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C649602Yp implements IADChargeReqIdMapService {
    public static final C649602Yp LIZIZ = new C649602Yp();
    public final /* synthetic */ IADChargeReqIdMapService LIZ;

    @Override // com.ss.android.ugc.aweme.payment.api.IADChargeReqIdMapService
    public final void LIZ(String seriesId, String reqId, Set<Integer> unlockedEpisodes) {
        Intrinsics.checkNotNullParameter(seriesId, "seriesId");
        Intrinsics.checkNotNullParameter(reqId, "reqId");
        Intrinsics.checkNotNullParameter(unlockedEpisodes, "unlockedEpisodes");
        this.LIZ.LIZ(seriesId, reqId, unlockedEpisodes);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IADChargeReqIdMapService
    public final String LIZIZ(int i, String seriesId) {
        Intrinsics.checkNotNullParameter(seriesId, "seriesId");
        return this.LIZ.LIZIZ(i, seriesId);
    }

    public C649602Yp() {
        IADChargeReqIdMapService iADChargeReqIdMapServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IADChargeReqIdMapService.class, false);
        if (serviceFromMap != null) {
            iADChargeReqIdMapServiceLIZJ = (IADChargeReqIdMapService) serviceFromMap;
        } else {
            iADChargeReqIdMapServiceLIZJ = ADChargeReqIdMapService.LIZJ();
        }
        this.LIZ = iADChargeReqIdMapServiceLIZJ == null ? new IADChargeReqIdMapService() { // from class: X.02Yo
            @Override // com.ss.android.ugc.aweme.payment.api.IADChargeReqIdMapService
            public final void LIZ(String seriesId, String reqId, Set<Integer> unlockedEpisodes) {
                Intrinsics.checkNotNullParameter(seriesId, "seriesId");
                Intrinsics.checkNotNullParameter(reqId, "reqId");
                Intrinsics.checkNotNullParameter(unlockedEpisodes, "unlockedEpisodes");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IADChargeReqIdMapService
            public final String LIZIZ(int i, String seriesId) {
                Intrinsics.checkNotNullParameter(seriesId, "seriesId");
                return "";
            }
        } : iADChargeReqIdMapServiceLIZJ;
    }
}
