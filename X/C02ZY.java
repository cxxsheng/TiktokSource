package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02ZY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02ZY {

    @SerializedName("activity_id")
    public final long LIZ;

    @SerializedName("start_time")
    public final long LIZIZ;

    @SerializedName("end_time")
    public final long LIZJ;

    @SerializedName("text")
    public final String LIZLLL;

    @SerializedName("url")
    public final UrlModel LJ;

    @SerializedName("total_repeated_count")
    public final long LJFF;

    @SerializedName("times_per_period")
    public final long LJI;

    @SerializedName("day_count_per_period")
    public final long LJII;

    @SerializedName("repeated_times_everyday")
    public final long LJIIIIZZ;

    @SerializedName("delay_time_after_cold_start")
    public final long LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02ZY)) {
            return false;
        }
        C02ZY c02zy = (C02ZY) obj;
        return this.LIZ == c02zy.LIZ && this.LIZIZ == c02zy.LIZIZ && this.LIZJ == c02zy.LIZJ && Intrinsics.areEqual(this.LIZLLL, c02zy.LIZLLL) && Intrinsics.areEqual(this.LJ, c02zy.LJ) && this.LJFF == c02zy.LJFF && this.LJI == c02zy.LJI && this.LJII == c02zy.LJII && this.LJIIIIZZ == c02zy.LJIIIIZZ && this.LJIIIZ == c02zy.LJIIIZ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LIZJ;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str = this.LIZLLL;
        int iHashCode = (i3 + (str == null ? 0 : str.hashCode())) * 31;
        UrlModel urlModel = this.LJ;
        int iHashCode2 = (iHashCode + (urlModel != null ? urlModel.hashCode() : 0)) * 31;
        long j4 = this.LJFF;
        int i4 = (iHashCode2 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.LJI;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.LJII;
        int i6 = (i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.LJIIIIZZ;
        long j8 = this.LJIIIZ;
        return ((i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31) + ((int) ((j8 >>> 32) ^ j8));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyFeedBubbleResource(activityId=");
        sb.append(this.LIZ);
        sb.append(", startTime=");
        sb.append(this.LIZIZ);
        sb.append(", endTime=");
        sb.append(this.LIZJ);
        sb.append(", text=");
        sb.append(this.LIZLLL);
        sb.append(", urlModel=");
        sb.append(this.LJ);
        sb.append(", totalShowCount=");
        sb.append(this.LJFF);
        sb.append(", timesPerPeriod=");
        sb.append(this.LJI);
        sb.append(", dayCountPerPeriod=");
        sb.append(this.LJII);
        sb.append(", showTimesPerDay=");
        sb.append(this.LJIIIIZZ);
        sb.append(", showDelayTimes=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C02ZY() {
        this(0L, 0L, 0L, "", null, 0L, 0L, 0L, 0L, 0L);
    }

    public C02ZY(long j, long j2, long j3, String str, UrlModel urlModel, long j4, long j5, long j6, long j7, long j8) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = str;
        this.LJ = urlModel;
        this.LJFF = j4;
        this.LJI = j5;
        this.LJII = j6;
        this.LJIIIIZZ = j7;
        this.LJIIIZ = j8;
    }
}
