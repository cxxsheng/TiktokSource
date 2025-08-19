package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b23, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962000b23 {

    @SerializedName("over_time")
    public Integer LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C962000b23) && Intrinsics.areEqual(this.LIZ, ((C962000b23) obj).LIZ);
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
        sb.append("Style(overTime=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C962000b23() {
        this(null);
    }

    public C962000b23(Integer num) {
        this.LIZ = num;
    }
}
