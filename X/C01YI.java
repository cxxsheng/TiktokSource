package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01YI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01YI {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_message")
    public final String LIZIZ;

    @SerializedName("data")
    public final C384010Euq LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01YI)) {
            return false;
        }
        C01YI c01yi = (C01YI) obj;
        return Intrinsics.areEqual(this.LIZ, c01yi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01yi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01yi.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C384010Euq c384010Euq = this.LIZJ;
        return iHashCode2 + (c384010Euq != null ? c384010Euq.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAiAyncShareInfoResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMessage=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C384010Euq LIZ() {
        return this.LIZJ;
    }

    public C01YI() {
        this(null, null, null);
    }

    public C01YI(Integer num, String str, C384010Euq c384010Euq) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = c384010Euq;
    }
}
