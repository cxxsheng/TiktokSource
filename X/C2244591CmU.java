package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.closefriends.awemepaas_adapt.douyin.MomentFlavorServiceImpl;
import com.ss.android.ugc.aweme.closefriends.awemepaas_adapt.service.IMomentFlavorService;

/* renamed from: X.1CmU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2244591CmU implements IMomentFlavorService {
    public static final C2244591CmU LIZIZ = new C2244591CmU();
    public final /* synthetic */ IMomentFlavorService LIZ;

    @Override // com.ss.android.ugc.aweme.closefriends.awemepaas_adapt.service.IMomentFlavorService
    public final boolean momentPullTitleWidgetCanClick() {
        return this.LIZ.momentPullTitleWidgetCanClick();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.awemepaas_adapt.service.IMomentFlavorService
    public final String momentPullTitleWidgetText() {
        return this.LIZ.momentPullTitleWidgetText();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.awemepaas_adapt.service.IMomentFlavorService
    public final Boolean notShowMomentIcon() {
        return this.LIZ.notShowMomentIcon();
    }

    public C2244591CmU() {
        IMomentFlavorService iMomentFlavorServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMomentFlavorService.class, false);
        if (serviceFromMap != null) {
            iMomentFlavorServiceLIZ = (IMomentFlavorService) serviceFromMap;
        } else {
            iMomentFlavorServiceLIZ = MomentFlavorServiceImpl.LIZ();
        }
        this.LIZ = iMomentFlavorServiceLIZ;
    }
}
