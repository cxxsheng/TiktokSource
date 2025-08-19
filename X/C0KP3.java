package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KP3, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KP3<R> extends C0KP4<R> {
    public final R LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0KP3) && Intrinsics.areEqual(this.LIZIZ, ((C0KP3) obj).LIZIZ);
    }

    public final int hashCode() {
        R r = this.LIZIZ;
        if (r == null) {
            return 0;
        }
        return r.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Succeed(data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0KP3(R r) {
        this.LIZIZ = r;
    }
}
