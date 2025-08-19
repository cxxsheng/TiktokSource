package X;

import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.113H, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C113H {
    public final List<User> LIZ;
    public final List<String> LIZIZ;
    public final List<String> LIZJ;
    public final boolean LIZLLL;

    public final boolean LIZ() {
        return !this.LIZ.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C113H(List<? extends User> userList, List<String> friendsUids, List<String> closeFriendsUids, boolean z) {
        Intrinsics.checkNotNullParameter(userList, "userList");
        Intrinsics.checkNotNullParameter(friendsUids, "friendsUids");
        Intrinsics.checkNotNullParameter(closeFriendsUids, "closeFriendsUids");
        this.LIZ = userList;
        this.LIZIZ = friendsUids;
        this.LIZJ = closeFriendsUids;
        this.LIZLLL = z;
    }
}
