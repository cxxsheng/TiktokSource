package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ffb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1140280ffb {

    @SerializedName("task_id")
    public int LIZ;

    @SerializedName("is_today_completed")
    public boolean LIZIZ;

    @SerializedName("total_times")
    public long LIZJ;

    @SerializedName("current_times")
    public long LIZLLL;

    @SerializedName("reward_info")
    public C537001wL LJ;

    @SerializedName("incentive_button_text")
    public String LJFF;

    @SerializedName("req_unique_id")
    public String LJI;

    @SerializedName("task_key")
    public String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1140280ffb)) {
            return false;
        }
        C1140280ffb c1140280ffb = (C1140280ffb) obj;
        return this.LIZ == c1140280ffb.LIZ && this.LIZIZ == c1140280ffb.LIZIZ && this.LIZJ == c1140280ffb.LIZJ && this.LIZLLL == c1140280ffb.LIZLLL && Intrinsics.areEqual(this.LJ, c1140280ffb.LJ) && Intrinsics.areEqual(this.LJFF, c1140280ffb.LJFF) && Intrinsics.areEqual(this.LJI, c1140280ffb.LJI) && Intrinsics.areEqual(this.LJII, c1140280ffb.LJII);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        int i2 = this.LIZIZ ? 1231 : 1237;
        long j = this.LIZJ;
        int i3 = (((i + i2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        int i4 = (i3 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        C537001wL c537001wL = this.LJ;
        int iHashCode = (i4 + (c537001wL == null ? 0 : c537001wL.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJII;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OriginalTaskInfo(taskId=");
        sb.append(this.LIZ);
        sb.append(", isTodayCompleted=");
        sb.append(this.LIZIZ);
        sb.append(", totalTimes=");
        sb.append(this.LIZJ);
        sb.append(", currentTimes=");
        sb.append(this.LIZLLL);
        sb.append(", rewardInfo=");
        sb.append(this.LJ);
        sb.append(", incentiveButtonText=");
        sb.append(this.LJFF);
        sb.append(", reqUniqueId=");
        sb.append(this.LJI);
        sb.append(", taskKey=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1140280ffb() {
        this(0, false, 0L, 0L, null, null, null, "");
    }

    public C1140280ffb(int i, boolean z, long j, long j2, C537001wL c537001wL, String str, String str2, String str3) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = c537001wL;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = str3;
    }
}
