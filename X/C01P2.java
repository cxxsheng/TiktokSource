package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01P2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01P2 {

    @SerializedName("height")
    public final Double LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01P2) && Intrinsics.areEqual((Object) this.LIZ, (Object) ((C01P2) obj).LIZ);
    }

    public final int hashCode() {
        Double d = this.LIZ;
        if (d == null) {
            return 0;
        }
        return d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowHeaderMarginDTO(height=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Double LIZ() {
        return this.LIZ;
    }

    public C01P2(Double d) {
        this.LIZ = d;
    }
}
