package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01O5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01O5 {

    @SerializedName("status_code")
    public final Integer LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01O5) && Intrinsics.areEqual(this.LIZ, ((C01O5) obj).LIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EmptyDataResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01O5() {
        this(null);
    }

    public C01O5(Integer num) {
        this.LIZ = num;
    }
}
