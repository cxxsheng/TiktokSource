package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CX5, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CX5 {
    public final Object LIZ;

    public C0CX5() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0CX5) && Intrinsics.areEqual(this.LIZ, ((C0CX5) obj).LIZ);
    }

    public final int hashCode() {
        Object obj = this.LIZ;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoAutoOptConfig(any=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CX5(int i) {
        this.LIZ = null;
    }
}
