package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bZF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982580bZF {

    @SerializedName("enable")
    public final Integer LIZ;

    @SerializedName("memory_cache_mode")
    public final Integer LIZIZ;

    @SerializedName("enable_network_disk_cache")
    public final Integer LIZJ;

    @SerializedName("preload_in_other_thread")
    public final Integer LIZLLL;

    @SerializedName("enable_preload_when_load_more")
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C982580bZF)) {
            return false;
        }
        C982580bZF c982580bZF = (C982580bZF) obj;
        return Intrinsics.areEqual(this.LIZ, c982580bZF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c982580bZF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c982580bZF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c982580bZF.LIZLLL) && Intrinsics.areEqual(this.LJ, c982580bZF.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJ;
        return iHashCode4 + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", memoryCacheMode=");
        sb.append(this.LIZIZ);
        sb.append(", enableNetworkDiskCache=");
        sb.append(this.LIZJ);
        sb.append(", preloadInOtherThread=");
        sb.append(this.LIZLLL);
        sb.append(", enablePreloadWhenLoadMore=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LJ;
    }

    public final Integer LIZLLL() {
        return this.LIZIZ;
    }

    public final Integer LJ() {
        return this.LIZLLL;
    }

    public C982580bZF() {
        this(null, 1, 0, null, null);
    }

    public C982580bZF(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = num5;
    }
}
