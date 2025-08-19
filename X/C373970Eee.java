package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373970Eee<A> {
    public final A LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C373970Eee) && Intrinsics.areEqual(this.LIZ, ((C373970Eee) obj).LIZ);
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
        sb.append("StateTuple1(a=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C373970Eee(A a) {
        this.LIZ = a;
    }
}
