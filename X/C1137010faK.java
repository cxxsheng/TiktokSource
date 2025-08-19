package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0faK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137010faK {

    @SerializedName("limit_times")
    public final Integer LIZ;

    @SerializedName("can_show")
    public final Boolean LIZIZ;

    @SerializedName("show_times")
    public final Integer LIZJ;

    @SerializedName("show_guide_play_time")
    public final Integer LIZLLL;

    @SerializedName("guide_type")
    public final C536401wF LJ;

    @SerializedName("task_id")
    public final String LJFF;

    @SerializedName("task_name")
    public final String LJI;

    @SerializedName("challenge_task_key")
    public final String LJII;

    @SerializedName("shoot_way")
    public final String LJIIIIZZ;

    @SerializedName("activity_extra_json")
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1137010faK)) {
            return false;
        }
        C1137010faK c1137010faK = (C1137010faK) obj;
        return Intrinsics.areEqual(this.LIZ, c1137010faK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1137010faK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1137010faK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1137010faK.LIZLLL) && Intrinsics.areEqual(this.LJ, c1137010faK.LJ) && Intrinsics.areEqual(this.LJFF, c1137010faK.LJFF) && Intrinsics.areEqual(this.LJI, c1137010faK.LJI) && Intrinsics.areEqual(this.LJII, c1137010faK.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1137010faK.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1137010faK.LJIIIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        C536401wF c536401wF = this.LJ;
        int iHashCode5 = (iHashCode4 + (c536401wF == null ? 0 : c536401wF.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIZ;
        return iHashCode9 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabBarGuideInfo(limitTimes=");
        sb.append(this.LIZ);
        sb.append(", canShow=");
        sb.append(this.LIZIZ);
        sb.append(", showTimes=");
        sb.append(this.LIZJ);
        sb.append(", showGuidePlayTimeS=");
        sb.append(this.LIZLLL);
        sb.append(", guideType=");
        sb.append(this.LJ);
        sb.append(", taskId=");
        sb.append(this.LJFF);
        sb.append(", taskName=");
        sb.append(this.LJI);
        sb.append(", challengeTaskKey=");
        sb.append(this.LJII);
        sb.append(", shootWay=");
        sb.append(this.LJIIIIZZ);
        sb.append(", activityExtraJson=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C1137010faK() {
        this(0, Boolean.FALSE, 0, 3, null, null, null, null, null, null);
    }

    public C1137010faK(Integer num, Boolean bool, Integer num2, Integer num3, C536401wF c536401wF, String str, String str2, String str3, String str4, String str5) {
        this.LIZ = num;
        this.LIZIZ = bool;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = c536401wF;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = str3;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = str5;
    }
}
