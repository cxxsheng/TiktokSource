package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01OC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01OC {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01OC)) {
            return false;
        }
        C01OC c01oc = (C01OC) obj;
        return Intrinsics.areEqual(this.LIZ, c01oc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01oc.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AuthorizeResultResponseDTO(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C01OC() {
        this(0, "");
    }

    public C01OC(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
