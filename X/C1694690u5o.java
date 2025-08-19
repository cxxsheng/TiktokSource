package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u5o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694690u5o {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("work_type")
    public final String LIZIZ;

    @SerializedName("preload_delay_time_mills")
    public final long LIZJ;

    @SerializedName("gc_block_time_mills")
    public final long LIZLLL;

    @SerializedName("cpu_boost_time_mills")
    public final long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1694690u5o)) {
            return false;
        }
        C1694690u5o c1694690u5o = (C1694690u5o) obj;
        return this.LIZ == c1694690u5o.LIZ && Intrinsics.areEqual(this.LIZIZ, c1694690u5o.LIZIZ) && this.LIZJ == c1694690u5o.LIZJ && this.LIZLLL == c1694690u5o.LIZLLL && this.LJ == c1694690u5o.LJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZJ;
        int i2 = (((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJ;
        return i3 + ((int) (j3 ^ (j3 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxViewPreloadStrategy(enable=");
        sb.append(this.LIZ);
        sb.append(", workType=");
        sb.append(this.LIZIZ);
        sb.append(", preloadDelayTimeMills=");
        sb.append(this.LIZJ);
        sb.append(", gcBlockTimeMills=");
        sb.append(this.LIZLLL);
        sb.append(", cpuBoostTimeMills=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C1694690u5o() {
        this(false, "async_bind", 0L, 0L, 0L);
    }

    public C1694690u5o(boolean z, String str, long j, long j2, long j3) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = j3;
    }
}
