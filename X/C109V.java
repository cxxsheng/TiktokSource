package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.109V, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C109V {

    @SerializedName("main_title_size_config")
    public final ArrayList<Float> LIZ;

    @SerializedName("sub_title_size_config")
    public final ArrayList<Float> LIZIZ;

    @SerializedName("columns")
    public final ArrayList<Integer> LIZJ;

    @SerializedName("rows")
    public final ArrayList<Integer> LIZLLL;

    @SerializedName("height_percent")
    public final Float LJ;

    @SerializedName("title_row")
    public final Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C109V)) {
            return false;
        }
        C109V c109v = (C109V) obj;
        return Intrinsics.areEqual(this.LIZ, c109v.LIZ) && Intrinsics.areEqual(this.LIZIZ, c109v.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c109v.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c109v.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c109v.LJ) && Intrinsics.areEqual(this.LJFF, c109v.LJFF);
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
        Float f = this.LJ;
        int iHashCode5 = (iHashCode4 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num = this.LJFF;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardGridConfig(mainTitleSizeConfig=");
        sb.append(this.LIZ);
        sb.append(", subTitleSizeConfig=");
        sb.append(this.LIZIZ);
        sb.append(", columns=");
        sb.append(this.LIZJ);
        sb.append(", rows=");
        sb.append(this.LIZLLL);
        sb.append(", heightPercent=");
        sb.append(this.LJ);
        sb.append(", titleRow=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<Integer> LIZIZ() {
        return this.LIZJ;
    }

    public final Float LIZJ() {
        return this.LJ;
    }

    public final Integer LJFF() {
        return this.LJFF;
    }

    public C109V() {
        this(null, null, null, null, null, 1);
    }

    public final Integer LIZ() {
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

    public final Float LIZLLL() {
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

    public final Float LJ() {
        Integer numLIZ = C814990VrK.LIZ();
        if (numLIZ != null) {
            int iIntValue = numLIZ.intValue();
            ArrayList<Float> arrayList = this.LIZIZ;
            if (arrayList != null) {
                return arrayList.get(iIntValue);
            }
            return null;
        }
        return null;
    }

    public C109V(ArrayList<Float> arrayList, ArrayList<Float> arrayList2, ArrayList<Integer> arrayList3, ArrayList<Integer> arrayList4, Float f, Integer num) {
        this.LIZ = arrayList;
        this.LIZIZ = arrayList2;
        this.LIZJ = arrayList3;
        this.LIZLLL = arrayList4;
        this.LJ = f;
        this.LJFF = num;
    }
}
