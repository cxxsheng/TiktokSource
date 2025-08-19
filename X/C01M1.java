package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01M1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01M1 {

    @SerializedName("comment_count_limit")
    public Integer LIZ;

    @SerializedName("video_play_pct")
    public final Integer LIZIZ;

    @SerializedName("lvideo_play_pct")
    public final Integer LIZJ;

    @SerializedName("lvideo_play_time")
    public final Integer LIZLLL;

    @SerializedName("launch_skip_vv_count")
    public final Integer LJ;

    @SerializedName("gap_skip_vv_count")
    public final Integer LJFF;

    @SerializedName("guide_daily_limit")
    public final Integer LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01M1)) {
            return false;
        }
        C01M1 c01m1 = (C01M1) obj;
        return Intrinsics.areEqual(this.LIZ, c01m1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01m1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01m1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c01m1.LIZLLL) && Intrinsics.areEqual(this.LJ, c01m1.LJ) && Intrinsics.areEqual(this.LJFF, c01m1.LJFF) && Intrinsics.areEqual(this.LJI, c01m1.LJI);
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
        sb.append("CommentGuideExtra(commentCountLimit=");
        sb.append(this.LIZ);
        sb.append(", videoPlayPct=");
        sb.append(this.LIZIZ);
        sb.append(", longVideoPlayPct=");
        sb.append(this.LIZJ);
        sb.append(", longVideoPlayTime=");
        sb.append(this.LIZLLL);
        sb.append(", launchSkipVVCount=");
        sb.append(this.LJ);
        sb.append(", gapSkipVVCount=");
        sb.append(this.LJFF);
        sb.append(", guideDailyLimit=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01M1() {
        this(null, null, null, null, null, null, null);
    }

    public C01M1(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = num5;
        this.LJFF = num6;
        this.LJI = num7;
    }
}
