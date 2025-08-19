package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ai, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19244110Ai {

    @SerializedName("left_icon")
    public final Integer LIZ;

    @SerializedName("left_icon_string")
    public final String LIZIZ;

    @SerializedName("left_icon_tint_color")
    public Integer LIZJ;

    @SerializedName("right_icon")
    public final Integer LIZLLL;

    @SerializedName("right_icon_string")
    public final String LJ;

    @SerializedName("right_icon_tint_color")
    public Integer LJFF;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJI;

    @SerializedName("title_color")
    public Integer LJII;

    @SerializedName("title_color_night")
    public final Integer LJIIIIZZ;

    @SerializedName("has_background")
    public final Boolean LJIIIZ;

    @SerializedName("has_change_btn")
    public final Boolean LJIIJ;

    @SerializedName("title_size")
    public ArrayList<Float> LJIIJJI;

    @SerializedName("icon_size")
    public final Pair<Integer, Integer> LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19244110Ai)) {
            return false;
        }
        C19244110Ai c19244110Ai = (C19244110Ai) obj;
        return Intrinsics.areEqual(this.LIZ, c19244110Ai.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19244110Ai.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19244110Ai.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19244110Ai.LIZLLL) && Intrinsics.areEqual(this.LJ, c19244110Ai.LJ) && Intrinsics.areEqual(this.LJFF, c19244110Ai.LJFF) && Intrinsics.areEqual(this.LJI, c19244110Ai.LJI) && Intrinsics.areEqual(this.LJII, c19244110Ai.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19244110Ai.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19244110Ai.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19244110Ai.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c19244110Ai.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c19244110Ai.LJIIL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Boolean bool = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        ArrayList<Float> arrayList = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        Pair<Integer, Integer> pair = this.LJIIL;
        return iHashCode12 + (pair != null ? pair.hashCode() : 0);
    }

    public final String toString() {
        return "UI(leftIcon=" + this.LIZ + ", leftIconString=" + this.LIZIZ + ", leftIconTintColor=" + this.LIZJ + ", rightIcon=" + this.LIZLLL + ", rightIconString=" + this.LJ + ", rightIconTintColor=" + this.LJFF + ", title=" + this.LJI + ", titleColor=" + this.LJII + ", titleColorNight=" + this.LJIIIIZZ + ", hasBackground=" + this.LJIIIZ + ", hasChangeBtn=" + this.LJIIJ + ", titleSizeConfig=" + this.LJIIJJI + ", iconSize=" + this.LJIIL + ')';
    }

    public final Boolean LIZ() {
        return this.LJIIIZ;
    }

    public final Boolean LIZIZ() {
        return this.LJIIJ;
    }

    public final Pair<Integer, Integer> LIZJ() {
        return this.LJIIL;
    }

    public final Integer LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final Integer LJFF() {
        return this.LIZJ;
    }

    public final Integer LJI() {
        return this.LIZLLL;
    }

    public final Integer LJII() {
        return this.LJFF;
    }

    public final String LJIIIIZZ() {
        return this.LJI;
    }

    public final Integer LJIIIZ() {
        return this.LJII;
    }

    public final Integer LJIIJ() {
        return this.LJIIIIZZ;
    }

    public final ArrayList<Float> LJIIL() {
        return this.LJIIJJI;
    }

    public final Float LJIIJJI() {
        Integer numLIZ = C814990VrK.LIZ();
        if (numLIZ != null) {
            int iIntValue = numLIZ.intValue();
            ArrayList<Float> arrayList = this.LJIIJJI;
            if (arrayList != null) {
                return arrayList.get(iIntValue);
            }
            return null;
        }
        return null;
    }

    public C19244110Ai() {
        this(null, null, null, null, null, null, null, null, null, Boolean.FALSE, Boolean.FALSE, null, new Pair(0, 0));
    }

    public final void LJIILIIL(Integer num) {
        this.LIZJ = num;
    }

    public final void LJIILJJIL(Integer num) {
        this.LJFF = num;
    }

    public final void LJIILL(Integer num) {
        this.LJII = num;
    }

    public final void LJIILLIIL(ArrayList<Float> arrayList) {
        this.LJIIJJI = arrayList;
    }

    public C19244110Ai(Integer num, String str, Integer num2, Integer num3, String str2, Integer num4, String str3, Integer num5, Integer num6, Boolean bool, Boolean bool2, ArrayList<Float> arrayList, Pair<Integer, Integer> pair) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = str2;
        this.LJFF = num4;
        this.LJI = str3;
        this.LJII = num5;
        this.LJIIIIZZ = num6;
        this.LJIIIZ = bool;
        this.LJIIJ = bool2;
        this.LJIIJJI = arrayList;
        this.LJIIL = pair;
    }
}
