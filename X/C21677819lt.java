package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19lt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21677819lt {

    @SerializedName("global_gray_enable")
    public final boolean LIZ;

    @SerializedName("start_time")
    public final long LIZIZ;

    @SerializedName("end_time")
    public final long LIZJ;

    @SerializedName("saturation")
    public final float LIZLLL;

    @SerializedName("page_white_list")
    public final List<String> LJ;

    @SerializedName("page_black_list")
    public final List<String> LJFF;

    @SerializedName("only_effect_main_fragment")
    public final boolean LJI;

    @SerializedName("only_effect_recommend_fragment")
    public final boolean LJII;

    @SerializedName("consume_content_count")
    public final int LJIIIIZZ;

    @SerializedName("homepage_gray_teen_enable")
    public final boolean LJIIIZ;

    @SerializedName("homepage_gray_popup_enable")
    public final boolean LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21677819lt)) {
            return false;
        }
        C21677819lt c21677819lt = (C21677819lt) obj;
        return this.LIZ == c21677819lt.LIZ && this.LIZIZ == c21677819lt.LIZIZ && this.LIZJ == c21677819lt.LIZJ && Float.compare(this.LIZLLL, c21677819lt.LIZLLL) == 0 && Intrinsics.areEqual(this.LJ, c21677819lt.LJ) && Intrinsics.areEqual(this.LJFF, c21677819lt.LJFF) && this.LJI == c21677819lt.LJI && this.LJII == c21677819lt.LJII && this.LJIIIIZZ == c21677819lt.LJIIIIZZ && this.LJIIIZ == c21677819lt.LJIIIZ && this.LJIIJ == c21677819lt.LJIIJ;
    }

    public final int hashCode() {
        int i = this.LIZ ? 1231 : 1237;
        long j = this.LIZIZ;
        int i2 = ((i * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int iFloatToIntBits = (((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31;
        List<String> list = this.LJ;
        int iHashCode = (iFloatToIntBits + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LJFF;
        return ((((((((((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237);
    }

    public final String toString() {
        return "GlobalGrayConfig(globalGrayEnable=" + this.LIZ + ", startTime=" + this.LIZIZ + ", endTime=" + this.LIZJ + ", saturation=" + this.LIZLLL + ", pageWhiteList=" + this.LJ + ", pageBlackList=" + this.LJFF + ", onlyEffectMainFragment=" + this.LJI + ", onlyEffectRecommendFragment=" + this.LJII + ", consumeContentCount=" + this.LJIIIIZZ + ", homepageGrayTeenEnable=" + this.LJIIIZ + ", homepageGrayPopupEnable=" + this.LJIIJ + ')';
    }

    public final boolean LIZJ() {
        return this.LJII;
    }

    public final boolean LIZ() {
        if (this.LIZ && !this.LJI && !this.LJII) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if (this.LJI && !this.LJII) {
            return true;
        }
        return false;
    }

    public C21677819lt() {
        this(false, 0L, 0L, 1.0f, new ArrayList(), new ArrayList(), false, false, 0, true, true);
    }

    public C21677819lt(boolean z, long j, long j2, float f, List<String> list, List<String> list2, boolean z2, boolean z3, int i, boolean z4, boolean z5) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = f;
        this.LJ = list;
        this.LJFF = list2;
        this.LJI = z2;
        this.LJII = z3;
        this.LJIIIIZZ = i;
        this.LJIIIZ = z4;
        this.LJIIJ = z5;
    }
}
