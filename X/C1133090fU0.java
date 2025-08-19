package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fU0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133090fU0 {

    @SerializedName("position")
    public Integer LIZ;

    @SerializedName("reward_type")
    public Integer LIZIZ;

    @SerializedName("initial_number")
    public Integer LIZJ;

    @SerializedName("final_number")
    public Integer LIZLLL;

    @SerializedName("font_name")
    public String LJ;

    @SerializedName("text_color")
    public String LJFF;

    @SerializedName("need_bold")
    public Boolean LJI;

    @SerializedName("text_size")
    public Integer LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1133090fU0)) {
            return false;
        }
        C1133090fU0 c1133090fU0 = (C1133090fU0) obj;
        return Intrinsics.areEqual(this.LIZ, c1133090fU0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1133090fU0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1133090fU0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1133090fU0.LIZLLL) && Intrinsics.areEqual(this.LJ, c1133090fU0.LJ) && Intrinsics.areEqual(this.LJFF, c1133090fU0.LJFF) && Intrinsics.areEqual(this.LJI, c1133090fU0.LJI) && Intrinsics.areEqual(this.LJII, c1133090fU0.LJII);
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
        String str = this.LJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num5 = this.LJII;
        return iHashCode7 + (num5 != null ? num5.hashCode() : 0);
    }

    public final Integer LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final Boolean LIZLLL() {
        return this.LJI;
    }

    public final Integer LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final Integer LJI() {
        return this.LJII;
    }

    public C1133090fU0() {
        this(null, null, null, null, null, null, null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScrollNumber(templateTitle=");
        sb.append(this.LIZ);
        sb.append(", rewardType=");
        sb.append(this.LIZIZ);
        sb.append(", initialNumber=");
        sb.append(this.LIZJ);
        sb.append(", finalNumber=");
        sb.append(this.LIZLLL);
        sb.append(", fontName=");
        sb.append(this.LJ);
        sb.append(", textColor=");
        sb.append(this.LJFF);
        sb.append(", needBold=");
        sb.append(this.LJI);
        sb.append(", textSize=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1133090fU0(Integer num, Integer num2, Integer num3, Integer num4, String str, String str2, Boolean bool, Integer num5) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = bool;
        this.LJII = num5;
    }
}
