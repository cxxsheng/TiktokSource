package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NGf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595260NGf {

    @SerializedName("should_render_container")
    public final boolean LIZ;

    @SerializedName("prefetch_cards")
    public final Integer LIZIZ;

    @SerializedName("timestamp")
    public final Double LIZJ;

    @SerializedName("should_prefetch")
    public final boolean LIZLLL;

    @SerializedName("doAttribution")
    public final boolean LJ;

    @SerializedName("code")
    public final Integer LJFF;

    @SerializedName("valid_dur")
    public final Long LJI;

    @SerializedName("ai_prefetch_allow_fail_count")
    public final Integer LJII;

    @SerializedName("alg_info")
    public final C595280NGh LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C595260NGf)) {
            return false;
        }
        C595260NGf c595260NGf = (C595260NGf) obj;
        return this.LIZ == c595260NGf.LIZ && Intrinsics.areEqual(this.LIZIZ, c595260NGf.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c595260NGf.LIZJ) && this.LIZLLL == c595260NGf.LIZLLL && this.LJ == c595260NGf.LJ && Intrinsics.areEqual(this.LJFF, c595260NGf.LJFF) && Intrinsics.areEqual(this.LJI, c595260NGf.LJI) && Intrinsics.areEqual(this.LJII, c595260NGf.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c595260NGf.LJIIIIZZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Integer num = this.LIZIZ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Double d = this.LIZJ;
        int iHashCode2 = (((((iHashCode + (d == null ? 0 : d.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        Integer num2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.LJI;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num3 = this.LJII;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        C595280NGh c595280NGh = this.LJIIIIZZ;
        return iHashCode5 + (c595280NGh != null ? c595280NGh.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PiatyaPredictEnterMallData(shouldRenderContainer=");
        sb.append(this.LIZ);
        sb.append(", prefetchCards=");
        sb.append(this.LIZIZ);
        sb.append(", timesTamp=");
        sb.append(this.LIZJ);
        sb.append(", shouldPrefetch=");
        sb.append(this.LIZLLL);
        sb.append(", doAttribution=");
        sb.append(this.LJ);
        sb.append(", code=");
        sb.append(this.LJFF);
        sb.append(", validDur=");
        sb.append(this.LJI);
        sb.append(", allowedFailCount=");
        sb.append(this.LJII);
        sb.append(", algorithmInfo=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C595280NGh LIZ() {
        return this.LJIIIIZZ;
    }

    public final Integer LIZIZ() {
        return this.LJII;
    }

    public final Integer LIZJ() {
        return this.LJFF;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final Long LJ() {
        return this.LJI;
    }

    public C595260NGf() {
        this(false, null, null, false, false, null, null, null, null);
    }

    public C595260NGf(boolean z, Integer num, Double d, boolean z2, boolean z3, Integer num2, Long l, Integer num3, C595280NGh c595280NGh) {
        this.LIZ = z;
        this.LIZIZ = num;
        this.LIZJ = d;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = num2;
        this.LJI = l;
        this.LJII = num3;
        this.LJIIIIZZ = c595280NGh;
    }
}
