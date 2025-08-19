package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01eb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C427001eb {

    @SerializedName("launch_i_d")
    public final String LIZ;

    @SerializedName("period_info")
    public final C427101ec LIZIZ;

    @SerializedName("jump_schema")
    public final String LIZJ;

    @SerializedName("style_conf")
    public final String LIZLLL;
    public final List<Object> LJ;

    @SerializedName("has_more")
    public final Boolean LJFF;

    @SerializedName("coupon_list")
    public final List<Object> LJI;
    public final String LJII;
    public final C01PQ LJIIIIZZ;

    @SerializedName("base_resp")
    public final C427201ed LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C427001eb)) {
            return false;
        }
        C427001eb c427001eb = (C427001eb) obj;
        return Intrinsics.areEqual(this.LIZ, c427001eb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c427001eb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c427001eb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c427001eb.LIZLLL) && Intrinsics.areEqual(this.LJ, c427001eb.LJ) && Intrinsics.areEqual(this.LJFF, c427001eb.LJFF) && Intrinsics.areEqual(this.LJI, c427001eb.LJI) && Intrinsics.areEqual(this.LJII, c427001eb.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c427001eb.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c427001eb.LJIIIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C427101ec c427101ec = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c427101ec == null ? 0 : c427101ec.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<Object> list = this.LJ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<Object> list2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C01PQ c01pq = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (c01pq == null ? 0 : c01pq.hashCode())) * 31;
        C427201ed c427201ed = this.LJIIIZ;
        return iHashCode9 + (c427201ed != null ? c427201ed.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BizData(launchID=");
        sb.append(this.LIZ);
        sb.append(", periodInfo=");
        sb.append(this.LIZIZ);
        sb.append(", jumpSchema=");
        sb.append(this.LIZJ);
        sb.append(", styleConf=");
        sb.append(this.LIZLLL);
        sb.append(", feed=");
        sb.append(this.LJ);
        sb.append(", hasMore=");
        sb.append(this.LJFF);
        sb.append(", couponList=");
        sb.append(this.LJI);
        sb.append(", postback=");
        sb.append(this.LJII);
        sb.append(", extra=");
        sb.append(this.LJIIIIZZ);
        sb.append(", baseResp=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C427001eb() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public C427001eb(String str, C427101ec c427101ec, String str2, String str3, List<Object> list, Boolean bool, List<Object> list2, String str4, C01PQ c01pq, C427201ed c427201ed) {
        this.LIZ = str;
        this.LIZIZ = c427101ec;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = list;
        this.LJFF = bool;
        this.LJI = list2;
        this.LJII = str4;
        this.LJIIIIZZ = c01pq;
        this.LJIIIZ = c427201ed;
    }
}
