package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.experiment.ProfileRelationManageMoreBtnShow;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10SC, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10SC {
    @JvmStatic
    public static final boolean LIZ(User user, boolean z) {
        String uid;
        if (!ProfileRelationManageMoreBtnShow.LIZ()) {
            if (user != null) {
                if (!user.isNoRecommendUser()) {
                    if (AccountProxyService.userService().isLogin() && (uid = user.getUid()) != null && uid.length() != 0 && !Intrinsics.areEqual(user.getUid(), AccountProxyService.userService().getCurUserId()) && !C10W6.LJJI(user)) {
                        if (!C10W6.LJIJJ(user) && ((z || user.getAwemeCount() != 0) && !user.isBlock && !user.isBlocked())) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        return true;
    }
}
