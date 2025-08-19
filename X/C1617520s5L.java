package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s5L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1617520s5L {
    public final int LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1617520s5L)) {
            return false;
        }
        C1617520s5L c1617520s5L = (C1617520s5L) obj;
        return this.LIZ == c1617520s5L.LIZ && this.LIZIZ == c1617520s5L.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1617520s5L.LIZJ) && this.LIZLLL == c1617520s5L.LIZLLL && this.LJ == c1617520s5L.LJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LIZJ;
        int iHashCode = (((i2 + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL) * 31;
        long j2 = this.LJ;
        return iHashCode + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponMessage(msgType=");
        sb.append(this.LIZ);
        sb.append(", serverTime=");
        sb.append(this.LIZIZ);
        sb.append(", activity=");
        sb.append(this.LIZJ);
        sb.append(", couponType=");
        sb.append(this.LIZLLL);
        sb.append(", metaId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1617520s5L(int i, long j, int i2, long j2, String str) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = str;
        this.LIZLLL = i2;
        this.LJ = j2;
    }
}
