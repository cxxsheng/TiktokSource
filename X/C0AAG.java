package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AAG, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AAG {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("data")
    public final C0AAK LIZJ;

    @SerializedName("trace_info")
    public final C0AAD LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AAG)) {
            return false;
        }
        C0AAG c0aag = (C0AAG) obj;
        return Intrinsics.areEqual(this.LIZ, c0aag.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0aag.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0aag.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0aag.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C0AAK c0aak = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c0aak == null ? 0 : c0aak.hashCode())) * 31;
        C0AAD c0aad = this.LIZLLL;
        return iHashCode3 + (c0aad != null ? c0aad.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeCombineConfig(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(", traceInfo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0AAK LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C0AAG() {
        this(null, null, null, null);
    }

    public C0AAG(Integer num, String str, C0AAK c0aak, C0AAD c0aad) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = c0aak;
        this.LIZLLL = c0aad;
    }
}
