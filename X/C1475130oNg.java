package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oNg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475130oNg {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("method")
    public final String LIZIZ;

    @SerializedName("header")
    public final Map<String, String> LIZJ;

    @SerializedName("data")
    public final Object LIZLLL;

    @SerializedName("dataType")
    public final String LJ;

    @SerializedName("responseType")
    public final String LJFF;

    @SerializedName("timeout")
    public final long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1475130oNg)) {
            return false;
        }
        C1475130oNg c1475130oNg = (C1475130oNg) obj;
        return Intrinsics.areEqual(this.LIZ, c1475130oNg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1475130oNg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1475130oNg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1475130oNg.LIZLLL) && Intrinsics.areEqual(this.LJ, c1475130oNg.LJ) && Intrinsics.areEqual(this.LJFF, c1475130oNg.LJFF) && this.LJI == c1475130oNg.LJI;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Map<String, String> map = this.LIZJ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Object obj = this.LIZLLL;
        int iHashCode3 = (((((iHashCode2 + (obj != null ? obj.hashCode() : 0)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        long j = this.LJI;
        return iHashCode3 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestParam(url=");
        sb.append(this.LIZ);
        sb.append(", method=");
        sb.append(this.LIZIZ);
        sb.append(", header=");
        sb.append(this.LIZJ);
        sb.append(", data=");
        sb.append(this.LIZLLL);
        sb.append(", dataType=");
        sb.append(this.LJ);
        sb.append(", responseType=");
        sb.append(this.LJFF);
        sb.append(", timeout=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Object LIZ() {
        return this.LIZLLL;
    }

    public final Map<String, String> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C1475130oNg(String url, String method, Map<String, String> map, Object obj, String dataType, String responseType, long j) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        this.LIZ = url;
        this.LIZIZ = method;
        this.LIZJ = map;
        this.LIZLLL = obj;
        this.LJ = dataType;
        this.LJFF = responseType;
        this.LJI = j;
    }
}
