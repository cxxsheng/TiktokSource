package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EPj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C368320EPj {

    @SerializedName("unlock_type")
    public Integer LIZ;

    @SerializedName("remained_watch_duration")
    public Integer LIZIZ;

    @SerializedName("total_ad_count")
    public Integer LIZJ;

    @SerializedName("remained_ad_count")
    public Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C368320EPj)) {
            return false;
        }
        C368320EPj c368320EPj = (C368320EPj) obj;
        return Intrinsics.areEqual(this.LIZ, c368320EPj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c368320EPj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c368320EPj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c368320EPj.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EpisodeDetail(unlockType=");
        sb.append(this.LIZ);
        sb.append(", remainedWatchDuration=");
        sb.append(this.LIZIZ);
        sb.append(", totalAdCount=");
        sb.append(this.LIZJ);
        sb.append(", remainedAdCount=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public C368320EPj() {
        this(null, null, null, null);
    }

    public C368320EPj(Integer num, Integer num2, Integer num3, Integer num4) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
    }
}
