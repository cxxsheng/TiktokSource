package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GPR, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GPR {

    @SerializedName("task_key")
    public final String LIZ;

    @SerializedName("task_id")
    public final Integer LIZIZ;

    @SerializedName("reward_amount")
    public final Integer LIZJ;

    @SerializedName("total_daily_count")
    public final Integer LIZLLL;

    @SerializedName("current_daily_count")
    public final Integer LJ;

    @SerializedName("display_interval_num")
    public final Integer LJFF;

    @SerializedName("display_position")
    public final Integer LJI;

    @SerializedName("exit_rules")
    public final C1918720zv9 LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1GPR)) {
            return false;
        }
        C1GPR c1gpr = (C1GPR) obj;
        return Intrinsics.areEqual(this.LIZ, c1gpr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1gpr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1gpr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1gpr.LIZLLL) && Intrinsics.areEqual(this.LJ, c1gpr.LJ) && Intrinsics.areEqual(this.LJFF, c1gpr.LJFF) && Intrinsics.areEqual(this.LJI, c1gpr.LJI) && Intrinsics.areEqual(this.LJII, c1gpr.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num6 == null ? 0 : num6.hashCode())) * 31;
        C1918720zv9 c1918720zv9 = this.LJII;
        return iHashCode7 + (c1918720zv9 != null ? c1918720zv9.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialGoldTaskResponse(taskKey=");
        sb.append(this.LIZ);
        sb.append(", taskId=");
        sb.append(this.LIZIZ);
        sb.append(", rewardAmount=");
        sb.append(this.LIZJ);
        sb.append(", totalDailyCount=");
        sb.append(this.LIZLLL);
        sb.append(", currentDailyCount=");
        sb.append(this.LJ);
        sb.append(", displayIntervalNum=");
        sb.append(this.LJFF);
        sb.append(", displayPosition=");
        sb.append(this.LJI);
        sb.append(", exitRules=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LJFF;
    }

    public final Integer LIZIZ() {
        return this.LJI;
    }

    public final C1918720zv9 LIZJ() {
        return this.LJII;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    public final Integer LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final Integer LJI() {
        return this.LIZLLL;
    }

    public C1GPR() {
        this(null, null, 100, 1, 0, 0, -1, null);
    }

    public C1GPR(String str, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, C1918720zv9 c1918720zv9) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = num4;
        this.LJFF = num5;
        this.LJI = num6;
        this.LJII = c1918720zv9;
    }
}
