package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01KW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01KW {

    @SerializedName("min_height_dp")
    public final Integer LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01KW) && Intrinsics.areEqual(this.LIZ, ((C01KW) obj).LIZ);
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
        sb.append("ControlParams(minHeightDp=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C01KW() {
        this(0);
    }

    public C01KW(Integer num) {
        this.LIZ = num;
    }
}
