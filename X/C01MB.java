package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01MB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01MB {

    @SerializedName("data")
    public C01MA LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01MB) && Intrinsics.areEqual(this.LIZ, ((C01MB) obj).LIZ);
    }

    public final int hashCode() {
        C01MA c01ma = this.LIZ;
        if (c01ma == null) {
            return 0;
        }
        return c01ma.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideMayaMiscData(data=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01MB() {
        this(null);
    }

    public C01MB(C01MA c01ma) {
        this.LIZ = c01ma;
    }
}
