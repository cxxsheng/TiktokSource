package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.permission.PermissionAwemeType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.spi.PermissionUsageSceneDataImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m9i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389590m9i {
    public static final String LIZ(String enterFrom, Aweme aweme, int i) {
        IAccountUserService iAccountUserServiceUserService;
        User curUser;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        PermissionAwemeType permissionAwemeTypeLIZ = PermissionUsageSceneDataImpl.LIZLLL().LIZ(aweme);
        if (permissionAwemeTypeLIZ == null) {
            permissionAwemeTypeLIZ = PermissionAwemeType.NORMAL;
        }
        C1389540m9d c1389540m9d = (C1389540m9d) PermissionUsageSceneDataImpl.LIZLLL().LIZJ(null, new C1389610m9k(i, permissionAwemeTypeLIZ, enterFrom), C1389540m9d.class);
        if (c1389540m9d == null) {
            return null;
        }
        if (c1389540m9d.LIZ() != null && (iAccountUserServiceUserService = AccountProxyService.userService()) != null && (curUser = iAccountUserServiceUserService.getCurUser()) != null && curUser.isSecret()) {
            return c1389540m9d.LIZ();
        }
        return c1389540m9d.LIZIZ();
    }
}
