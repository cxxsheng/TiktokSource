package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zWy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903730zWy {

    @SerializedName("poi_smart_companion_enable")
    public final boolean LIZ;

    @SerializedName("poi_pitaya_enable")
    public final boolean LIZIZ;

    @SerializedName("poi_evening_peak_enable")
    public final boolean LIZJ;

    @SerializedName("poi_anchor_type_list")
    public final List<Integer> LIZLLL;

    @SerializedName("poi_backend_type_list")
    public final List<String> LJ;

    @SerializedName("poi_enter_from_list")
    public final List<String> LJFF;

    @SerializedName("poi_public_type_list")
    public final List<String> LJI;

    @SerializedName("poi_smart_enable")
    public final boolean LJII;

    @SerializedName("poi_smart_preload_switch")
    public final int LJIIIIZZ;

    @SerializedName("poi_smart_preload_api_valid_time")
    public final long LJIIIZ;

    @SerializedName("poi_preload_new_config")
    public final C01Y1 LJIIJ;

    @SerializedName("poi_local_life_pitaya_name")
    public final String LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1903730zWy)) {
            return false;
        }
        C1903730zWy c1903730zWy = (C1903730zWy) obj;
        return this.LIZ == c1903730zWy.LIZ && this.LIZIZ == c1903730zWy.LIZIZ && this.LIZJ == c1903730zWy.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1903730zWy.LIZLLL) && Intrinsics.areEqual(this.LJ, c1903730zWy.LJ) && Intrinsics.areEqual(this.LJFF, c1903730zWy.LJFF) && Intrinsics.areEqual(this.LJI, c1903730zWy.LJI) && this.LJII == c1903730zWy.LJII && this.LJIIIIZZ == c1903730zWy.LJIIIIZZ && this.LJIIIZ == c1903730zWy.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1903730zWy.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1903730zWy.LJIIJJI);
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        List<Integer> list = this.LIZLLL;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LJ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.LJI;
        int iHashCode4 = (((((iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ) * 31;
        long j = this.LJIIIZ;
        int i2 = (iHashCode4 + ((int) (j ^ (j >>> 32)))) * 31;
        C01Y1 c01y1 = this.LJIIJ;
        int iHashCode5 = (i2 + (c01y1 == null ? 0 : c01y1.hashCode())) * 31;
        String str = this.LJIIJJI;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "PreloadConfig(companionEnable=" + this.LIZ + ", piTayaEnable=" + this.LIZIZ + ", eveningPeakEnable=" + this.LIZJ + ", anchorTypeList=" + this.LIZLLL + ", backendTypeList=" + this.LJ + ", enterFromList=" + this.LJFF + ", publicTypeList=" + this.LJI + ", smartEnable=" + this.LJII + ", preloadSwitch=" + this.LJIIIIZZ + ", apiValidTime=" + this.LJIIIZ + ", preloadNewConfig=" + this.LJIIJ + ", localLifePitayaName=" + this.LJIIJJI + ')';
    }

    public final List<Integer> LIZ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        return this.LJIIIZ;
    }

    public final List<String> LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final List<String> LJ() {
        return this.LJFF;
    }

    public final boolean LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LJIIJJI;
    }

    public final boolean LJII() {
        return this.LIZIZ;
    }

    public final C01Y1 LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final int LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public final List<String> LJIIJ() {
        return this.LJI;
    }

    public final boolean LJIIJJI() {
        return this.LJII;
    }

    public C1903730zWy() {
        this(false, false, false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), false, 0, 0L, null, "");
    }

    public C1903730zWy(boolean z, boolean z2, boolean z3, List<Integer> list, List<String> list2, List<String> list3, List<String> list4, boolean z4, int i, long j, C01Y1 c01y1, String str) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = list;
        this.LJ = list2;
        this.LJFF = list3;
        this.LJI = list4;
        this.LJII = z4;
        this.LJIIIIZZ = i;
        this.LJIIIZ = j;
        this.LJIIJ = c01y1;
        this.LJIIJJI = str;
    }
}
