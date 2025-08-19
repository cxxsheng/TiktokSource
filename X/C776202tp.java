package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemepaas_adapt.douyin.DouyinAdsCommandsServiceImpl;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.IDouyinAdsCommandsService;
import java.util.List;

/* renamed from: X.02tp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C776202tp implements IDouyinAdsCommandsService {
    public static final C776202tp LIZIZ = new C776202tp();
    public final /* synthetic */ IDouyinAdsCommandsService LIZ;

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IDouyinAdsCommandsService
    public final List<AbstractC1270940j4L> getCommandList() {
        return this.LIZ.getCommandList();
    }

    public C776202tp() {
        IDouyinAdsCommandsService iDouyinAdsCommandsServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDouyinAdsCommandsService.class, false);
        if (serviceFromMap != null) {
            iDouyinAdsCommandsServiceLIZ = (IDouyinAdsCommandsService) serviceFromMap;
        } else {
            iDouyinAdsCommandsServiceLIZ = DouyinAdsCommandsServiceImpl.LIZ();
        }
        this.LIZ = iDouyinAdsCommandsServiceLIZ;
    }
}
