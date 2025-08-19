package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cPQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1014930cPQ {

    @SerializedName("use_btm_cover_interceptor")
    public final boolean LIZ;

    @SerializedName("use_btm_valid_interceptor")
    public final boolean LIZIZ;

    @SerializedName("cover_sample_ratio")
    public final double LIZJ;

    @SerializedName("valid_sample_ratio")
    public final double LIZLLL;

    @SerializedName("skip_cover_intercept")
    public final List<String> LJ;

    @SerializedName("valid_config")
    public final Map<String, C0CYX> LJFF;

    @SerializedName("append_btm_event_config")
    public final List<String> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1014930cPQ)) {
            return false;
        }
        C1014930cPQ c1014930cPQ = (C1014930cPQ) obj;
        return this.LIZ == c1014930cPQ.LIZ && this.LIZIZ == c1014930cPQ.LIZIZ && Double.compare(this.LIZJ, c1014930cPQ.LIZJ) == 0 && Double.compare(this.LIZLLL, c1014930cPQ.LIZLLL) == 0 && Intrinsics.areEqual(this.LJ, c1014930cPQ.LJ) && Intrinsics.areEqual(this.LJFF, c1014930cPQ.LJFF) && Intrinsics.areEqual(this.LJI, c1014930cPQ.LJI);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LIZJ);
        int i2 = (i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.LIZLLL);
        int i3 = (i2 + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31;
        List<String> list = this.LJ;
        int iHashCode = (i3 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, C0CYX> map = this.LJFF;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        List<String> list2 = this.LJI;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiBtmCheckerConfigEntity(useBtmCoverInterceptor=");
        sb.append(this.LIZ);
        sb.append(", useBtmValidInterceptor=");
        sb.append(this.LIZIZ);
        sb.append(", coverSampleRatio=");
        sb.append(this.LIZJ);
        sb.append(", validSampleRatio=");
        sb.append(this.LIZLLL);
        sb.append(", skipCoverIntercept=");
        sb.append(this.LJ);
        sb.append(", validConfig=");
        sb.append(this.LJFF);
        sb.append(", appendBtmEventConfig=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LJI;
    }

    public final double LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public final Map<String, C0CYX> LJFF() {
        return this.LJFF;
    }

    public final double LJI() {
        return this.LIZLLL;
    }

    public C1014930cPQ() {
        this(false, false, 0.0d, 0.0d, null, null, null);
    }

    public C1014930cPQ(boolean z, boolean z2, double d, double d2, List<String> list, Map<String, C0CYX> map, List<String> list2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = d;
        this.LIZLLL = d2;
        this.LJ = list;
        this.LJFF = map;
        this.LJI = list2;
    }
}
