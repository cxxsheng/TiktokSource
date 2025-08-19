package X;

import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0cwG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1035290cwG {
    public static final String LIZ(User user) {
        String string;
        if (user == null || (string = Integer.valueOf(user.getFollowStatus()).toString()) == null) {
            return "0";
        }
        return string;
    }

    public static final String LIZIZ(User user) {
        if (user != null) {
            if (user.getFollowStatus() == 0 && user.getFollowerStatus() == 1) {
                return "3";
            }
            String string = Integer.valueOf(user.getFollowStatus()).toString();
            if (string != null) {
                return string;
            }
        }
        return "0";
    }
}
