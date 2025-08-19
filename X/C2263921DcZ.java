package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DcZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2263921DcZ {
    public final boolean LIZ;
    public final long LIZIZ;
    public final Boolean LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final Throwable LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2263921DcZ)) {
            return false;
        }
        C2263921DcZ c2263921DcZ = (C2263921DcZ) obj;
        return this.LIZ == c2263921DcZ.LIZ && this.LIZIZ == c2263921DcZ.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2263921DcZ.LIZJ) && this.LIZLLL == c2263921DcZ.LIZLLL && Intrinsics.areEqual(this.LJ, c2263921DcZ.LJ) && Intrinsics.areEqual(this.LJFF, c2263921DcZ.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ ? 1231 : 1237;
        long j = this.LIZIZ;
        int i2 = ((i * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode = (((i2 + (bool == null ? 0 : bool.hashCode())) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Throwable th = this.LJFF;
        return iHashCode2 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FavResponseData(success=");
        sb.append(this.LIZ);
        sb.append(", maxCursor=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(", itemCount=");
        sb.append(this.LIZLLL);
        sb.append(", uid=");
        sb.append(this.LJ);
        sb.append(", t=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2263921DcZ(boolean z, long j, Boolean bool, int i, String str, Throwable th) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = bool;
        this.LIZLLL = i;
        this.LJ = str;
        this.LJFF = th;
    }
}
