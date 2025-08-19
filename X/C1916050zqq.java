package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zqq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916050zqq {

    @SerializedName("type")
    public String LIZ;

    @SerializedName("tag")
    public String LIZIZ;

    @SerializedName("index")
    public Integer LIZJ;

    @SerializedName("fmp_type")
    public String LIZLLL;

    @SerializedName("request")
    public C2400711Iri LJ;

    @SerializedName("parse")
    public C1916180zr3 LJFF;

    @SerializedName("render")
    public C1916140zqz LJI;

    @SerializedName("component_detail")
    public Map<String, C1916030zqo> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1916050zqq)) {
            return false;
        }
        C1916050zqq c1916050zqq = (C1916050zqq) obj;
        return Intrinsics.areEqual(this.LIZ, c1916050zqq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1916050zqq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1916050zqq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1916050zqq.LIZLLL) && Intrinsics.areEqual(this.LJ, c1916050zqq.LJ) && Intrinsics.areEqual(this.LJFF, c1916050zqq.LJFF) && Intrinsics.areEqual(this.LJI, c1916050zqq.LJI) && Intrinsics.areEqual(this.LJII, c1916050zqq.LJII);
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
        C2400711Iri c2400711Iri = this.LJ;
        int iHashCode5 = (iHashCode4 + (c2400711Iri == null ? 0 : c2400711Iri.hashCode())) * 31;
        C1916180zr3 c1916180zr3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1916180zr3 == null ? 0 : c1916180zr3.hashCode())) * 31;
        C1916140zqz c1916140zqz = this.LJI;
        int iHashCode7 = (iHashCode6 + (c1916140zqz == null ? 0 : c1916140zqz.hashCode())) * 31;
        Map<String, C1916030zqo> map = this.LJII;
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

    public final Map<String, C1916030zqo> LIZ() {
        return this.LJII;
    }

    public final C1916180zr3 LIZIZ() {
        return this.LJFF;
    }

    public final C1916140zqz LIZJ() {
        return this.LJI;
    }

    public final C2400711Iri LIZLLL() {
        return this.LJ;
    }

    public C1916050zqq() {
        this(null, null, null, null, new C2400711Iri(Long.valueOf(System.currentTimeMillis()), null), new C1916180zr3(Long.valueOf(System.currentTimeMillis())), new C1916140zqz(Long.valueOf(System.currentTimeMillis()), null), new LinkedHashMap());
    }

    public final void LJ(Integer num) {
        this.LIZJ = num;
    }

    public final void LJFF(C1916180zr3 c1916180zr3) {
        this.LJFF = c1916180zr3;
    }

    public final void LJI(C2400711Iri c2400711Iri) {
        this.LJ = c2400711Iri;
    }

    public final void LJII(String str) {
        this.LIZIZ = str;
    }

    public final void LJIIIIZZ(String str) {
        this.LIZ = str;
    }

    public C1916050zqq(String str, String str2, Integer num, String str3, C2400711Iri c2400711Iri, C1916180zr3 c1916180zr3, C1916140zqz c1916140zqz, Map<String, C1916030zqo> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = str3;
        this.LJ = c2400711Iri;
        this.LJFF = c1916180zr3;
        this.LJI = c1916140zqz;
        this.LJII = map;
    }
}
