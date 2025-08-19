package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IQ9, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IQ9<T> {
    public final T LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0IQ9) && Intrinsics.areEqual(this.LIZ, ((C0IQ9) obj).LIZ);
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
        sb.append("SideBarResult(result=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0IQ9(T t2) {
        this.LIZ = t2;
    }
}
