package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RiP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C707540RiP {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("optimize_touch")
    public final boolean LIZIZ;

    @SerializedName("optimize_long_press")
    public final boolean LIZJ;

    @SerializedName("optimize_scroll_direction")
    public final boolean LIZLLL;

    @SerializedName("entrance_block_list")
    public final List<String> LJ;

    @SerializedName("single_tap")
    public final List<String> LJFF;

    @SerializedName("long_press")
    public final List<String> LJI;

    @SerializedName("double_tap")
    public final List<String> LJII;

    @SerializedName("swipe_drag_mix_left")
    public final List<String> LJIIIIZZ;

    @SerializedName("swipe_drag_mix_right")
    public final List<String> LJIIIZ;

    @SerializedName("swipe_drag_mix_up")
    public final List<String> LJIIJ;

    @SerializedName("swipe_drag_mix_down")
    public final List<String> LJIIJJI;

    @SerializedName("rotation")
    public final List<String> LJIIL;

    @SerializedName("scale")
    public final List<String> LJIILIIL;

    @SerializedName("consumer_config")
    public final C707530RiO LJIILJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C707540RiP)) {
            return false;
        }
        C707540RiP c707540RiP = (C707540RiP) obj;
        return this.LIZ == c707540RiP.LIZ && this.LIZIZ == c707540RiP.LIZIZ && this.LIZJ == c707540RiP.LIZJ && this.LIZLLL == c707540RiP.LIZLLL && Intrinsics.areEqual(this.LJ, c707540RiP.LJ) && Intrinsics.areEqual(this.LJFF, c707540RiP.LJFF) && Intrinsics.areEqual(this.LJI, c707540RiP.LJI) && Intrinsics.areEqual(this.LJII, c707540RiP.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c707540RiP.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c707540RiP.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c707540RiP.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c707540RiP.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c707540RiP.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c707540RiP.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c707540RiP.LJIILJJIL);
    }

    public final int hashCode() {
        int i = (((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        List<String> list = this.LJ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LJFF;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LJI;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.LJII;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<String> list5 = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<String> list6 = this.LJIIIZ;
        int iHashCode6 = (iHashCode5 + (list6 == null ? 0 : list6.hashCode())) * 31;
        List<String> list7 = this.LJIIJ;
        int iHashCode7 = (iHashCode6 + (list7 == null ? 0 : list7.hashCode())) * 31;
        List<String> list8 = this.LJIIJJI;
        int iHashCode8 = (iHashCode7 + (list8 == null ? 0 : list8.hashCode())) * 31;
        List<String> list9 = this.LJIIL;
        int iHashCode9 = (iHashCode8 + (list9 == null ? 0 : list9.hashCode())) * 31;
        List<String> list10 = this.LJIILIIL;
        int iHashCode10 = (iHashCode9 + (list10 == null ? 0 : list10.hashCode())) * 31;
        C707530RiO c707530RiO = this.LJIILJJIL;
        return iHashCode10 + (c707530RiO != null ? c707530RiO.hashCode() : 0);
    }

    public final String toString() {
        return "GestureOptimizeConfig(enable=" + this.LIZ + ", optimizeTouch=" + this.LIZIZ + ", optimizeLongPress=" + this.LIZJ + ", distinguishScrollDirection=" + this.LIZLLL + ", shootWayBlockList=" + this.LJ + ", singleTapList=" + this.LJFF + ", longTapList=" + this.LJI + ", doubleTapList=" + this.LJII + ", dragLeft=" + this.LJIIIIZZ + ", dragRight=" + this.LJIIIZ + ", dragUp=" + this.LJIIJ + ", dragDown=" + this.LJIIJJI + ", rotationList=" + this.LJIIL + ", scaleList=" + this.LJIILIIL + ", config=" + this.LJIILJJIL + ')';
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public final C707530RiO LJI() {
        return this.LJIILJJIL;
    }

    public final List<String> LJII() {
        return this.LJ;
    }

    public final List<String> LIZ() {
        if (this.LIZ) {
            return this.LJII;
        }
        return null;
    }

    public final List<String> LIZIZ() {
        if (this.LIZ) {
            return this.LJIIJJI;
        }
        return null;
    }

    public final List<String> LIZJ() {
        if (this.LIZ) {
            return this.LJIIIIZZ;
        }
        return null;
    }

    public final List<String> LIZLLL() {
        if (this.LIZ) {
            return this.LJIIIZ;
        }
        return null;
    }

    public final List<String> LJ() {
        if (this.LIZ) {
            return this.LJIIJ;
        }
        return null;
    }

    public final List<String> LJIIIIZZ() {
        if (this.LIZ) {
            return this.LJI;
        }
        return null;
    }

    public final boolean LJIIIZ() {
        if (this.LIZ && this.LIZJ) {
            return true;
        }
        return false;
    }

    public final boolean LJIIJ() {
        if (this.LIZ && this.LIZIZ) {
            return true;
        }
        return false;
    }

    public final List<String> LJIIJJI() {
        if (this.LIZ) {
            return this.LJIIL;
        }
        return null;
    }

    public final List<String> LJIIL() {
        if (this.LIZ) {
            return this.LJIIL;
        }
        return null;
    }

    public final List<String> LJIILIIL() {
        if (this.LIZ) {
            return this.LJFF;
        }
        return null;
    }

    public C707540RiP() {
        this(false, true, true, true, null, null, null, null, null, null, null, null, null, null, new C707530RiO(new C698220RKf(false, false), new C698220RKf(false, false), new C698220RKf(false, false), new C698220RKf(false, false), new C698220RKf(false, false), new C698220RKf(false, false)));
    }

    public C707540RiP(boolean z, boolean z2, boolean z3, boolean z4, List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, List<String> list6, List<String> list7, List<String> list8, List<String> list9, List<String> list10, C707530RiO c707530RiO) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = list;
        this.LJFF = list2;
        this.LJI = list3;
        this.LJII = list4;
        this.LJIIIIZZ = list5;
        this.LJIIIZ = list6;
        this.LJIIJ = list7;
        this.LJIIJJI = list8;
        this.LJIIL = list9;
        this.LJIILIIL = list10;
        this.LJIILJJIL = c707530RiO;
    }
}
