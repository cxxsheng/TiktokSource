package X;

import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0zuk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918470zuk {
    public static final C1918470zuk LIZ = new C1918470zuk();

    public final boolean LIZ(User user) {
        if (user != null) {
            if (user.getStarBillboardRank() > 0 || user.isStar()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
