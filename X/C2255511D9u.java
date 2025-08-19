package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionCloseFriendsService;
import com.ss.android.ugc.aweme.spi.PrivacyPermissionCloseFriendsServiceImpl;

/* renamed from: X.1D9u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255511D9u implements IPrivacyPermissionCloseFriendsService {
    public static final C2255511D9u LIZIZ = new C2255511D9u();
    public final /* synthetic */ IPrivacyPermissionCloseFriendsService LIZ;

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionCloseFriendsService
    public final boolean LIZ(Integer num) {
        return this.LIZ.LIZ(num);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionCloseFriendsService
    public final int LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    public C2255511D9u() {
        IPrivacyPermissionCloseFriendsService iPrivacyPermissionCloseFriendsServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPrivacyPermissionCloseFriendsService.class, false);
        if (serviceFromMap != null) {
            iPrivacyPermissionCloseFriendsServiceLIZJ = (IPrivacyPermissionCloseFriendsService) serviceFromMap;
        } else {
            iPrivacyPermissionCloseFriendsServiceLIZJ = PrivacyPermissionCloseFriendsServiceImpl.LIZJ();
        }
        this.LIZ = iPrivacyPermissionCloseFriendsServiceLIZJ;
    }
}
