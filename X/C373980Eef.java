package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373980Eef<A, B> {
    public final A LIZ;
    public final B LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C373980Eef)) {
            return false;
        }
        C373980Eef c373980Eef = (C373980Eef) obj;
        return Intrinsics.areEqual(this.LIZ, c373980Eef.LIZ) && Intrinsics.areEqual(this.LIZIZ, c373980Eef.LIZIZ);
    }

    public final int hashCode() {
        A a = this.LIZ;
        int iHashCode = (a == null ? 0 : a.hashCode()) * 31;
        B b = this.LIZIZ;
        return iHashCode + (b != null ? b.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemStateTuple2(a=");
        sb.append(this.LIZ);
        sb.append(", b=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C373980Eef(A a, B b) {
        this.LIZ = a;
        this.LIZIZ = b;
    }
}
