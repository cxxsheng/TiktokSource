package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n4f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1424900n4f {
    public final C1424910n4g LIZ;
    public final String LIZIZ = "";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1424900n4f)) {
            return false;
        }
        C1424900n4f c1424900n4f = (C1424900n4f) obj;
        return Intrinsics.areEqual(this.LIZ, c1424900n4f.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1424900n4f.LIZIZ);
    }

    public final int hashCode() {
        C1424910n4g c1424910n4g = this.LIZ;
        int iHashCode = (c1424910n4g == null ? 0 : c1424910n4g.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InterceptResult(data=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1424900n4f(C1424910n4g c1424910n4g) {
        this.LIZ = c1424910n4g;
    }
}
