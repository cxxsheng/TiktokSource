package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tbq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1676110tbq {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("retry_times")
    public final Integer LIZIZ;

    @SerializedName("loadmore_delete_times")
    public final Integer LIZJ;

    @SerializedName("blank_detect_delay")
    public final Long LIZLLL;

    @SerializedName("frame_counter")
    public final Integer LJ;

    @SerializedName("canShowToast")
    public final Boolean LJFF;

    @SerializedName("enable_reload_opt")
    public final Boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1676110tbq)) {
            return false;
        }
        C1676110tbq c1676110tbq = (C1676110tbq) obj;
        return Intrinsics.areEqual(this.LIZ, c1676110tbq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1676110tbq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1676110tbq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1676110tbq.LIZLLL) && Intrinsics.areEqual(this.LJ, c1676110tbq.LJ) && Intrinsics.areEqual(this.LJFF, c1676110tbq.LJFF) && Intrinsics.areEqual(this.LJI, c1676110tbq.LJI);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJI;
        return iHashCode6 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedDirectPlayGameSettings(enable=");
        sb.append(this.LIZ);
        sb.append(", retryTimes=");
        sb.append(this.LIZIZ);
        sb.append(", loadMoreDeleteTimes=");
        sb.append(this.LIZJ);
        sb.append(", blankDetectDelay=");
        sb.append(this.LIZLLL);
        sb.append(", frameCounter=");
        sb.append(this.LJ);
        sb.append(", canShowToast=");
        sb.append(this.LJFF);
        sb.append(", enableReloadOpt=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZIZ() {
        return this.LJFF;
    }

    public final Boolean LIZJ() {
        return this.LIZ;
    }

    public final Boolean LIZLLL() {
        return this.LJI;
    }

    public final Integer LJ() {
        return this.LJ;
    }

    public final Integer LJFF() {
        return this.LIZJ;
    }

    public final Integer LJI() {
        return this.LIZIZ;
    }

    public C1676110tbq() {
        this(Boolean.TRUE, 2, 5, 2000L, 10, Boolean.FALSE, Boolean.TRUE);
    }

    public C1676110tbq(Boolean bool, Integer num, Integer num2, Long l, Integer num3, Boolean bool2, Boolean bool3) {
        this.LIZ = bool;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = l;
        this.LJ = num3;
        this.LJFF = bool2;
        this.LJI = bool3;
    }
}
