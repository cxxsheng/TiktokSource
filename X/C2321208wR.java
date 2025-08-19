package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08wR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2321208wR<A> {
    public final A LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2321208wR) && Intrinsics.areEqual(this.LIZ, ((C2321208wR) obj).LIZ);
    }

    public final int hashCode() {
        A a = this.LIZ;
        if (a == null) {
            return 0;
        }
        return a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EzTuple1(a=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2321208wR(A a) {
        this.LIZ = a;
    }
}
