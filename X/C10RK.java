package X;

import com.ss.android.ugc.aweme.profile.model.ProfileUpstairsShopEntrance;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.10RK, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10RK {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(User user) {
        ProfileUpstairsShopEntrance profileUpstairsShopEntrance;
        String gotoUrl;
        if (user == null || C10RI.LJIIJJI(user) != null || C10RI.LJIIJ(user) != null || user.isBlocked() || user.isBlock || C10W6.LJIJJ(user) || (profileUpstairsShopEntrance = user.getProfileUpstairsShopEntrance()) == null || (gotoUrl = profileUpstairsShopEntrance.getGotoUrl()) == null || gotoUrl.length() == 0) {
            return false;
        }
        return true;
    }
}
