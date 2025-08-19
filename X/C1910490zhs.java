package X;

import com.bytedance.ies.ugc.aweme.dito.data.ChildViewStick;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zhs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1910490zhs {

    @SerializedName("floatGravity")
    public final String LIZ;

    @SerializedName("backgroundColor")
    public final String LIZIZ;

    @SerializedName("nodeBackgroundColor")
    public final String LIZJ;

    @SerializedName("margin")
    public final List<Float> LIZLLL;

    @SerializedName("padding")
    public final List<Integer> LJ;

    @SerializedName("radius")
    public final List<Integer> LJFF;

    @SerializedName("border")
    public final String LJI;

    @SerializedName("imageUrl")
    public final String LJII;

    @SerializedName("linearGradient")
    public final String LJIIIIZZ;

    @SerializedName("presetHeight")
    public final Integer LJIIIZ;

    @SerializedName("isComponentStick")
    public boolean LJIIJ;

    @SerializedName("isChildViewStick")
    public final ChildViewStick LJIIJJI;

    @SerializedName("column")
    public final Integer LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1910490zhs)) {
            return false;
        }
        C1910490zhs c1910490zhs = (C1910490zhs) obj;
        return Intrinsics.areEqual(this.LIZ, c1910490zhs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1910490zhs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1910490zhs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1910490zhs.LIZLLL) && Intrinsics.areEqual(this.LJ, c1910490zhs.LJ) && Intrinsics.areEqual(this.LJFF, c1910490zhs.LJFF) && Intrinsics.areEqual(this.LJI, c1910490zhs.LJI) && Intrinsics.areEqual(this.LJII, c1910490zhs.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1910490zhs.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1910490zhs.LJIIIZ) && this.LJIIJ == c1910490zhs.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1910490zhs.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1910490zhs.LJIIL);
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
        List<Integer> list2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.LJIIIZ;
        int iHashCode10 = (((iHashCode9 + (num == null ? 0 : num.hashCode())) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31;
        ChildViewStick childViewStick = this.LJIIJJI;
        int iHashCode11 = (iHashCode10 + (childViewStick == null ? 0 : childViewStick.hashCode())) * 31;
        Integer num2 = this.LJIIL;
        return iHashCode11 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "GuessLikeStyle(floatGravity=" + this.LIZ + ", backgroundColor=" + this.LIZIZ + ", nodeBackgroundColor=" + this.LIZJ + ", margin=" + this.LIZLLL + ", padding=" + this.LJ + ", cornerRadius=" + this.LJFF + ", border=" + this.LJI + ", imageUrl=" + this.LJII + ", linearGradient=" + this.LJIIIIZZ + ", presetHeight=" + this.LJIIIZ + ", componentStick=" + this.LJIIJ + ", childViewStick=" + this.LJIIJJI + ", column=" + this.LJIIL + ')';
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LJIIL;
    }

    public final List<Float> LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LJIIIZ;
    }

    public C1910490zhs() {
        this(null, null, null, null, null, null, null, null, null, null, false, null, null);
    }

    public C1910490zhs(String str, String str2, String str3, List<Float> list, List<Integer> list2, List<Integer> list3, String str4, String str5, String str6, Integer num, boolean z, ChildViewStick childViewStick, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = list;
        this.LJ = list2;
        this.LJFF = list3;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = num;
        this.LJIIJ = z;
        this.LJIIJJI = childViewStick;
        this.LJIIL = num2;
    }
}
