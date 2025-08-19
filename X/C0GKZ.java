package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GKZ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GKZ extends C0GKX {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0GKZ) && Intrinsics.areEqual(this.LIZ, ((C0GKZ) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CANCEL(reason=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GKZ() {
        this(null);
    }

    public C0GKZ(String str) {
        this.LIZ = str;
    }
}
