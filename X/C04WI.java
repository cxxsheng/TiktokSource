package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04WI, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04WI<T> {
    public final T LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C04WI) && Intrinsics.areEqual(this.LIZ, ((C04WI) obj).LIZ);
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
        sb.append("NullableData(data=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C04WI(T t2) {
        this.LIZ = t2;
    }
}
