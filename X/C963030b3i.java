package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b3i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963030b3i {
    public final String LIZ;
    public final Throwable LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963030b3i)) {
            return false;
        }
        C963030b3i c963030b3i = (C963030b3i) obj;
        return Intrinsics.areEqual(this.LIZ, c963030b3i.LIZ) && Intrinsics.areEqual(this.LIZIZ, c963030b3i.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Throwable th = this.LIZIZ;
        return iHashCode + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TempoExprErrorInfo(expr=");
        sb.append(this.LIZ);
        sb.append(", throwable=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C963030b3i() {
        this(null, null);
    }

    public C963030b3i(String str, Throwable th) {
        this.LIZ = str;
        this.LIZIZ = th;
    }
}
