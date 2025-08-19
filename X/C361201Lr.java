package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Lr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C361201Lr {

    @SerializedName("sampling_percent")
    public final Integer LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C361201Lr) && Intrinsics.areEqual(this.LIZ, ((C361201Lr) obj).LIZ);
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
        sb.append("RuleConfig(samplingPercent=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C361201Lr() {
        this(null);
    }

    public C361201Lr(Integer num) {
        this.LIZ = num;
    }
}
