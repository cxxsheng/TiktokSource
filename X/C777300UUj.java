package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777300UUj {

    @SerializedName("nearby_full_feed_cold_cache")
    public final Integer LIZ;

    @SerializedName("nearby_full_feed_cold_cache_valid_time")
    public final Long LIZIZ;

    @SerializedName("nearby_dual_feed_cold_cache")
    public final Integer LIZJ;

    @SerializedName("nearby_dual_feed_cold_cache_valid_time")
    public final Long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777300UUj)) {
            return false;
        }
        C777300UUj c777300UUj = (C777300UUj) obj;
        return Intrinsics.areEqual(this.LIZ, c777300UUj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c777300UUj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c777300UUj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c777300UUj.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l2 = this.LIZLLL;
        return iHashCode3 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyFeedColdCacheConfig(nearbyFullFeedColdCache=");
        sb.append(this.LIZ);
        sb.append(", nearbyFullFeedColdCacheValidTime=");
        sb.append(this.LIZIZ);
        sb.append(", nearbyDualFeedColdCache=");
        sb.append(this.LIZJ);
        sb.append(", nearbyDualFeedColdCacheValidTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final Long LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final Long LIZLLL() {
        return this.LIZIZ;
    }

    public C777300UUj() {
        this(0, 0L, 0, 0L);
    }

    public C777300UUj(Integer num, Long l, Integer num2, Long l2) {
        this.LIZ = num;
        this.LIZIZ = l;
        this.LIZJ = num2;
        this.LIZLLL = l2;
    }
}
