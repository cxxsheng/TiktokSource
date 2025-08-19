package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.socialnotice.awemepaas_adapt.douyin.SocialNoticeFlavorServiceImpl;
import com.ss.android.ugc.aweme.socialnotice.awemepaas_adapt.service.ISocialNoticeFlavorService;

/* renamed from: X.158z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205146158z implements ISocialNoticeFlavorService {
    public static final C205146158z LIZIZ = new C205146158z();
    public final /* synthetic */ ISocialNoticeFlavorService LIZ;

    @Override // com.ss.android.ugc.aweme.socialnotice.awemepaas_adapt.service.ISocialNoticeFlavorService
    public final boolean couldMergeEntranceLocalIn2EntranceStyle() {
        return this.LIZ.couldMergeEntranceLocalIn2EntranceStyle();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.awemepaas_adapt.service.ISocialNoticeFlavorService
    public final boolean shouldHideLeftMessageCountInNoticePage() {
        return this.LIZ.shouldHideLeftMessageCountInNoticePage();
    }

    public C205146158z() {
        ISocialNoticeFlavorService iSocialNoticeFlavorServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISocialNoticeFlavorService.class, false);
        if (serviceFromMap != null) {
            iSocialNoticeFlavorServiceLIZ = (ISocialNoticeFlavorService) serviceFromMap;
        } else {
            iSocialNoticeFlavorServiceLIZ = SocialNoticeFlavorServiceImpl.LIZ();
        }
        this.LIZ = iSocialNoticeFlavorServiceLIZ;
    }
}
