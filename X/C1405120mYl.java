package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.closefriends.service.IMomentFriendPermissionService;
import com.ss.android.ugc.aweme.closefriends.service.MomentFriendPermissionServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* renamed from: X.0mYl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405120mYl implements IMomentFriendPermissionService {
    public static final C1405120mYl LIZIZ = new C1405120mYl();
    public final /* synthetic */ IMomentFriendPermissionService LIZ;

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentFriendPermissionService
    public final boolean LIZ(Aweme aweme) {
        return this.LIZ.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentFriendPermissionService
    public final List<Integer> LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentFriendPermissionService
    public final int LIZJ() {
        return this.LIZ.LIZJ();
    }

    public C1405120mYl() {
        IMomentFriendPermissionService iMomentFriendPermissionServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMomentFriendPermissionService.class, false);
        if (serviceFromMap != null) {
            iMomentFriendPermissionServiceLIZLLL = (IMomentFriendPermissionService) serviceFromMap;
        } else {
            iMomentFriendPermissionServiceLIZLLL = MomentFriendPermissionServiceImpl.LIZLLL();
        }
        this.LIZ = iMomentFriendPermissionServiceLIZLLL;
    }
}
