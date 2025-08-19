package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10AH, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10AH {

    @SerializedName("title_size_config")
    public final ArrayList<Float> LIZ;

    @SerializedName("button_text_size_config")
    public final ArrayList<Float> LIZIZ;

    @SerializedName("columns")
    public final ArrayList<Integer> LIZJ;

    @SerializedName("max_rows")
    public final ArrayList<Integer> LIZLLL;

    @SerializedName("button_title_color")
    public final Integer LJ;

    @SerializedName("left_icon_tint_color")
    public final Integer LJFF;

    @SerializedName("right_icon_tint_color")
    public final Integer LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10AH)) {
            return false;
        }
        C10AH c10ah = (C10AH) obj;
        return Intrinsics.areEqual(this.LIZ, c10ah.LIZ) && Intrinsics.areEqual(this.LIZIZ, c10ah.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c10ah.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c10ah.LIZLLL) && Intrinsics.areEqual(this.LJ, c10ah.LJ) && Intrinsics.areEqual(this.LJFF, c10ah.LJFF) && Intrinsics.areEqual(this.LJI, c10ah.LJI);
    }

    public final int hashCode() {
        ArrayList<Float> arrayList = this.LIZ;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        ArrayList<Float> arrayList2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        ArrayList<Integer> arrayList3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (arrayList3 == null ? 0 : arrayList3.hashCode())) * 31;
        ArrayList<Integer> arrayList4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (arrayList4 == null ? 0 : arrayList4.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJI;
        return iHashCode6 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SectionGridConfig(titleSizeConfig=");
        sb.append(this.LIZ);
        sb.append(", buttonTextSizeConfig=");
        sb.append(this.LIZIZ);
        sb.append(", columns=");
        sb.append(this.LIZJ);
        sb.append(", maxRows=");
        sb.append(this.LIZLLL);
        sb.append(", buttonTitleColor=");
        sb.append(this.LJ);
        sb.append(", leftIconTintColor=");
        sb.append(this.LJFF);
        sb.append(", rightIconTintColor=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<Float> LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZLLL() {
        return this.LJFF;
    }

    public final Integer LJFF() {
        return this.LJI;
    }

    public C10AH() {
        this(null, null, null, null, null, null, null);
    }

    public final Integer LIZJ() {
        Integer numLIZ = C814990VrK.LIZ();
        if (numLIZ != null) {
            int iIntValue = numLIZ.intValue();
            ArrayList<Integer> arrayList = this.LIZJ;
            if (arrayList != null) {
                return arrayList.get(iIntValue);
            }
            return null;
        }
        return null;
    }

    public final Integer LJ() {
        Integer numLIZ = C814990VrK.LIZ();
        if (numLIZ != null) {
            int iIntValue = numLIZ.intValue();
            ArrayList<Integer> arrayList = this.LIZLLL;
            if (arrayList != null) {
                return arrayList.get(iIntValue);
            }
            return null;
        }
        return null;
    }

    public final Float LJI() {
        Integer numLIZ = C814990VrK.LIZ();
        if (numLIZ != null) {
            int iIntValue = numLIZ.intValue();
            ArrayList<Float> arrayList = this.LIZ;
            if (arrayList != null) {
                return arrayList.get(iIntValue);
            }
            return null;
        }
        return null;
    }

    public C10AH(ArrayList<Float> arrayList, ArrayList<Float> arrayList2, ArrayList<Integer> arrayList3, ArrayList<Integer> arrayList4, Integer num, Integer num2, Integer num3) {
        this.LIZ = arrayList;
        this.LIZIZ = arrayList2;
        this.LIZJ = arrayList3;
        this.LIZLLL = arrayList4;
        this.LJ = num;
        this.LJFF = num2;
        this.LJI = num3;
    }
}
