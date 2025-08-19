package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UV9, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UV9 {
    public final List<C958870ax0> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0UV9) && Intrinsics.areEqual(this.LIZ, ((C0UV9) obj).LIZ);
    }

    public final int hashCode() {
        List<C958870ax0> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StrategyEntity(colorRingStatus=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UV9() {
        this(null);
    }

    public C0UV9(List<C958870ax0> list) {
        this.LIZ = list;
    }
}
