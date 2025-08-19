package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.100q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192189100q {

    @SerializedName("single_title")
    public final String LIZ;

    @SerializedName("double_title")
    public final String LIZIZ;

    @SerializedName("small_window_enter_animation_duration")
    public final Float LIZJ;

    @SerializedName("small_window_exit_animation_duration")
    public final Float LIZLLL;

    @SerializedName("big_window_enter_animation_duration")
    public final Float LJ;

    @SerializedName("big_window_exit_animation_duration")
    public final Float LJFF;

    @SerializedName("preview_up_slide_exit_style")
    public final Integer LJI;

    @SerializedName("preview_up_slide_threshold")
    public final Integer LJII;

    @SerializedName("preview_up_slide_scroll_limited_distance")
    public final Float LJIIIIZZ;

    @SerializedName("enable_preview_mask")
    public final Integer LJIIIZ;

    @SerializedName("disable_big_window_anim")
    public final Integer LJIIJ;

    @SerializedName("min_rollback_anim_duration")
    public final Integer LJIIJJI;

    @SerializedName("preview_mask_color")
    public final String LJIIL;

    @SerializedName("preview_mask_alpha")
    public final Float LJIILIIL;

    @SerializedName("delay_mask_animate")
    public final Float LJIILJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C192189100q)) {
            return false;
        }
        C192189100q c192189100q = (C192189100q) obj;
        return Intrinsics.areEqual(this.LIZ, c192189100q.LIZ) && Intrinsics.areEqual(this.LIZIZ, c192189100q.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c192189100q.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c192189100q.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c192189100q.LJ) && Intrinsics.areEqual((Object) this.LJFF, (Object) c192189100q.LJFF) && Intrinsics.areEqual(this.LJI, c192189100q.LJI) && Intrinsics.areEqual(this.LJII, c192189100q.LJII) && Intrinsics.areEqual((Object) this.LJIIIIZZ, (Object) c192189100q.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c192189100q.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c192189100q.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c192189100q.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c192189100q.LJIIL) && Intrinsics.areEqual((Object) this.LJIILIIL, (Object) c192189100q.LJIILIIL) && Intrinsics.areEqual((Object) this.LJIILJJIL, (Object) c192189100q.LJIILJJIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Integer num = this.LJI;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f5 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (f5 == null ? 0 : f5.hashCode())) * 31;
        Integer num3 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str3 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Float f6 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (f6 == null ? 0 : f6.hashCode())) * 31;
        Float f7 = this.LJIILJJIL;
        return iHashCode14 + (f7 != null ? f7.hashCode() : 0);
    }

    public final String toString() {
        return "WindowLayoutConfig(singleTitle=" + this.LIZ + ", doubleTitle=" + this.LIZIZ + ", smallWindowEnterAnimationDuration=" + this.LIZJ + ", smallWindowExitAnimationDuration=" + this.LIZLLL + ", bigWindowEnterAnimationDuration=" + this.LJ + ", bigWindowExitAnimationDuration=" + this.LJFF + ", previewUpSlideExitStyle=" + this.LJI + ", previewUpSlideThreshold=" + this.LJII + ", previewUpSlideScrollLimitedDistance=" + this.LJIIIIZZ + ", enablePreviewMask=" + this.LJIIIZ + ", disableBigWindowAnim=" + this.LJIIJ + ", minRollbackAnimDuration=" + this.LJIIJJI + ", previewMaskColor=" + this.LJIIL + ", previewMaskAlpha=" + this.LJIILIIL + ", delayMaskAnim=" + this.LJIILJJIL + ')';
    }

    public final Float LIZ() {
        return this.LJ;
    }

    public final Float LIZIZ() {
        return this.LJFF;
    }

    public final Float LIZJ() {
        return this.LJIILJJIL;
    }

    public final Integer LIZLLL() {
        return this.LJIIJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final Integer LJFF() {
        return this.LJIIIZ;
    }

    public final Float LJI() {
        return this.LJIILIIL;
    }

    public final String LJII() {
        return this.LJIIL;
    }

    public final Integer LJIIIIZZ() {
        return this.LJI;
    }

    public final Float LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public final Integer LJIIJ() {
        return this.LJII;
    }

    public final String LJIIJJI() {
        return this.LIZ;
    }

    public final Float LJIIL() {
        return this.LIZJ;
    }

    public final Float LJIILIIL() {
        return this.LIZLLL;
    }

    public C192189100q() {
        this("去「双列」探索更多", "去「单列」探索更多", Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), 0, 0, Float.valueOf(0.0f), 0, 0, 0, "#000000", Float.valueOf(0.8f), Float.valueOf(0.0f));
    }

    public C192189100q(String str, String str2, Float f, Float f2, Float f3, Float f4, Integer num, Integer num2, Float f5, Integer num3, Integer num4, Integer num5, String str3, Float f6, Float f7) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = f3;
        this.LJFF = f4;
        this.LJI = num;
        this.LJII = num2;
        this.LJIIIIZZ = f5;
        this.LJIIIZ = num3;
        this.LJIIJ = num4;
        this.LJIIJJI = num5;
        this.LJIIL = str3;
        this.LJIILIIL = f6;
        this.LJIILJJIL = f7;
    }
}
