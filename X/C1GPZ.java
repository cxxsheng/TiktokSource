package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GPZ, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GPZ {

    @SerializedName("token")
    public final String LIZ;

    @SerializedName("re_incentive_ad_exist")
    public final Boolean LIZIZ;

    @SerializedName("gold_count")
    public final Integer LIZJ;

    @SerializedName("gold_count_unit")
    public final String LIZLLL;

    @SerializedName("incentive_ad_from")
    public final String LJ;

    @SerializedName("re_incentive_ad_from")
    public final String LJFF;

    @SerializedName("task_id")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1GPZ)) {
            return false;
        }
        C1GPZ c1gpz = (C1GPZ) obj;
        return Intrinsics.areEqual(this.LIZ, c1gpz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1gpz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1gpz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1gpz.LIZLLL) && Intrinsics.areEqual(this.LJ, c1gpz.LJ) && Intrinsics.areEqual(this.LJFF, c1gpz.LJFF) && Intrinsics.areEqual(this.LJI, c1gpz.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdRewardData(token=");
        sb.append(this.LIZ);
        sb.append(", reIncentiveAdExist=");
        sb.append(this.LIZIZ);
        sb.append(", goldCount=");
        sb.append(this.LIZJ);
        sb.append(", goldCountUnit=");
        sb.append(this.LIZLLL);
        sb.append(", incentiveAdFrom=");
        sb.append(this.LJ);
        sb.append(", reIncentiveAdFrom=");
        sb.append(this.LJFF);
        sb.append(", taskId=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZJ() {
        return this.LIZIZ;
    }

    public C1GPZ() {
        this(null, null, null, null, null, null, null);
    }

    public C1GPZ(String str, Boolean bool, Integer num, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = bool;
        this.LIZJ = num;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
    }
}
