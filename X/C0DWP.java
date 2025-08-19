package X;

import com.bytedance.jedi.arch.Async;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DWP, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DWP<T> extends Async<T> {
    public final T LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0DWP) && Intrinsics.areEqual(this.LIZ, ((C0DWP) obj).LIZ);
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
        sb.append("Success(value=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.jedi.arch.Async
    public final T invoke() {
        return this.LIZ;
    }

    public C0DWP(T t2) {
        this.LIZ = t2;
    }
}
