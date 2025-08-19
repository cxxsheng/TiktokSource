package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cPP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1014920cPP {

    @SerializedName("use_btm_cover_interceptor")
    public final boolean LIZ;

    @SerializedName("use_btm_valid_interceptor")
    public final boolean LIZIZ;

    @SerializedName("use_btm_append_interceptor")
    public final boolean LIZJ;

    @SerializedName("use_trace_data_interceptor")
    public final boolean LIZLLL;

    @SerializedName("cover_sample_ratio")
    public final double LJ;

    @SerializedName("valid_sample_ratio")
    public final double LJFF;

    @SerializedName("skip_cover_intercept")
    public final List<String> LJI;

    @SerializedName("req_id_fallback_event_list")
    public final List<String> LJII;

    @SerializedName("req_id_fallback_strategy")
    public final int LJIIIIZZ;

    @SerializedName("valid_config")
    public final Map<String, C0CYY> LJIIIZ;

    @SerializedName("enable_bcm_provider_prefetch_opt")
    public final boolean LJIIJ;

    @SerializedName("enable_bcm_provider_preload_opt")
    public final boolean LJIIJJI;

    @SerializedName("append_btm_event_config")
    public final List<String> LJIIL;

    @SerializedName("enable_bcm_provider_video_prefetch_opt")
    public final boolean LJIILIIL;

    @SerializedName("use_bcm_clear_old_value")
    public final boolean LJIILJJIL;

    @SerializedName("is_use_simple_trace")
    public final boolean LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1014920cPP)) {
            return false;
        }
        C1014920cPP c1014920cPP = (C1014920cPP) obj;
        return this.LIZ == c1014920cPP.LIZ && this.LIZIZ == c1014920cPP.LIZIZ && this.LIZJ == c1014920cPP.LIZJ && this.LIZLLL == c1014920cPP.LIZLLL && Double.compare(this.LJ, c1014920cPP.LJ) == 0 && Double.compare(this.LJFF, c1014920cPP.LJFF) == 0 && Intrinsics.areEqual(this.LJI, c1014920cPP.LJI) && Intrinsics.areEqual(this.LJII, c1014920cPP.LJII) && this.LJIIIIZZ == c1014920cPP.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1014920cPP.LJIIIZ) && this.LJIIJ == c1014920cPP.LJIIJ && this.LJIIJJI == c1014920cPP.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1014920cPP.LJIIL) && this.LJIILIIL == c1014920cPP.LJIILIIL && this.LJIILJJIL == c1014920cPP.LJIILJJIL && this.LJIILL == c1014920cPP.LJIILL;
    }

    public final int hashCode() {
        int i = (((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LJ);
        int i2 = (i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.LJFF);
        int i3 = (i2 + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31;
        List<String> list = this.LJI;
        int iHashCode = (i3 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LJII;
        int iHashCode2 = (((iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31) + this.LJIIIIZZ) * 31;
        Map<String, C0CYY> map = this.LJIIIZ;
        int iHashCode3 = (((((iHashCode2 + (map == null ? 0 : map.hashCode())) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31;
        List<String> list3 = this.LJIIL;
        return ((((((iHashCode3 + (list3 != null ? list3.hashCode() : 0)) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31) + (this.LJIILL ? 1231 : 1237);
    }

    public final String toString() {
        return "PoiBtmCheckerConfigEntity(useBtmCoverInterceptor=" + this.LIZ + ", useBtmValidInterceptor=" + this.LIZIZ + ", useBtmAppendInterceptor=" + this.LIZJ + ", useTraceDataInterceptor=" + this.LIZLLL + ", coverSampleRatio=" + this.LJ + ", validSampleRatio=" + this.LJFF + ", skipCoverIntercept=" + this.LJI + ", reqIdFallbackEventList=" + this.LJII + ", reqIdFallbackStrategy=" + this.LJIIIIZZ + ", validConfig=" + this.LJIIIZ + ", enableBcmProviderPrefetchOpt=" + this.LJIIJ + ", enableBcmProviderPreloadOpt=" + this.LJIIJJI + ", appendBtmEventConfig=" + this.LJIIL + ", videoPrefetchOpt=" + this.LJIILIIL + ", useBcmClearOldValue=" + this.LJIILJJIL + ", isUseSimpleTrace=" + this.LJIILL + ')';
    }

    public final List<String> LIZ() {
        return this.LJIIL;
    }

    public final double LIZIZ() {
        return this.LJ;
    }

    public final boolean LIZJ() {
        return this.LJIIJ;
    }

    public final boolean LIZLLL() {
        return this.LJIIJJI;
    }

    public final List<String> LJ() {
        return this.LJII;
    }

    public final int LJFF() {
        return this.LJIIIIZZ;
    }

    public final List<String> LJI() {
        return this.LJI;
    }

    public final boolean LJII() {
        return this.LJIILJJIL;
    }

    public final boolean LJIIIIZZ() {
        return this.LIZJ;
    }

    public final boolean LJIIIZ() {
        return this.LIZ;
    }

    public final boolean LJIIJ() {
        return this.LIZIZ;
    }

    public final boolean LJIIJJI() {
        return this.LIZLLL;
    }

    public final Map<String, C0CYY> LJIIL() {
        return this.LJIIIZ;
    }

    public final double LJIILIIL() {
        return this.LJFF;
    }

    public final boolean LJIILJJIL() {
        return this.LJIILIIL;
    }

    public final boolean LJIILL() {
        return this.LJIILL;
    }

    public C1014920cPP() {
        this(false, false, true, false, 0.0d, 0.0d, null, null, 0, null, true, true, null, true, false, true);
    }

    public C1014920cPP(boolean z, boolean z2, boolean z3, boolean z4, double d, double d2, List<String> list, List<String> list2, int i, Map<String, C0CYY> map, boolean z5, boolean z6, List<String> list3, boolean z7, boolean z8, boolean z9) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = d;
        this.LJFF = d2;
        this.LJI = list;
        this.LJII = list2;
        this.LJIIIIZZ = i;
        this.LJIIIZ = map;
        this.LJIIJ = z5;
        this.LJIIJJI = z6;
        this.LJIIL = list3;
        this.LJIILIIL = z7;
        this.LJIILJJIL = z8;
        this.LJIILL = z9;
    }
}
