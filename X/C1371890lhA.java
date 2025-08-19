package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lhA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371890lhA<T> extends AbstractC1371870lh8<T> {
    public final T LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1371890lhA) && Intrinsics.areEqual(this.LIZ, ((C1371890lhA) obj).LIZ);
    }

    public final int hashCode() {
        T t2 = this.LIZ;
        if (t2 == null) {
            return 0;
        }
        return t2.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Success(data=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1371890lhA(T t2) {
        this.LIZ = t2;
    }
}
