package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ceA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024070ceA {

    @SerializedName("cache_expire_threshold")
    public final Integer LIZ;

    @SerializedName("cache_alive_time")
    public final Integer LIZIZ;

    @SerializedName("request_times_limit_control_count")
    public final Integer LIZJ;

    @SerializedName("request_times_limit_control_per_second")
    public final Integer LIZLLL;

    @SerializedName("first_aweme_draw_back_before_first_request_optimize")
    public final Boolean LJ;

    @SerializedName("cache_feed_limit")
    public final Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1024070ceA)) {
            return false;
        }
        C1024070ceA c1024070ceA = (C1024070ceA) obj;
        return Intrinsics.areEqual(this.LIZ, c1024070ceA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1024070ceA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1024070ceA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1024070ceA.LIZLLL) && Intrinsics.areEqual(this.LJ, c1024070ceA.LJ) && Intrinsics.areEqual(this.LJFF, c1024070ceA.LJFF);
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
        Boolean bool = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num5 = this.LJFF;
        return iHashCode5 + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadV2Settings(cacheExpireThreshold=");
        sb.append(this.LIZ);
        sb.append(", cacheAliveTime=");
        sb.append(this.LIZIZ);
        sb.append(", requestTimesLimitControlCount=");
        sb.append(this.LIZJ);
        sb.append(", requestTimesLimitControlPerSecond=");
        sb.append(this.LIZLLL);
        sb.append(", firstAwemeDrawBackBeforeFirstRequestOptimize=");
        sb.append(this.LJ);
        sb.append(", feedLimit=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LJFF;
    }

    public final Boolean LIZLLL() {
        return this.LJ;
    }

    public final Integer LJ() {
        return this.LIZJ;
    }

    public final Integer LJFF() {
        return this.LIZLLL;
    }

    public C1024070ceA() {
        this(3, 1440, 1, 600, Boolean.TRUE, Integer.valueOf(UserPublishActiveness.INVALID_VALUE));
    }

    public C1024070ceA(Integer num, Integer num2, Integer num3, Integer num4, Boolean bool, Integer num5) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = bool;
        this.LJFF = num5;
    }
}
