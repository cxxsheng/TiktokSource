package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kfp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527580Kfp {
    public final long LIZ;
    public final String LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public Long LJ;
    public final String LJFF;
    public Integer LJI;
    public String LJII;
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C527580Kfp)) {
            return false;
        }
        C527580Kfp c527580Kfp = (C527580Kfp) obj;
        return this.LIZ == c527580Kfp.LIZ && Intrinsics.areEqual(this.LIZIZ, c527580Kfp.LIZIZ) && this.LIZJ == c527580Kfp.LIZJ && this.LIZLLL == c527580Kfp.LIZLLL && Intrinsics.areEqual(this.LJ, c527580Kfp.LJ) && Intrinsics.areEqual(this.LJFF, c527580Kfp.LJFF) && Intrinsics.areEqual(this.LJI, c527580Kfp.LJI) && Intrinsics.areEqual(this.LJII, c527580Kfp.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c527580Kfp.LJIIIIZZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        long j2 = this.LIZLLL;
        int i = (iHashCode + ((int) ((j2 >>> 32) ^ j2))) * 31;
        Long l = this.LJ;
        int iHashCode2 = (i + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LJI;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LJII;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIIIZZ;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcItemMonitorData(albumId=");
        sb.append(this.LIZ);
        sb.append(", itemId=");
        sb.append(this.LIZIZ);
        sb.append(", status=");
        sb.append(this.LIZJ);
        sb.append(", timeHasCal=");
        sb.append(this.LIZLLL);
        sb.append(", preStartTime=");
        sb.append(this.LJ);
        sb.append(", type=");
        sb.append(this.LJFF);
        sb.append(", errorCode=");
        sb.append(this.LJI);
        sb.append(", errorMsg=");
        sb.append(this.LJII);
        sb.append(", downloadType=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C527580Kfp(long j, String itemId, int i, Long l, String str, Integer num, String str2, String str3) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.LIZ = j;
        this.LIZIZ = itemId;
        this.LIZJ = i;
        this.LIZLLL = 0L;
        this.LJ = l;
        this.LJFF = str;
        this.LJI = num;
        this.LJII = str2;
        this.LJIIIIZZ = str3;
    }
}
