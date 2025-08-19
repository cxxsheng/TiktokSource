package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02S5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02S5<T> {
    public T LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C02S5) && Intrinsics.areEqual(this.LIZ, ((C02S5) obj).LIZ);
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
        sb.append("DelegateBean(value=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C02S5(T t2) {
        this.LIZ = t2;
    }
}
