package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01PF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01PF {
    public final Map<String, ? extends Object> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01PF) && Intrinsics.areEqual(this.LIZ, ((C01PF) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, ? extends Object> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BuyTrackParam(trackParams=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01PF() {
        this(null);
    }

    public C01PF(Map<String, ? extends Object> map) {
        this.LIZ = map;
    }
}
