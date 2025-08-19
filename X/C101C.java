package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.101C, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C101C {

    @SerializedName("enable")
    public Integer LIZ;

    @SerializedName("enable_scheduler")
    public Integer LIZIZ;

    @SerializedName("max_concurrent")
    public Integer LIZJ;

    @SerializedName("enable_inner_preload")
    public Integer LIZLLL;

    @SerializedName("inner_preload_delay")
    public long LJ;

    @SerializedName("allow_scene")
    public List<String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C101C)) {
            return false;
        }
        C101C c101c = (C101C) obj;
        return Intrinsics.areEqual(this.LIZ, c101c.LIZ) && Intrinsics.areEqual(this.LIZIZ, c101c.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c101c.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c101c.LIZLLL) && this.LJ == c101c.LJ && Intrinsics.areEqual(this.LJFF, c101c.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        int iHashCode4 = num4 == null ? 0 : num4.hashCode();
        long j = this.LJ;
        int i = (((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        List<String> list = this.LJFF;
        return i + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", enableScheduler=");
        sb.append(this.LIZIZ);
        sb.append(", maxConcurrent=");
        sb.append(this.LIZJ);
        sb.append(", enableInnerPreload=");
        sb.append(this.LIZLLL);
        sb.append(", innerPreloadDelay=");
        sb.append(this.LJ);
        sb.append(", allowScene=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LJFF;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LIZIZ;
    }

    public final long LJ() {
        return this.LJ;
    }

    public final Integer LJFF() {
        return this.LIZJ;
    }

    public C101C() {
        this(0, 0, 15, 1, -1L, null);
    }

    public C101C(Integer num, Integer num2, Integer num3, Integer num4, long j, List<String> list) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = j;
        this.LJFF = list;
    }
}
