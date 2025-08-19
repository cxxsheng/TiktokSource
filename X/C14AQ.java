package X;

import com.google.gson.annotations.SerializedName;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14AQ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14AQ {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("video_bottom_light_info_from")
    public final int LIZIZ;

    @SerializedName("dynamic_std_threshold")
    public final int LIZJ;

    @SerializedName("use_dynamic_without_info")
    public final boolean LIZLLL;

    @SerializedName("light_std_without_info")
    public final float LJ;

    @SerializedName("stable_threshold_min")
    public final float LJFF;

    @SerializedName("stable_threshold_max")
    public final float LJI;

    @SerializedName("min_interval")
    public final float LJII;

    @SerializedName("max_interval")
    public final float LJIIIIZZ;

    @SerializedName("gamma")
    public final double LJIIIZ;

    @SerializedName("min_alpha")
    public final float LJIIJ;

    @SerializedName("max_alpha")
    public final float LJIIJJI;

    @SerializedName("alpha_threshold")
    public final float LJIIL;

    @SerializedName("target_contrast")
    public final float LJIILIIL;

    @SerializedName("target_brightness")
    public final float LJIILJJIL;

    @SerializedName("mode_type")
    public final int LJIILL;

    @SerializedName("is_ad_separate_cal_alpha")
    public final boolean LJIILLIIL;

    @SerializedName("ad_target_contrast")
    public final float LJIIZILJ;

    @SerializedName("ad_target_brightness")
    public final float LJIJ;

    @SerializedName("ad_mode_type")
    public final int LJIJI;

    @SerializedName("enable_performance_evaluation")
    public final boolean LJIJJ;

    @SerializedName("holder_selected_prob_delay")
    public final long LJIJJLI;

    @SerializedName("change_mask_alpha_duration")
    public final long LJIL;

    @SerializedName("check_result_cache_count")
    public final int LJJ;

    @SerializedName("calculate_bottom_light_index_mode")
    public final int LJJI;

    @SerializedName("calculate_bottom_light_index_mode_except_init")
    public final boolean LJJIFFI;

    @SerializedName("bottom_light_index_and_ratio")
    public final Pair<Integer, Float> LJJII;

    @SerializedName("init_mask_view_use_v2")
    public final boolean LJJIII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14AQ)) {
            return false;
        }
        C14AQ c14aq = (C14AQ) obj;
        return this.LIZ == c14aq.LIZ && this.LIZIZ == c14aq.LIZIZ && this.LIZJ == c14aq.LIZJ && this.LIZLLL == c14aq.LIZLLL && Float.compare(this.LJ, c14aq.LJ) == 0 && Float.compare(this.LJFF, c14aq.LJFF) == 0 && Float.compare(this.LJI, c14aq.LJI) == 0 && Float.compare(this.LJII, c14aq.LJII) == 0 && Float.compare(this.LJIIIIZZ, c14aq.LJIIIIZZ) == 0 && Double.compare(this.LJIIIZ, c14aq.LJIIIZ) == 0 && Float.compare(this.LJIIJ, c14aq.LJIIJ) == 0 && Float.compare(this.LJIIJJI, c14aq.LJIIJJI) == 0 && Float.compare(this.LJIIL, c14aq.LJIIL) == 0 && Float.compare(this.LJIILIIL, c14aq.LJIILIIL) == 0 && Float.compare(this.LJIILJJIL, c14aq.LJIILJJIL) == 0 && this.LJIILL == c14aq.LJIILL && this.LJIILLIIL == c14aq.LJIILLIIL && Float.compare(this.LJIIZILJ, c14aq.LJIIZILJ) == 0 && Float.compare(this.LJIJ, c14aq.LJIJ) == 0 && this.LJIJI == c14aq.LJIJI && this.LJIJJ == c14aq.LJIJJ && this.LJIJJLI == c14aq.LJIJJLI && this.LJIL == c14aq.LJIL && this.LJJ == c14aq.LJJ && this.LJJI == c14aq.LJJI && this.LJJIFFI == c14aq.LJJIFFI && Intrinsics.areEqual(this.LJJII, c14aq.LJJII) && this.LJJIII == c14aq.LJJIII;
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((((((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LJ)) * 31) + Float.floatToIntBits(this.LJFF)) * 31) + Float.floatToIntBits(this.LJI)) * 31) + Float.floatToIntBits(this.LJII)) * 31) + Float.floatToIntBits(this.LJIIIIZZ)) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LJIIIZ);
        int iFloatToIntBits2 = (((((((((((((((((((((iFloatToIntBits + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + Float.floatToIntBits(this.LJIIJ)) * 31) + Float.floatToIntBits(this.LJIIJJI)) * 31) + Float.floatToIntBits(this.LJIIL)) * 31) + Float.floatToIntBits(this.LJIILIIL)) * 31) + Float.floatToIntBits(this.LJIILJJIL)) * 31) + this.LJIILL) * 31) + (this.LJIILLIIL ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LJIIZILJ)) * 31) + Float.floatToIntBits(this.LJIJ)) * 31) + this.LJIJI) * 31;
        int i = this.LJIJJ ? 1231 : 1237;
        long j = this.LJIJJLI;
        int i2 = (((iFloatToIntBits2 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJIL;
        int i3 = (((((((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJJ) * 31) + this.LJJI) * 31) + (this.LJJIFFI ? 1231 : 1237)) * 31;
        Pair<Integer, Float> pair = this.LJJII;
        return ((i3 + (pair == null ? 0 : pair.hashCode())) * 31) + (this.LJJIII ? 1231 : 1237);
    }

    public final String toString() {
        return "VideoBrightConfig(enable=" + this.LIZ + ", lightInfoFrom=" + this.LIZIZ + ", dynamicThreshold=" + this.LIZJ + ", useDynamicWithoutInfo=" + this.LIZLLL + ", lightStdWithoutInfo=" + this.LJ + ", minStaticThreshold=" + this.LJFF + ", maxStaticThreshold=" + this.LJI + ", minSampleInterval=" + this.LJII + ", maxSampleInterval=" + this.LJIIIIZZ + ", gamma=" + this.LJIIIZ + ", minAlpha=" + this.LJIIJ + ", maxAlpha=" + this.LJIIJJI + ", alphaThreshold=" + this.LJIIL + ", targetContrast=" + this.LJIILIIL + ", targetBrightness=" + this.LJIILJJIL + ", modeType=" + this.LJIILL + ", isAdSeparate=" + this.LJIILLIIL + ", adTargetContrast=" + this.LJIIZILJ + ", adTargetBrightness=" + this.LJIJ + ", adModeType=" + this.LJIJI + ", considerPerformance=" + this.LJIJJ + ", selectedProbDelay=" + this.LJIJJLI + ", changeAlphaAnimDuration=" + this.LJIL + ", cacheCount=" + this.LJJ + ", calculateBottomLightIndexMode=" + this.LJJI + ", calIndexExceptInit=" + this.LJJIFFI + ", bottomLightConfig=" + this.LJJII + ", initMaskViewUseV2=" + this.LJJIII + ')';
    }

    public final int LIZ() {
        return this.LJIJI;
    }

    public final float LIZIZ() {
        return this.LJIJ;
    }

    public final float LIZJ() {
        return this.LJIIZILJ;
    }

    public final float LIZLLL() {
        return this.LJIIL;
    }

    public final Pair<Integer, Float> LJ() {
        return this.LJJII;
    }

    public final int LJFF() {
        return this.LJJ;
    }

    public final boolean LJI() {
        return this.LJJIFFI;
    }

    public final int LJII() {
        return this.LJJI;
    }

    public final long LJIIIIZZ() {
        return this.LJIL;
    }

    public final int LJIIIZ() {
        return this.LIZJ;
    }

    public final double LJIIJ() {
        return this.LJIIIZ;
    }

    public final boolean LJIIJJI() {
        return this.LJJIII;
    }

    public final int LJIIL() {
        return this.LIZIZ;
    }

    public final float LJIILIIL() {
        return this.LJ;
    }

    public final float LJIILJJIL() {
        return this.LJIIJJI;
    }

    public final float LJIILL() {
        return this.LJIIIIZZ;
    }

    public final float LJIILLIIL() {
        return this.LJI;
    }

    public final float LJIIZILJ() {
        return this.LJIIJ;
    }

    public final float LJIJ() {
        return this.LJII;
    }

    public final float LJIJI() {
        return this.LJFF;
    }

    public final int LJIJJ() {
        return this.LJIILL;
    }

    public final long LJIJJLI() {
        return this.LJIJJLI;
    }

    public final float LJIL() {
        return this.LJIILJJIL;
    }

    public final float LJJ() {
        return this.LJIILIIL;
    }

    public final boolean LJJI() {
        return this.LIZLLL;
    }

    public final boolean LJJIFFI() {
        return this.LJIILLIIL;
    }

    public final boolean LJJII() {
        if (this.LIZ == 1) {
            return true;
        }
        return false;
    }

    public C14AQ() {
        this(0, 1, 1, false, 50.0f, 1.94f, 21.56f, 2000.0f, 30000.0f, 2.0d, 0.0f, 0.75f, 0.05f, 4.5f, 0.3f, 1, false, 4.5f, 0.3f, 1, false, 500L, 500L, 100, 1, false, TuplesKt.to(4, Float.valueOf(0.3f)), false);
    }

    public C14AQ(int i, int i2, int i3, boolean z, float f, float f2, float f3, float f4, float f5, double d, float f6, float f7, float f8, float f9, float f10, int i4, boolean z2, float f11, float f12, int i5, boolean z3, long j, long j2, int i6, int i7, boolean z4, Pair<Integer, Float> pair, boolean z5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = z;
        this.LJ = f;
        this.LJFF = f2;
        this.LJI = f3;
        this.LJII = f4;
        this.LJIIIIZZ = f5;
        this.LJIIIZ = d;
        this.LJIIJ = f6;
        this.LJIIJJI = f7;
        this.LJIIL = f8;
        this.LJIILIIL = f9;
        this.LJIILJJIL = f10;
        this.LJIILL = i4;
        this.LJIILLIIL = z2;
        this.LJIIZILJ = f11;
        this.LJIJ = f12;
        this.LJIJI = i5;
        this.LJIJJ = z3;
        this.LJIJJLI = j;
        this.LJIL = j2;
        this.LJJ = i6;
        this.LJJI = i7;
        this.LJJIFFI = z4;
        this.LJJII = pair;
        this.LJJIII = z5;
    }
}
