package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0faL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137020faL {

    @SerializedName("limit_times")
    public final int LIZ;

    @SerializedName("can_show")
    public final boolean LIZIZ;

    @SerializedName("style")
    public final int LIZJ;

    @SerializedName("show_times")
    public final int LIZLLL;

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
        if (!(obj instanceof C1137020faL)) {
            return false;
        }
        C1137020faL c1137020faL = (C1137020faL) obj;
        return this.LIZ == c1137020faL.LIZ && this.LIZIZ == c1137020faL.LIZIZ && this.LIZJ == c1137020faL.LIZJ && this.LIZLLL == c1137020faL.LIZLLL && Intrinsics.areEqual(this.LJ, c1137020faL.LJ) && Intrinsics.areEqual(this.LJFF, c1137020faL.LJFF) && Intrinsics.areEqual(this.LJI, c1137020faL.LJI) && Intrinsics.areEqual(this.LJII, c1137020faL.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1137020faL.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1137020faL.LJIIIZ);
    }

    public final int hashCode() {
        int i = ((((((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        C536401wF c536401wF = this.LJ;
        int iHashCode = (i + (c536401wF == null ? 0 : c536401wF.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJII;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIZ;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideInfo(limitTimes=");
        sb.append(this.LIZ);
        sb.append(", canShow=");
        sb.append(this.LIZIZ);
        sb.append(", style=");
        sb.append(this.LIZJ);
        sb.append(", showTimes=");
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

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public C1137020faL() {
        this(0, false, 0, 0, null, null, null, null, null, null);
    }

    public C1137020faL(int i, boolean z, int i2, int i3, C536401wF c536401wF, String str, String str2, String str3, String str4, String str5) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = c536401wF;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = str3;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = str5;
    }
}
