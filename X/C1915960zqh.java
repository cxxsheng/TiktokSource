package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zqh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915960zqh {
    public final transient String LIZ;

    @SerializedName("count")
    public long LIZIZ;

    @SerializedName("cost")
    public long LIZJ;

    @SerializedName("start_ts")
    public Long LIZLLL;

    @SerializedName("label")
    public String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1915960zqh)) {
            return false;
        }
        C1915960zqh c1915960zqh = (C1915960zqh) obj;
        return Intrinsics.areEqual(this.LIZ, c1915960zqh.LIZ) && this.LIZIZ == c1915960zqh.LIZIZ && this.LIZJ == c1915960zqh.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1915960zqh.LIZLLL) && Intrinsics.areEqual(this.LJ, c1915960zqh.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        Long l = this.LIZLLL;
        int iHashCode2 = (i2 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoPluginMethodTimingInfo(dataSourceName=");
        sb.append(this.LIZ);
        sb.append(", count=");
        sb.append(this.LIZIZ);
        sb.append(", funcCost=");
        sb.append(this.LIZJ);
        sb.append(", startTs=");
        sb.append(this.LIZLLL);
        sb.append(", label=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public C1915960zqh() {
        this(null, 0L, 0L, null, null);
    }

    public final void LIZJ(long j) {
        this.LIZIZ = j;
    }

    public final void LIZLLL(long j) {
        this.LIZJ = j;
    }

    public final void LJ(String str) {
        this.LJ = str;
    }

    public final void LJFF(Long l) {
        this.LIZLLL = l;
    }

    public C1915960zqh(String str, long j, long j2, Long l, String str2) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = l;
        this.LJ = str2;
    }
}
