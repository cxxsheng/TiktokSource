package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.068W, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C068W {
    public C068V LIZ;
    public C068V LIZIZ;

    public C068W() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C068W)) {
            return false;
        }
        C068W c068w = (C068W) obj;
        return Intrinsics.areEqual(this.LIZ, c068w.LIZ) && Intrinsics.areEqual(this.LIZIZ, c068w.LIZIZ);
    }

    public final int hashCode() {
        C068V c068v = this.LIZ;
        int iHashCode = (c068v == null ? 0 : c068v.hashCode()) * 31;
        C068V c068v2 = this.LIZIZ;
        return iHashCode + (c068v2 != null ? c068v2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZoomPair(front=");
        sb.append(this.LIZ);
        sb.append(", back=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C068W(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
    }
}
