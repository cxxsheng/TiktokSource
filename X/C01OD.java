package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01OD, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01OD {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01OD)) {
            return false;
        }
        C01OD c01od = (C01OD) obj;
        return Intrinsics.areEqual(this.LIZ, c01od.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01od.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackReturn(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01OD() {
        this(null, null);
    }

    public C01OD(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
