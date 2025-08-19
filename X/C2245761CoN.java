package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.innerpush.api.handler.IMCBaseInnerPushHandler;
import com.ss.android.ugc.aweme.socialnotice.impl.SocialPushServiceImpl;
import com.ss.android.ugc.aweme.socialnotice.service.ISocialPushService;

/* renamed from: X.1CoN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2245761CoN implements ISocialPushService {
    public static final C2245761CoN LIZIZ = new C2245761CoN();
    public final /* synthetic */ ISocialPushService LIZ;

    @Override // com.ss.android.ugc.aweme.socialnotice.service.ISocialPushService
    public final IMCBaseInnerPushHandler LIZ() {
        return this.LIZ.LIZ();
    }

    public C2245761CoN() {
        ISocialPushService iSocialPushServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISocialPushService.class, false);
        if (serviceFromMap != null) {
            iSocialPushServiceLIZIZ = (ISocialPushService) serviceFromMap;
        } else {
            iSocialPushServiceLIZIZ = SocialPushServiceImpl.LIZIZ();
        }
        this.LIZ = iSocialPushServiceLIZIZ;
    }
}
