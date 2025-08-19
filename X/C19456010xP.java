package X;

import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10xP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19456010xP {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (!C1115400f1T.LIZIZ()) {
            return false;
        }
        int followStatus = user.getFollowStatus();
        if (followStatus != 1 && followStatus != 2) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (!C1090650eNY.LIZ) {
            return false;
        }
        int followStatus = user.getFollowStatus();
        if ((followStatus != 1 && followStatus != 2) || C1115400f1T.LIZIZ()) {
            return false;
        }
        return true;
    }
}
