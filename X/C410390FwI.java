package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FwI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410390FwI {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final Long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C410390FwI)) {
            return false;
        }
        C410390FwI c410390FwI = (C410390FwI) obj;
        return Intrinsics.areEqual(this.LIZ, c410390FwI.LIZ) && this.LIZIZ == c410390FwI.LIZIZ && this.LIZJ == c410390FwI.LIZJ && this.LIZLLL == c410390FwI.LIZLLL && Intrinsics.areEqual(this.LJ, c410390FwI.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LIZLLL) * 31;
        Long l = this.LJ;
        return i2 + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlsAwemeListRequestParams(userId=");
        sb.append(this.LIZ);
        sb.append(", maxCursor=");
        sb.append(this.LIZIZ);
        sb.append(", minCursor=");
        sb.append(this.LIZJ);
        sb.append(", count=");
        sb.append(this.LIZLLL);
        sb.append(", targetRoomId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C410390FwI(String userId, long j, long j2, Long l) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.LIZ = userId;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = 20;
        this.LJ = l;
    }
}
