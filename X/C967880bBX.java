package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967880bBX {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("method")
    public final String LIZIZ;

    @SerializedName("body")
    public final Object LIZJ;

    @SerializedName("bodyType")
    public final String LIZLLL;

    @SerializedName("params")
    public final Map<String, Object> LJ;

    @SerializedName("header")
    public final Map<String, Object> LJFF;

    @SerializedName("streamLoadType")
    public final int LJI;

    @SerializedName("streamSessionId")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967880bBX)) {
            return false;
        }
        C967880bBX c967880bBX = (C967880bBX) obj;
        return Intrinsics.areEqual(this.LIZ, c967880bBX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c967880bBX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c967880bBX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c967880bBX.LIZLLL) && Intrinsics.areEqual(this.LJ, c967880bBX.LJ) && Intrinsics.areEqual(this.LJFF, c967880bBX.LJFF) && this.LJI == c967880bBX.LJI && Intrinsics.areEqual(this.LJII, c967880bBX.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, Object> map = this.LJ;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.LJFF;
        int iHashCode6 = (((iHashCode5 + (map2 == null ? 0 : map2.hashCode())) * 31) + this.LJI) * 31;
        String str4 = this.LJII;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECAIGuideRequestParamsModel(url=");
        sb.append(this.LIZ);
        sb.append(", method=");
        sb.append(this.LIZIZ);
        sb.append(", body=");
        sb.append(this.LIZJ);
        sb.append(", bodyType=");
        sb.append(this.LIZLLL);
        sb.append(", params=");
        sb.append(this.LJ);
        sb.append(", header=");
        sb.append(this.LJFF);
        sb.append(", streamLoadType=");
        sb.append(this.LJI);
        sb.append(", streamSessionId=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Object LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C967880bBX() {
        this(null, null, null, null, null, null, 0, null);
    }

    public C967880bBX(String str, String str2, Object obj, String str3, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, int i, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = obj;
        this.LIZLLL = str3;
        this.LJ = map;
        this.LJFF = map2;
        this.LJI = i;
        this.LJII = str4;
    }
}
