package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DZW, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DZW implements C039G {
    public final Boolean LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1DZW) && Intrinsics.areEqual(this.LIZ, ((C1DZW) obj).LIZ);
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
        sb.append("HiddenChangedPayload(hidden=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1DZW() {
        this(null);
    }

    public C1DZW(Boolean bool) {
        this.LIZ = bool;
    }
}
