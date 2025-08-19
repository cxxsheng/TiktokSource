package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c8O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004370c8O {

    @SerializedName("nearby_full_feed_first_retry")
    public final Integer LIZ;

    @SerializedName("nearby_full_feed_refresh_retry")
    public final Integer LIZIZ;

    @SerializedName("nearby_full_feed_load_more_retry")
    public final Integer LIZJ;

    @SerializedName("nearby_dual_feed_first_retry")
    public final Integer LIZLLL;

    @SerializedName("nearby_dual_feed_refresh_retry")
    public final Integer LJ;

    @SerializedName("nearby_dual_feed_load_more_retry")
    public final Integer LJFF;

    @SerializedName("nearby_dual_feed_preload_threshold")
    public final Integer LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1004370c8O)) {
            return false;
        }
        C1004370c8O c1004370c8O = (C1004370c8O) obj;
        return Intrinsics.areEqual(this.LIZ, c1004370c8O.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1004370c8O.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1004370c8O.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1004370c8O.LIZLLL) && Intrinsics.areEqual(this.LJ, c1004370c8O.LJ) && Intrinsics.areEqual(this.LJFF, c1004370c8O.LJFF) && Intrinsics.areEqual(this.LJI, c1004370c8O.LJI);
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
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.LJI;
        return iHashCode6 + (num7 != null ? num7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyFeedNetRetryConfig(nearbyFullFeedFirstRetry=");
        sb.append(this.LIZ);
        sb.append(", nearbyFullFeedRefreshRetry=");
        sb.append(this.LIZIZ);
        sb.append(", nearbyFullFeedLoadMoreRetry=");
        sb.append(this.LIZJ);
        sb.append(", nearbyDualFeedFirstRetry=");
        sb.append(this.LIZLLL);
        sb.append(", nearbyDualFeedRefreshRetry=");
        sb.append(this.LJ);
        sb.append(", nearbyDualFeedLoadMoreRetry=");
        sb.append(this.LJFF);
        sb.append(", nearbyDualFeedPreloadThreshold=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZIZ() {
        return this.LJFF;
    }

    public final Integer LIZJ() {
        return this.LJI;
    }

    public final Integer LIZLLL() {
        return this.LJ;
    }

    public final Integer LJ() {
        return this.LIZ;
    }

    public final Integer LJFF() {
        return this.LIZJ;
    }

    public final Integer LJI() {
        return this.LIZIZ;
    }

    public C1004370c8O() {
        this(0, 0, 0, 0, 0, 0, 0);
    }

    public C1004370c8O(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = num5;
        this.LJFF = num6;
        this.LJI = num7;
    }
}
