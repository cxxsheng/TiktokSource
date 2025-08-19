package X;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14W4, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14W4 {

    @SerializedName("enable_dtrait")
    public final boolean LIZ;

    @SerializedName("enable_loader")
    public final boolean LIZIZ;

    @SerializedName("enable_parallel_stream")
    public final boolean LIZJ;

    @SerializedName("risk_type")
    public final int LIZLLL;

    @SerializedName("time_out")
    public final int LJ;

    @SerializedName("allow_list")
    public final List<String> LJFF;

    @SerializedName("dtrait_white_list")
    public final List<String> LJI;

    @SerializedName("dTrait_event_simple_percent")
    public final int LJII;

    @SerializedName("high_risk_exact_list")
    public final List<String> LJIIIIZZ;

    @SerializedName("low_risk_exact_list")
    public final List<String> LJIIIZ;

    @SerializedName("high_risk_prefix_list")
    public final List<String> LJIIJ;

    @SerializedName("low_risk_prefix_list")
    public final List<String> LJIIJJI;

    @SerializedName("exact_high_dtrait_timeout_json")
    public final HashMap<String, Integer> LJIIL;

    @SerializedName("exact_low_dtrait_timeout_json")
    public final HashMap<String, Integer> LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14W4)) {
            return false;
        }
        C14W4 c14w4 = (C14W4) obj;
        return this.LIZ == c14w4.LIZ && this.LIZIZ == c14w4.LIZIZ && this.LIZJ == c14w4.LIZJ && this.LIZLLL == c14w4.LIZLLL && this.LJ == c14w4.LJ && Intrinsics.areEqual(this.LJFF, c14w4.LJFF) && Intrinsics.areEqual(this.LJI, c14w4.LJI) && this.LJII == c14w4.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c14w4.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c14w4.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c14w4.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c14w4.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c14w4.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c14w4.LJIILIIL);
    }

    public final int hashCode() {
        int i = (((((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        List<String> list = this.LJFF;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LJI;
        int iHashCode2 = (((iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31) + this.LJII) * 31;
        List<String> list3 = this.LJIIIIZZ;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.LJIIIZ;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<String> list5 = this.LJIIJ;
        int iHashCode5 = (iHashCode4 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<String> list6 = this.LJIIJJI;
        int iHashCode6 = (iHashCode5 + (list6 == null ? 0 : list6.hashCode())) * 31;
        HashMap<String, Integer> map = this.LJIIL;
        int iHashCode7 = (iHashCode6 + (map == null ? 0 : map.hashCode())) * 31;
        HashMap<String, Integer> map2 = this.LJIILIIL;
        return iHashCode7 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        return "DTraitExperimentData(enableDTrait=" + this.LIZ + ", enableLoader=" + this.LIZIZ + ", enableParallelStream=" + this.LIZJ + ", riskType=" + this.LIZLLL + ", timeOut=" + this.LJ + ", allowList=" + this.LJFF + ", dtraitWhiteList=" + this.LJI + ", dTraitEventSimplePercent=" + this.LJII + ", highRiskExactList=" + this.LJIIIIZZ + ", lowRiskExactList=" + this.LJIIIZ + ", highRiskPrefixList=" + this.LJIIJ + ", lowRiskPrefixList=" + this.LJIIJJI + ", exactHighDtraitTimeoutJson=" + this.LJIIL + ", exactLowDtraitTimeoutJson=" + this.LJIILIIL + ')';
    }

    public final List<String> LIZ() {
        return this.LJFF;
    }

    public final int LIZIZ() {
        return this.LJII;
    }

    public final List<String> LIZJ() {
        return this.LJI;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public final HashMap<String, Integer> LJFF() {
        return this.LJIIL;
    }

    public final HashMap<String, Integer> LJI() {
        return this.LJIILIIL;
    }

    public final List<String> LJII() {
        return this.LJIIIIZZ;
    }

    public final List<String> LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final List<String> LJIIIZ() {
        return this.LJIIIZ;
    }

    public final List<String> LJIIJ() {
        return this.LJIIJJI;
    }

    public final int LJIIJJI() {
        return this.LJ;
    }

    public C14W4() {
        this(true, true, true, 0, 10, null, null, 100, null, null, null, null, null, null);
    }

    public C14W4(boolean z, boolean z2, boolean z3, int i, int i2, List<String> list, List<String> list2, int i3, List<String> list3, List<String> list4, List<String> list5, List<String> list6, HashMap<String, Integer> map, HashMap<String, Integer> map2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = list;
        this.LJI = list2;
        this.LJII = i3;
        this.LJIIIIZZ = list3;
        this.LJIIIZ = list4;
        this.LJIIJ = list5;
        this.LJIIJJI = list6;
        this.LJIIL = map;
        this.LJIILIIL = map2;
    }
}
