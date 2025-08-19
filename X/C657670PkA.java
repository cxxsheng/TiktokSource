package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PkA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C657670PkA {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;
    public final int LJ;
    public final String LJFF;

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        Long l = this.LIZLLL;
        int iHashCode2 = (((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + this.LJ) * 31;
        String str2 = this.LJFF;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MvServiceParam(songId=");
        sb.append(this.LIZ);
        sb.append(", songName=");
        sb.append(this.LIZIZ);
        sb.append(", orderUid=");
        sb.append(this.LIZJ);
        sb.append(", songOffset=");
        sb.append(this.LIZLLL);
        sb.append(", fetchType=");
        sb.append(this.LJ);
        sb.append(", url=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C657670PkA) {
            C657670PkA c657670PkA = (C657670PkA) obj;
            if (c657670PkA.LIZ == this.LIZ && Intrinsics.areEqual(this.LIZJ, c657670PkA.LIZJ)) {
                return true;
            }
            return false;
        }
        return super.equals(obj);
    }

    public C657670PkA(long j, String str, String orderUid, Long l, int i, int i2) {
        str = (i2 & 2) != 0 ? null : str;
        l = (i2 & 8) != 0 ? null : l;
        i = (i2 & 16) != 0 ? 0 : i;
        Intrinsics.checkNotNullParameter(orderUid, "orderUid");
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = orderUid;
        this.LIZLLL = l;
        this.LJ = i;
        this.LJFF = null;
    }
}
