package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UYY, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UYY {
    public Map<Integer, C0UYX> LIZ;

    public C0UYY() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0UYY) && Intrinsics.areEqual(this.LIZ, ((C0UYY) obj).LIZ);
    }

    public final int hashCode() {
        Map<Integer, C0UYX> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicIds(infos=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UYY(Object obj) {
        this.LIZ = null;
    }
}
