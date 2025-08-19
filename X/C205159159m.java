package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.socialnotice.paas_adapt.douyin.NoticeStructFlavorServiceImpl;
import com.ss.android.ugc.aweme.socialnotice.paas_adapt.service.INoticeStructFlavorService;

/* renamed from: X.159m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205159159m implements INoticeStructFlavorService {
    public static final C205159159m LIZIZ = new C205159159m();
    public final /* synthetic */ INoticeStructFlavorService LIZ;

    @Override // com.ss.android.ugc.aweme.socialnotice.paas_adapt.service.INoticeStructFlavorService
    public final boolean is2EntranceByUser(boolean z) {
        return this.LIZ.is2EntranceByUser(false);
    }

    public C205159159m() {
        INoticeStructFlavorService iNoticeStructFlavorServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INoticeStructFlavorService.class, false);
        if (serviceFromMap != null) {
            iNoticeStructFlavorServiceLIZ = (INoticeStructFlavorService) serviceFromMap;
        } else {
            iNoticeStructFlavorServiceLIZ = NoticeStructFlavorServiceImpl.LIZ();
        }
        this.LIZ = iNoticeStructFlavorServiceLIZ;
    }
}
