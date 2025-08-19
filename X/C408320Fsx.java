package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fsx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408320Fsx {
    public final Long LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;
    public final long LJ;
    public final Integer LIZLLL = null;
    public final int LJFF = 0;
    public final int LJI = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408320Fsx)) {
            return false;
        }
        C408320Fsx c408320Fsx = (C408320Fsx) obj;
        return Intrinsics.areEqual(this.LIZ, c408320Fsx.LIZ) && this.LIZIZ == c408320Fsx.LIZIZ && this.LIZJ == c408320Fsx.LIZJ && Intrinsics.areEqual(this.LIZLLL, c408320Fsx.LIZLLL) && this.LJ == c408320Fsx.LJ && this.LJFF == c408320Fsx.LJFF && this.LJI == c408320Fsx.LJI;
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        int i = this.LIZIZ ? 1231 : 1237;
        long j = this.LIZJ;
        int i2 = (((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Integer num = this.LIZLLL;
        int iHashCode2 = num != null ? num.hashCode() : 0;
        long j2 = this.LJ;
        return ((((((i2 + iHashCode2) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJFF) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KolVideoDiggRequestParams(awemeId=");
        sb.append(this.LIZ);
        sb.append(", isDiggAction=");
        sb.append(this.LIZIZ);
        sb.append(", diggCount=");
        sb.append(this.LIZJ);
        sb.append(", channelId=");
        sb.append(this.LIZLLL);
        sb.append(", createTime=");
        sb.append(this.LJ);
        sb.append(", itemType=");
        sb.append(this.LJFF);
        sb.append(", originAwemeId=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C408320Fsx(Long l, boolean z, long j, long j2) {
        this.LIZ = l;
        this.LIZIZ = z;
        this.LIZJ = j;
        this.LJ = j2;
    }
}
