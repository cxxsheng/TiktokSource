package X;

import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0lx7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1381780lx7 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(User user) {
        if (user == null) {
            return "";
        }
        int followerStatus = user.getFollowerStatus();
        if (followerStatus != 0) {
            if (followerStatus != 1) {
                return "";
            }
            return "mutual";
        }
        return "single";
    }
}
