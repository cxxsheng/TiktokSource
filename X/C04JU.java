package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04JU, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04JU extends C1128804Mx {
    public final Boolean LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C04JU) && Intrinsics.areEqual(this.LIZ, ((C04JU) obj).LIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnSetUserVisibleHintData(isVisibleToUser=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C04JU() {
        this(null);
    }

    public C04JU(Boolean bool) {
        this.LIZ = bool;
    }
}
