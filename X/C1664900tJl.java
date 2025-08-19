package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tJl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1664900tJl {

    @SerializedName("style")
    public final int LIZ;

    @SerializedName("calculate_height_for_up_down")
    public final int LIZIZ;

    @SerializedName("min_sat_up")
    public final float LIZJ;

    @SerializedName("max_sat_up")
    public final float LIZLLL;

    @SerializedName("min_bri_up")
    public final float LJ;

    @SerializedName("max_bri_up")
    public final float LJFF;

    @SerializedName("min_sat_down")
    public final float LJI;

    @SerializedName("max_sat_down")
    public final float LJII;

    @SerializedName("min_bri_down")
    public final float LJIIIIZZ;

    @SerializedName("max_bri_down")
    public final float LJIIIZ;

    @SerializedName("ratio_sat_down")
    public final float LJIIJ;

    @SerializedName("ratio_bri_down")
    public final float LJIIJJI;

    @SerializedName("disable_scene")
    public final List<String> LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1664900tJl)) {
            return false;
        }
        C1664900tJl c1664900tJl = (C1664900tJl) obj;
        return this.LIZ == c1664900tJl.LIZ && this.LIZIZ == c1664900tJl.LIZIZ && Float.compare(this.LIZJ, c1664900tJl.LIZJ) == 0 && Float.compare(this.LIZLLL, c1664900tJl.LIZLLL) == 0 && Float.compare(this.LJ, c1664900tJl.LJ) == 0 && Float.compare(this.LJFF, c1664900tJl.LJFF) == 0 && Float.compare(this.LJI, c1664900tJl.LJI) == 0 && Float.compare(this.LJII, c1664900tJl.LJII) == 0 && Float.compare(this.LJIIIIZZ, c1664900tJl.LJIIIIZZ) == 0 && Float.compare(this.LJIIIZ, c1664900tJl.LJIIIZ) == 0 && Float.compare(this.LJIIJ, c1664900tJl.LJIIJ) == 0 && Float.compare(this.LJIIJJI, c1664900tJl.LJIIJJI) == 0 && Intrinsics.areEqual(this.LJIIL, c1664900tJl.LJIIL);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((((((((((((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + Float.floatToIntBits(this.LJ)) * 31) + Float.floatToIntBits(this.LJFF)) * 31) + Float.floatToIntBits(this.LJI)) * 31) + Float.floatToIntBits(this.LJII)) * 31) + Float.floatToIntBits(this.LJIIIIZZ)) * 31) + Float.floatToIntBits(this.LJIIIZ)) * 31) + Float.floatToIntBits(this.LJIIJ)) * 31) + Float.floatToIntBits(this.LJIIJJI)) * 31;
        List<String> list = this.LJIIL;
        return iFloatToIntBits + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        return "OptConfig(style=" + this.LIZ + ", heightForUpDown=" + this.LIZIZ + ", minSatUp=" + this.LIZJ + ", maxSatUp=" + this.LIZLLL + ", minBriUp=" + this.LJ + ", maxBriUp=" + this.LJFF + ", minSatDown=" + this.LJI + ", maxSatDown=" + this.LJII + ", minBriDown=" + this.LJIIIIZZ + ", maxBriDown=" + this.LJIIIZ + ", ratioSatDown=" + this.LJIIJ + ", ratioBriDown=" + this.LJIIJJI + ", disableScene=" + this.LJIIL + ')';
    }

    public final List<String> LIZ() {
        return this.LJIIL;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final float LIZJ() {
        return this.LJIIIZ;
    }

    public final float LIZLLL() {
        return this.LJFF;
    }

    public final float LJ() {
        return this.LJII;
    }

    public final float LJFF() {
        return this.LIZLLL;
    }

    public final float LJI() {
        return this.LJIIIIZZ;
    }

    public final float LJII() {
        return this.LJ;
    }

    public final float LJIIIIZZ() {
        return this.LJI;
    }

    public final float LJIIIZ() {
        return this.LIZJ;
    }

    public final int LJIIJ() {
        return this.LIZ;
    }

    public C1664900tJl() {
        this(0, 20, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, CollectionsKt__CollectionsKt.emptyList());
    }

    public C1664900tJl(int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, List<String> list) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = f3;
        this.LJFF = f4;
        this.LJI = f5;
        this.LJII = f6;
        this.LJIIIIZZ = f7;
        this.LJIIIZ = f8;
        this.LJIIJ = f9;
        this.LJIIJJI = f10;
        this.LJIIL = list;
    }
}
