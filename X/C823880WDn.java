package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemepaas_adapt.douyin.FindFriendsFlavorServiceImpl;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.IFindFriendsFlavorService;

/* renamed from: X.0WDn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C823880WDn implements IFindFriendsFlavorService {
    public static final C823880WDn LIZIZ = new C823880WDn();
    public final /* synthetic */ IFindFriendsFlavorService LIZ;

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IFindFriendsFlavorService
    public final boolean backBtnForceBack() {
        return this.LIZ.backBtnForceBack();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IFindFriendsFlavorService
    public final boolean tvSearchActionToCancel() {
        return this.LIZ.tvSearchActionToCancel();
    }

    public C823880WDn() {
        IFindFriendsFlavorService iFindFriendsFlavorServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFindFriendsFlavorService.class, false);
        if (serviceFromMap != null) {
            iFindFriendsFlavorServiceLIZ = (IFindFriendsFlavorService) serviceFromMap;
        } else {
            iFindFriendsFlavorServiceLIZ = FindFriendsFlavorServiceImpl.LIZ();
        }
        this.LIZ = iFindFriendsFlavorServiceLIZ;
    }
}
