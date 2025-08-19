package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X2H, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X2H<A, B, C> {
    public final A LIZ;
    public final B LIZIZ;
    public final C LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0X2H)) {
            return false;
        }
        C0X2H c0x2h = (C0X2H) obj;
        return Intrinsics.areEqual(this.LIZ, c0x2h.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0x2h.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0x2h.LIZJ);
    }

    public final int hashCode() {
        A a = this.LIZ;
        int iHashCode = (a == null ? 0 : a.hashCode()) * 31;
        B b = this.LIZIZ;
        int iHashCode2 = (iHashCode + (b == null ? 0 : b.hashCode())) * 31;
        C c = this.LIZJ;
        return iHashCode2 + (c != null ? c.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Tuple(first=");
        sb.append(this.LIZ);
        sb.append(", second=");
        sb.append(this.LIZIZ);
        sb.append(", third=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0X2H(A a, B b, C c) {
        this.LIZ = a;
        this.LIZIZ = b;
        this.LIZJ = c;
    }
}
