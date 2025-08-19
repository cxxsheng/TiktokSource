package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AAF, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AAF {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("data")
    public final C0AAH LIZJ;

    @SerializedName("trace_info")
    public final C0AAE LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AAF)) {
            return false;
        }
        C0AAF c0aaf = (C0AAF) obj;
        return Intrinsics.areEqual(this.LIZ, c0aaf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0aaf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0aaf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0aaf.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C0AAH c0aah = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c0aah == null ? 0 : c0aah.hashCode())) * 31;
        C0AAE c0aae = this.LIZLLL;
        return iHashCode3 + (c0aae != null ? c0aae.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeOperationConfig(statusCode=");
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

    public final C0AAH LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C0AAF() {
        this(null, null, null, null);
    }

    public C0AAF(Integer num, String str, C0AAH c0aah, C0AAE c0aae) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = c0aah;
        this.LIZLLL = c0aae;
    }
}
