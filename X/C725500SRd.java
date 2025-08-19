package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SRd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C725500SRd {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("panel")
    public final String LIZIZ;

    @SerializedName("hot_category")
    public final String LIZJ;

    @SerializedName("scene_effect_landing_category")
    public final String LIZLLL;

    @SerializedName("character_effect_landing_category")
    public final String LJ;

    @SerializedName("predownload_next_effect_count")
    public final int LJFF;

    @SerializedName("predownload_default_tab_effect_count")
    public final int LJI;

    @SerializedName("max_effect_count")
    public final int LJII;

    @SerializedName("max_effect_parallel_count")
    public final int LJIIIIZZ;

    @SerializedName("disable_internal_refresh")
    public final boolean LJIIIZ;

    @SerializedName("fix_pause_create_view")
    public final boolean LJIIJ;

    @SerializedName("fix_find_ready_anr")
    public final boolean LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C725500SRd)) {
            return false;
        }
        C725500SRd c725500SRd = (C725500SRd) obj;
        return this.LIZ == c725500SRd.LIZ && Intrinsics.areEqual(this.LIZIZ, c725500SRd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c725500SRd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c725500SRd.LIZLLL) && Intrinsics.areEqual(this.LJ, c725500SRd.LJ) && this.LJFF == c725500SRd.LJFF && this.LJI == c725500SRd.LJI && this.LJII == c725500SRd.LJII && this.LJIIIIZZ == c725500SRd.LJIIIIZZ && this.LJIIIZ == c725500SRd.LJIIIZ && this.LJIIJ == c725500SRd.LJIIJ && this.LJIIJJI == c725500SRd.LJIIJJI;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return ((((((((((((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237);
    }

    public final String toString() {
        return "ADVEditorEffectConfig(enable=" + this.LIZ + ", panel=" + this.LIZIZ + ", hotCategory=" + this.LIZJ + ", sceneEffectLadingCategory=" + this.LIZLLL + ", characterEffectLadingCategory=" + this.LJ + ", preDownloadNextEffectCount=" + this.LJFF + ", preDownloadDefaultTabEffectCount=" + this.LJI + ", maxEffectCount=" + this.LJII + ", maxEffectParallelCount=" + this.LJIIIIZZ + ", disableInternalRefresh=" + this.LJIIIZ + ", fixPauseCreateView=" + this.LJIIJ + ", fixFindReadComponentAnr=" + this.LJIIJJI + ')';
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LJIIIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LJIIJJI;
    }

    public final boolean LJ() {
        return this.LJIIJ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final int LJI() {
        return this.LJII;
    }

    public final int LJII() {
        return this.LJIIIIZZ;
    }

    public final String LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final int LJIIIZ() {
        return this.LJI;
    }

    public final int LJIIJ() {
        return this.LJFF;
    }

    public final String LJIIJJI() {
        return this.LIZLLL;
    }

    public C725500SRd() {
        this(false, "gaobiantexiao", "hot", "basis", "ins", 0, 0, 20, 5, true, true, true);
    }

    public C725500SRd(boolean z, String str, String str2, String str3, String str4, int i, int i2, int i3, int i4, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = i;
        this.LJI = i2;
        this.LJII = i3;
        this.LJIIIIZZ = i4;
        this.LJIIIZ = z2;
        this.LJIIJ = z3;
        this.LJIIJJI = z4;
    }
}
