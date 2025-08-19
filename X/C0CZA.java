package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZA, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CZA {
    public final Boolean LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0CZA) && Intrinsics.areEqual(this.LIZ, ((C0CZA) obj).LIZ);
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
        sb.append("ADVCacheData(hasOriginalSound=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CZA() {
        this(null);
    }

    public C0CZA(Boolean bool) {
        this.LIZ = bool;
    }
}
