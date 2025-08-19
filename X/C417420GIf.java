package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GIf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417420GIf extends C0GKX {
    public final Integer LIZ;

    public C417420GIf() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C417420GIf) && Intrinsics.areEqual(this.LIZ, ((C417420GIf) obj).LIZ);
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
        sb.append("CountLimit(count=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C417420GIf(int i) {
        this.LIZ = -1;
    }
}
