package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.01h3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C442201h3 {
    public static boolean LIZ() {
        User curUser;
        if (ABManager.getInstance().getBooleanValue(true, "friends_tab_remove_friends_list", 31744, false) || ((curUser = AccountProxyService.userService().getCurUser()) != null && curUser.isBusinessAccount() && C019C.LIZ())) {
            return true;
        }
        return false;
    }
}
