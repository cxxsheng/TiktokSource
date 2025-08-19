package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07pH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2022007pH {
    public final Integer LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2022007pH) && Intrinsics.areEqual(this.LIZ, ((C2022007pH) obj).LIZ);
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
        sb.append("AiShareModuleConfig(shareMaskMarginH=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2022007pH() {
        this(null);
    }

    public C2022007pH(Integer num) {
        this.LIZ = num;
    }
}
