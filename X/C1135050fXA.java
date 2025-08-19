package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fXA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1135050fXA {

    @SerializedName("has_next")
    public final Boolean LIZ;

    @SerializedName("next_cycle_time")
    public final Long LIZIZ;

    @SerializedName("next_token")
    public final String LIZJ;

    @SerializedName("node_id")
    public final Long LIZLLL;

    @SerializedName("node_time")
    public final long LJ;

    @SerializedName("stop_refresh_interval")
    public final long LJFF;

    @SerializedName("interval")
    public final Integer LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1135050fXA)) {
            return false;
        }
        C1135050fXA c1135050fXA = (C1135050fXA) obj;
        return Intrinsics.areEqual(this.LIZ, c1135050fXA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1135050fXA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1135050fXA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1135050fXA.LIZLLL) && this.LJ == c1135050fXA.LJ && this.LJFF == c1135050fXA.LJFF && Intrinsics.areEqual(this.LJI, c1135050fXA.LJI);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.LIZLLL;
        int iHashCode4 = l2 == null ? 0 : l2.hashCode();
        long j = this.LJ;
        int i = (((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJFF;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        Integer num = this.LJI;
        return i2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CountDownTask(hasNext=");
        sb.append(this.LIZ);
        sb.append(", nextCycleTime=");
        sb.append(this.LIZIZ);
        sb.append(", nextToken=");
        sb.append(this.LIZJ);
        sb.append(", nodeId=");
        sb.append(this.LIZLLL);
        sb.append(", nodeTime=");
        sb.append(this.LJ);
        sb.append(", stopRefreshInterval=");
        sb.append(this.LJFF);
        sb.append(", interval=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LJI;
    }

    public final Long LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final Long LJ() {
        return this.LIZLLL;
    }

    public final long LJFF() {
        return this.LJ;
    }

    public final long LJI() {
        return this.LJFF;
    }

    public C1135050fXA() {
        this(null, null, null, 0L, 0L, 0L, 60);
    }

    public C1135050fXA(Boolean bool, Long l, String str, Long l2, long j, long j2, Integer num) {
        this.LIZ = bool;
        this.LIZIZ = l;
        this.LIZJ = str;
        this.LIZLLL = l2;
        this.LJ = j;
        this.LJFF = j2;
        this.LJI = num;
    }
}
