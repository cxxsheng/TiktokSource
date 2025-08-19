package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XLI, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XLI {
    public final IMUser LIZ;
    public final int LIZIZ;
    public final long LIZJ;

    public C0XLI() {
        this(null, 0, 0L, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XLI)) {
            return false;
        }
        C0XLI c0xli = (C0XLI) obj;
        return Intrinsics.areEqual(this.LIZ, c0xli.LIZ) && this.LIZIZ == c0xli.LIZIZ && this.LIZJ == c0xli.LIZJ;
    }

    public final int hashCode() {
        IMUser iMUser = this.LIZ;
        int iHashCode = (((iMUser == null ? 0 : iMUser.hashCode()) * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowingGroupOperateMemberResponse(imuser=");
        sb.append(this.LIZ);
        sb.append(", pos=");
        sb.append(this.LIZIZ);
        sb.append(", groupId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0XLI(IMUser iMUser, int i, long j, int i2) {
        iMUser = (i2 & 1) != 0 ? null : iMUser;
        i = (i2 & 2) != 0 ? -1 : i;
        j = (i2 & 4) != 0 ? 0L : j;
        this.LIZ = iMUser;
        this.LIZIZ = i;
        this.LIZJ = j;
    }
}
