package X;

import com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct;
import com.ss.android.ugc.aweme.profile.model.ProfileTabItem;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* renamed from: X.10RQ, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10RQ {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(User user, boolean z) {
        if (user != null && !z && user.getFollowerCount() > 10000 && !user.isGovMediaVip() && user.getAwemeCount() >= 12) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(User user, boolean z) {
        ProfileTabInfoStruct profileTabInfoStruct;
        List<ProfileTabItem> profileTabList;
        if (user == null || z || (profileTabInfoStruct = user.getProfileTabInfoStruct()) == null || (profileTabList = profileTabInfoStruct.getProfileTabList()) == null || profileTabList.size() != 1 || profileTabList.get(0).getId() != 0 || user.getAwemeCount() <= 0 || C10RI.LJJIIJ(user)) {
            return false;
        }
        return true;
    }
}
