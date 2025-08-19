package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EvW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384430EvW {
    public final C384420EvV LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C384430EvW) && Intrinsics.areEqual(this.LIZ, ((C384430EvW) obj).LIZ);
    }

    public final int hashCode() {
        C384420EvV c384420EvV = this.LIZ;
        if (c384420EvV == null) {
            return 0;
        }
        return c384420EvV.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopAreaState(titleConfig=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C384430EvW() {
        this(null);
    }

    public C384430EvW(C384420EvV c384420EvV) {
        this.LIZ = c384420EvV;
    }
}
