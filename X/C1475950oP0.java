package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oP0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475950oP0 {

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String LIZ;

    @SerializedName("envID")
    public final String LIZIZ;

    @SerializedName("serviceID")
    public final String LIZJ;

    @SerializedName("header")
    public final Map<String, String> LIZLLL;

    @SerializedName("method")
    public final String LJ;

    @SerializedName("body")
    public final Object LJFF;

    @SerializedName("timeout")
    public final long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1475950oP0)) {
            return false;
        }
        C1475950oP0 c1475950oP0 = (C1475950oP0) obj;
        return Intrinsics.areEqual(this.LIZ, c1475950oP0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1475950oP0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1475950oP0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1475950oP0.LIZLLL) && Intrinsics.areEqual(this.LJ, c1475950oP0.LJ) && Intrinsics.areEqual(this.LJFF, c1475950oP0.LJFF) && this.LJI == c1475950oP0.LJI;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Map<String, String> map = this.LIZLLL;
        int iHashCode2 = (((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.LJ.hashCode()) * 31;
        Object obj = this.LJFF;
        int iHashCode3 = (iHashCode2 + (obj != null ? obj.hashCode() : 0)) * 31;
        long j = this.LJI;
        return iHashCode3 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudRequestParam(path=");
        sb.append(this.LIZ);
        sb.append(", envId=");
        sb.append(this.LIZIZ);
        sb.append(", serviceId=");
        sb.append(this.LIZJ);
        sb.append(", header=");
        sb.append(this.LIZLLL);
        sb.append(", method=");
        sb.append(this.LJ);
        sb.append(", body=");
        sb.append(this.LJFF);
        sb.append(", timeout=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Object LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Map<String, String> LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final long LJI() {
        return this.LJI;
    }

    public C1475950oP0(String path, String envId, String serviceId, Map<String, String> map, String method, Object obj, long j) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(envId, "envId");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(method, "method");
        this.LIZ = path;
        this.LIZIZ = envId;
        this.LIZJ = serviceId;
        this.LIZLLL = map;
        this.LJ = method;
        this.LJFF = obj;
        this.LJI = j;
    }
}
