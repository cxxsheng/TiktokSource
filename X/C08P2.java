package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08P2, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08P2 {
    public final String LIZ;
    public List<IMUser> LIZIZ;
    public final long LIZJ;

    public C08P2() {
        this(0L, null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C08P2)) {
            return false;
        }
        C08P2 c08p2 = (C08P2) obj;
        return Intrinsics.areEqual(this.LIZ, c08p2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c08p2.LIZIZ) && this.LIZJ == c08p2.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<IMUser> list = this.LIZIZ;
        int iHashCode2 = list == null ? 0 : list.hashCode();
        long j = this.LIZJ;
        return ((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowingSystemGroupInfo(name=");
        sb.append(this.LIZ);
        sb.append(", userList=");
        sb.append(this.LIZIZ);
        sb.append(", groupId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C08P2(long j, List list, String name, int i) {
        name = (i & 1) != 0 ? "" : name;
        list = (i & 2) != 0 ? null : list;
        j = (i & 4) != 0 ? 0L : j;
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = list;
        this.LIZJ = j;
    }
}
