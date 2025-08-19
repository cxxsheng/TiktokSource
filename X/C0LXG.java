package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LXG, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LXG {

    @SerializedName("quality")
    public final Integer LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0LXG) && Intrinsics.areEqual(this.LIZ, ((C0LXG) obj).LIZ);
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
        sb.append("ImageXModifyQuality(qualityValue=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C0LXG() {
        this(null);
    }

    public C0LXG(Integer num) {
        this.LIZ = num;
    }
}
