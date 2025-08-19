package X;

import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.10an, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19315810an {
    public static final boolean LIZLLL(User user) {
        if (LIZIZ(user) && !LJIIJ(user)) {
            return true;
        }
        return false;
    }

    public static final boolean LJFF(User user) {
        if (user == null || user.getFollowStatus() != 0) {
            return false;
        }
        return true;
    }

    public static final boolean LJI(User user) {
        if (LJFF(user) && LJIIJ(user)) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIIIZZ(User user) {
        if (user == null || user.getFollowStatus() != 4) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIIZ(User user) {
        if (user == null || user.getFollowStatus() != 2) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIJJI(User user) {
        if (user == null || user.getFollowerReqStatus() != 1) {
            return false;
        }
        return true;
    }

    public static final String LIZ(User user) {
        if (user == null) {
            return "";
        }
        if (LJIIJ(user)) {
            return "mutual";
        }
        return "single";
    }

    public static final boolean LIZIZ(User user) {
        if (user != null) {
            if (user.getFollowStatus() == 1 || user.getFollowStatus() == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LIZJ(User user) {
        if (user != null && user.getFollowStatus() == 2) {
            return true;
        }
        if (LIZIZ(user) && LJIIJ(user)) {
            return true;
        }
        return false;
    }

    public static final boolean LJ(User user) {
        if (LIZIZ(user) && !LJIIJ(user) && LJIIJJI(user)) {
            return true;
        }
        return false;
    }

    public static final boolean LJII(User user) {
        if (LJFF(user) && !LJIIJ(user) && !LJIIJJI(user)) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIJ(User user) {
        if (user != null) {
            if (user.getFollowerStatus() == 1 || user.getFollowStatus() == 2) {
                return true;
            }
            return false;
        }
        return false;
    }
}
