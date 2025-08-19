package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o1a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1461430o1a {
    public C1461420o1Z LIZ;
    public C1461420o1Z LIZIZ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1461430o1a)) {
            return false;
        }
        C1461430o1a c1461430o1a = (C1461430o1a) obj;
        return Intrinsics.areEqual(this.LIZ, c1461430o1a.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1461430o1a.LIZIZ);
    }

    public final int hashCode() {
        C1461420o1Z c1461420o1Z = this.LIZ;
        int iHashCode = (c1461420o1Z == null ? 0 : c1461420o1Z.hashCode()) * 31;
        C1461420o1Z c1461420o1Z2 = this.LIZIZ;
        return iHashCode + (c1461420o1Z2 != null ? c1461420o1Z2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DoubleTabEvent(first=");
        sb.append(this.LIZ);
        sb.append(", second=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1461430o1a(C1461420o1Z c1461420o1Z) {
        this.LIZ = c1461420o1Z;
    }
}
