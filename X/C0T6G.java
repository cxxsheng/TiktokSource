package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T6G, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T6G {
    public volatile Long LIZ;
    public volatile Long LIZIZ;

    public C0T6G() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0T6G)) {
            return false;
        }
        C0T6G c0t6g = (C0T6G) obj;
        return Intrinsics.areEqual(this.LIZ, c0t6g.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0t6g.LIZIZ);
    }

    public final int hashCode() {
        return ((this.LIZ == null ? 0 : this.LIZ.hashCode()) * 31) + (this.LIZIZ != null ? this.LIZIZ.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeRange(start=");
        sb.append(this.LIZ);
        sb.append(", end=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0T6G(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
    }
}
