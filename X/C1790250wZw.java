package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wZw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790250wZw {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("multi_dimensions_cache")
    public final boolean LIZIZ;

    @SerializedName("clean_interval")
    public final long LIZJ;

    @SerializedName("domain_limit_list")
    public final List<String> LIZLLL;

    @SerializedName("cache_query_opt")
    public final boolean LJ;

    @SerializedName("remove_low_memory_clean")
    public final boolean LJFF;

    @SerializedName("all_can_reload")
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1790250wZw)) {
            return false;
        }
        C1790250wZw c1790250wZw = (C1790250wZw) obj;
        return this.LIZ == c1790250wZw.LIZ && this.LIZIZ == c1790250wZw.LIZIZ && this.LIZJ == c1790250wZw.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1790250wZw.LIZLLL) && this.LJ == c1790250wZw.LJ && this.LJFF == c1790250wZw.LJFF && this.LJI == c1790250wZw.LJI;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        int i2 = this.LIZIZ ? 1231 : 1237;
        long j = this.LIZJ;
        int i3 = (((i + i2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        List<String> list = this.LIZLLL;
        return ((((((i3 + (list == null ? 0 : list.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PizzaDBJournalCacheConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", multiDimensionsCache=");
        sb.append(this.LIZIZ);
        sb.append(", cleanInterval=");
        sb.append(this.LIZJ);
        sb.append(", domainLimitList=");
        sb.append(this.LIZLLL);
        sb.append(", cacheQueryOpt=");
        sb.append(this.LJ);
        sb.append(", removeLowMemoryClean=");
        sb.append(this.LJFF);
        sb.append(", allCanReload=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LJI;
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final List<String> LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public final boolean LJFF() {
        return this.LIZIZ;
    }

    public final boolean LJI() {
        return this.LJFF;
    }

    public C1790250wZw() {
        this(false, false, 0L, null, false, false, false);
    }

    public C1790250wZw(boolean z, boolean z2, long j, List<String> list, boolean z3, boolean z4, boolean z5) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = j;
        this.LIZLLL = list;
        this.LJ = z3;
        this.LJFF = z4;
        this.LJI = z5;
    }
}
