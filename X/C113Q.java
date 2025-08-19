package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.113Q, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C113Q {
    public final Throwable LIZ;
    public final boolean LIZIZ;
    public final User LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final Integer LJFF;
    public final Integer LJI;

    public C113Q() {
        this(false, null, false, null, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C113Q)) {
            return false;
        }
        C113Q c113q = (C113Q) obj;
        return Intrinsics.areEqual(this.LIZ, c113q.LIZ) && this.LIZIZ == c113q.LIZIZ && Intrinsics.areEqual(this.LIZJ, c113q.LIZJ) && this.LIZLLL == c113q.LIZLLL && this.LJ == c113q.LJ && Intrinsics.areEqual(this.LJFF, c113q.LJFF) && Intrinsics.areEqual(this.LJI, c113q.LJI);
    }

    public final int hashCode() {
        Throwable th = this.LIZ;
        int iHashCode = (((((((((th == null ? 0 : th.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ) * 31;
        Integer num = this.LJFF;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJI;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FriendRelationState(error=");
        sb.append(this.LIZ);
        sb.append(", isCloseFriend=");
        sb.append(this.LIZIZ);
        sb.append(", user=");
        sb.append(this.LIZJ);
        sb.append(", needShowSnackBar=");
        sb.append(this.LIZLLL);
        sb.append(", option=");
        sb.append(this.LJ);
        sb.append(", statusCode=");
        sb.append(this.LJFF);
        sb.append(", closeFriendType=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C113Q(boolean z, User user, boolean z2, Integer num, int i) {
        z = (i & 2) != 0 ? false : z;
        user = (i & 4) != 0 ? new User() : user;
        z2 = (i & 8) != 0 ? false : z2;
        num = (i & 64) != 0 ? null : num;
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ = null;
        this.LIZIZ = z;
        this.LIZJ = user;
        this.LIZLLL = z2;
        this.LJ = 0;
        this.LJFF = null;
        this.LJI = num;
    }
}
