package X;

import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918600zux {
    public static final void LIZ(User user) {
        Intrinsics.checkNotNullParameter(user, "<this>");
        User user2 = new User();
        user2.setFollowStatus(user.getFollowStatus());
        user2.setFollowerReqStatus(user.getFollowerReqStatus());
        user2.setFollowerStatus(user.getFollowerStatus());
    }
}
