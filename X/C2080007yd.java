package X;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07yd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2080007yd {
    public final List<User> LIZ;
    public final List<User> LIZIZ;
    public final List<User> LIZJ;
    public final List<String> LIZLLL;
    public final List<Integer> LJ;
    public final List<User> LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2080007yd) {
            return CheckNpe.checkEqual(((C2080007yd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AtFriendsViewModel$Companion$AllFriends:%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2080007yd(List<? extends User> recentFriends, List<? extends User> mutualFriends, List<? extends User> allFollowingFriends, List<String> indexLabels, List<Integer> indexLabelCount, List<? extends User> filterFriends) {
        Intrinsics.checkNotNullParameter(recentFriends, "recentFriends");
        Intrinsics.checkNotNullParameter(mutualFriends, "mutualFriends");
        Intrinsics.checkNotNullParameter(allFollowingFriends, "allFollowingFriends");
        Intrinsics.checkNotNullParameter(indexLabels, "indexLabels");
        Intrinsics.checkNotNullParameter(indexLabelCount, "indexLabelCount");
        Intrinsics.checkNotNullParameter(filterFriends, "filterFriends");
        this.LIZ = recentFriends;
        this.LIZIZ = mutualFriends;
        this.LIZJ = allFollowingFriends;
        this.LIZLLL = indexLabels;
        this.LJ = indexLabelCount;
        this.LJFF = filterFriends;
    }
}
