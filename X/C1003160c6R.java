package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c6R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003160c6R {

    @SerializedName("nearby_full_feed_req_rx")
    public final Integer LIZ;

    @SerializedName("nearby_cache_save_delay_ms")
    public final Long LIZIZ;

    @SerializedName("nearby_full_feed_cache_ahead")
    public final Integer LIZJ;

    @SerializedName("nearby_slide_enter_nearby_pre_req")
    public final Integer LIZLLL;

    @SerializedName("nearby_city_cache_async")
    public final Integer LJ;

    @SerializedName("nearby_settings_response_no_livedata")
    public final Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1003160c6R)) {
            return false;
        }
        C1003160c6R c1003160c6R = (C1003160c6R) obj;
        return Intrinsics.areEqual(this.LIZ, c1003160c6R.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1003160c6R.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1003160c6R.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1003160c6R.LIZLLL) && Intrinsics.areEqual(this.LJ, c1003160c6R.LJ) && Intrinsics.areEqual(this.LJFF, c1003160c6R.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJFF;
        return iHashCode5 + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyFeedCacheOptConfig(nearbyFullFeedReqRx=");
        sb.append(this.LIZ);
        sb.append(", nearbyCacheSaveDelayMs=");
        sb.append(this.LIZIZ);
        sb.append(", nearbyFullFeedCacheAhead=");
        sb.append(this.LIZJ);
        sb.append(", nearbySlideEnterNearbyPreReq=");
        sb.append(this.LIZLLL);
        sb.append(", nearbyCityCacheAsync=");
        sb.append(this.LJ);
        sb.append(", nearbySettingsResponseNoLivedata=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final Integer LIZLLL() {
        return this.LIZ;
    }

    public final Integer LJ() {
        return this.LJFF;
    }

    public final Integer LJFF() {
        return this.LIZLLL;
    }

    public C1003160c6R() {
        this(0, 0L, 0, 0, 0, 0);
    }

    public C1003160c6R(Integer num, Long l, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.LIZ = num;
        this.LIZIZ = l;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = num4;
        this.LJFF = num5;
    }
}
