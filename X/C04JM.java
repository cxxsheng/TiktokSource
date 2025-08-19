package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04JM, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04JM extends C1128804Mx {
    public final C1139804Rd LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C04JM) && Intrinsics.areEqual(this.LIZ, ((C04JM) obj).LIZ);
    }

    public final int hashCode() {
        C1139804Rd c1139804Rd = this.LIZ;
        if (c1139804Rd == null) {
            return 0;
        }
        return c1139804Rd.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnHorizontalPlayEventData(horizontalPlayEvent=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C04JM() {
        this(null);
    }

    public C04JM(C1139804Rd c1139804Rd) {
        this.LIZ = c1139804Rd;
    }
}
