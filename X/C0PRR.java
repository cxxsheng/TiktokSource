package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PRR, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PRR<T> {
    public final String LIZ;
    public final T LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0PRR)) {
            return false;
        }
        C0PRR c0prr = (C0PRR) obj;
        return Intrinsics.areEqual(this.LIZ, c0prr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0prr.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        T t2 = this.LIZIZ;
        return iHashCode + (t2 == null ? 0 : t2.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportNode(path=");
        sb.append(this.LIZ);
        sb.append(", param=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0PRR(String path, T t2) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = path;
        this.LIZIZ = t2;
    }
}
