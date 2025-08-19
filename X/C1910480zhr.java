package X;

import com.bytedance.ies.ugc.aweme.dito.data.ChildViewStick;
import com.bytedance.locallife.aweme.groupon.container.api.model.GrouponColumn;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zhr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1910480zhr {

    @SerializedName("floatGravity")
    public final String LIZ;

    @SerializedName("backgroundColor")
    public final String LIZIZ;

    @SerializedName("nodeBackgroundColor")
    public final String LIZJ;

    @SerializedName("margin")
    public final List<Float> LIZLLL;

    @SerializedName("padding")
    public final List<Float> LJ;

    @SerializedName("radius")
    public final List<Float> LJFF;

    @SerializedName("border")
    public final String LJI;

    @SerializedName("imageUrl")
    public final String LJII;

    @SerializedName("linearGradient")
    public final String LJIIIIZZ;

    @SerializedName("presetHeight")
    public final Object LJIIIZ;

    @SerializedName("isComponentStick")
    public boolean LJIIJ;

    @SerializedName("isChildViewStick")
    public final ChildViewStick LJIIJJI;

    @SerializedName("column")
    public final int LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1910480zhr)) {
            return false;
        }
        C1910480zhr c1910480zhr = (C1910480zhr) obj;
        return Intrinsics.areEqual(this.LIZ, c1910480zhr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1910480zhr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1910480zhr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1910480zhr.LIZLLL) && Intrinsics.areEqual(this.LJ, c1910480zhr.LJ) && Intrinsics.areEqual(this.LJFF, c1910480zhr.LJFF) && Intrinsics.areEqual(this.LJI, c1910480zhr.LJI) && Intrinsics.areEqual(this.LJII, c1910480zhr.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1910480zhr.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1910480zhr.LJIIIZ) && this.LJIIJ == c1910480zhr.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1910480zhr.LJIIJJI) && this.LJIIL == c1910480zhr.LJIIL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<Float> list = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<Float> list2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Float> list3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Object obj = this.LJIIIZ;
        int iHashCode10 = (((iHashCode9 + (obj == null ? 0 : obj.hashCode())) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31;
        ChildViewStick childViewStick = this.LJIIJJI;
        return ((iHashCode10 + (childViewStick != null ? childViewStick.hashCode() : 0)) * 31) + this.LJIIL;
    }

    public final String toString() {
        return "GrouponStyle(floatGravity=" + this.LIZ + ", backgroundColor=" + this.LIZIZ + ", nodeBackgroundColor=" + this.LIZJ + ", margin=" + this.LIZLLL + ", padding=" + this.LJ + ", cornerRadius=" + this.LJFF + ", border=" + this.LJI + ", imageUrl=" + this.LJII + ", linearGradient=" + this.LJIIIIZZ + ", presetHeight=" + this.LJIIIZ + ", componentStick=" + this.LJIIJ + ", childViewStick=" + this.LJIIJJI + ", column=" + this.LJIIL + ')';
    }

    public final int LIZ() {
        return this.LJIIL;
    }

    public final List<Float> LIZIZ() {
        return this.LIZLLL;
    }

    public final Object LIZJ() {
        return this.LJIIIZ;
    }

    public C1910480zhr() {
        this(null, null, null, null, null, null, null, null, null, null, false, null, GrouponColumn.DUAL.getValue());
    }

    public C1910480zhr(String str, String str2, String str3, List<Float> list, List<Float> list2, List<Float> list3, String str4, String str5, String str6, Object obj, boolean z, ChildViewStick childViewStick, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = list;
        this.LJ = list2;
        this.LJFF = list3;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = obj;
        this.LJIIJ = z;
        this.LJIIJJI = childViewStick;
        this.LJIIL = i;
    }
}
