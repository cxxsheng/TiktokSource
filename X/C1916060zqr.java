package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zqr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916060zqr {

    @SerializedName("type")
    public String LIZ;

    @SerializedName("tag")
    public String LIZIZ;

    @SerializedName("index")
    public Integer LIZJ;

    @SerializedName("fmp_type")
    public String LIZLLL;

    @SerializedName("request")
    public C2400681Irf LJ;

    @SerializedName("parse")
    public C1916170zr2 LJFF;

    @SerializedName("render")
    public C1916130zqy LJI;

    @SerializedName("component_detail")
    public Map<String, C1916020zqn> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1916060zqr)) {
            return false;
        }
        C1916060zqr c1916060zqr = (C1916060zqr) obj;
        return Intrinsics.areEqual(this.LIZ, c1916060zqr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1916060zqr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1916060zqr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1916060zqr.LIZLLL) && Intrinsics.areEqual(this.LJ, c1916060zqr.LJ) && Intrinsics.areEqual(this.LJFF, c1916060zqr.LJFF) && Intrinsics.areEqual(this.LJI, c1916060zqr.LJI) && Intrinsics.areEqual(this.LJII, c1916060zqr.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C2400681Irf c2400681Irf = this.LJ;
        int iHashCode5 = (iHashCode4 + (c2400681Irf == null ? 0 : c2400681Irf.hashCode())) * 31;
        C1916170zr2 c1916170zr2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1916170zr2 == null ? 0 : c1916170zr2.hashCode())) * 31;
        C1916130zqy c1916130zqy = this.LJI;
        int iHashCode7 = (iHashCode6 + (c1916130zqy == null ? 0 : c1916130zqy.hashCode())) * 31;
        Map<String, C1916020zqn> map = this.LJII;
        return iHashCode7 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoPageUpdateTimingInfo(type=");
        sb.append(this.LIZ);
        sb.append(", tag=");
        sb.append(this.LIZIZ);
        sb.append(", index=");
        sb.append(this.LIZJ);
        sb.append(", fmpType=");
        sb.append(this.LIZLLL);
        sb.append(", request=");
        sb.append(this.LJ);
        sb.append(", parse=");
        sb.append(this.LJFF);
        sb.append(", render=");
        sb.append(this.LJI);
        sb.append(", componentDetail=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, C1916020zqn> LIZ() {
        return this.LJII;
    }

    public final C1916170zr2 LIZIZ() {
        return this.LJFF;
    }

    public final C1916130zqy LIZJ() {
        return this.LJI;
    }

    public final C2400681Irf LIZLLL() {
        return this.LJ;
    }

    public C1916060zqr() {
        this(null, null, null, null, new C2400681Irf(Long.valueOf(System.currentTimeMillis()), null), new C1916170zr2(Long.valueOf(System.currentTimeMillis())), new C1916130zqy(Long.valueOf(System.currentTimeMillis()), null), new LinkedHashMap());
    }

    public final void LJ(Integer num) {
        this.LIZJ = num;
    }

    public final void LJFF(C1916170zr2 c1916170zr2) {
        this.LJFF = c1916170zr2;
    }

    public final void LJI(C2400681Irf c2400681Irf) {
        this.LJ = c2400681Irf;
    }

    public final void LJII(String str) {
        this.LIZIZ = str;
    }

    public final void LJIIIIZZ(String str) {
        this.LIZ = str;
    }

    public C1916060zqr(String str, String str2, Integer num, String str3, C2400681Irf c2400681Irf, C1916170zr2 c1916170zr2, C1916130zqy c1916130zqy, Map<String, C1916020zqn> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = str3;
        this.LJ = c2400681Irf;
        this.LJFF = c1916170zr2;
        this.LJI = c1916130zqy;
        this.LJII = map;
    }
}
