package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraService;
import com.ss.android.ugc.aweme.social.camera.service.SocialCameraServiceImp;

/* renamed from: X.1Cz3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2252381Cz3 implements ISocialCameraService {
    public static final C2252381Cz3 LIZIZ = new C2252381Cz3();
    public final /* synthetic */ ISocialCameraService LIZ;

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraService
    public final C0T0G LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraService
    public final InterfaceC686510Qpa LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraService
    public final InterfaceC421950GZq LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraService
    public final InterfaceC543340LCn LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraService
    public final ISocialCameraFollowShootService LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraService
    public final C0LBU mobService() {
        return this.LIZ.mobService();
    }

    public C2252381Cz3() {
        ISocialCameraService iSocialCameraServiceLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISocialCameraService.class, false);
        if (serviceFromMap != null) {
            iSocialCameraServiceLJFF = (ISocialCameraService) serviceFromMap;
        } else {
            iSocialCameraServiceLJFF = SocialCameraServiceImp.LJFF();
        }
        this.LIZ = iSocialCameraServiceLJFF;
    }
}
