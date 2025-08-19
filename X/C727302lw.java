package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.awemepaas_adapt.douyin.CCommonFlavorServiceDefaultImpl;
import com.ss.android.ugc.aweme.commercialize.awemepaas_adapt.service.ICCommonFlavorService;

/* renamed from: X.02lw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C727302lw implements ICCommonFlavorService {
    public static final C727302lw LIZIZ = new C727302lw();
    public final /* synthetic */ ICCommonFlavorService LIZ;

    @Override // com.ss.android.ugc.aweme.commercialize.awemepaas_adapt.service.ICCommonFlavorService
    public final Boolean showDouEntryIfNeed() {
        return this.LIZ.showDouEntryIfNeed();
    }

    public C727302lw() {
        ICCommonFlavorService iCCommonFlavorServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICCommonFlavorService.class, false);
        if (serviceFromMap != null) {
            iCCommonFlavorServiceLIZ = (ICCommonFlavorService) serviceFromMap;
        } else {
            iCCommonFlavorServiceLIZ = CCommonFlavorServiceDefaultImpl.LIZ();
        }
        this.LIZ = iCCommonFlavorServiceLIZ;
    }
}
