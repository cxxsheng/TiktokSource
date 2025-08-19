package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.utils.gecko.GeckoFlavorServiceImpl;
import com.ss.android.ugc.aweme.utils.gecko.GeckoOnDemandExperiment;
import com.ss.android.ugc.aweme.utils.gecko.IGeckoFlavorService;

/* renamed from: X.18Tw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21333318Tw implements IGeckoFlavorService {
    public static final C21333318Tw LIZIZ = new C21333318Tw();
    public final /* synthetic */ IGeckoFlavorService LIZ;

    @Override // com.ss.android.ugc.aweme.utils.gecko.IGeckoFlavorService
    public final GeckoOnDemandExperiment.GeckoOnDemandExperimentsType getType() {
        return this.LIZ.getType();
    }

    public C21333318Tw() {
        IGeckoFlavorService iGeckoFlavorServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGeckoFlavorService.class, false);
        if (serviceFromMap != null) {
            iGeckoFlavorServiceLIZ = (IGeckoFlavorService) serviceFromMap;
        } else {
            iGeckoFlavorServiceLIZ = GeckoFlavorServiceImpl.LIZ();
        }
        this.LIZ = iGeckoFlavorServiceLIZ;
    }
}
