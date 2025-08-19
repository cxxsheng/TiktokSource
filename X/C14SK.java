package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14SK, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14SK<V> extends C14SL {
    public final V LIZIZ;

    public final int hashCode() {
        V v = this.LIZIZ;
        if (v != null) {
            return v.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Success: ");
        sb.append(this.LIZIZ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C14SK(C17GJ c17gj) {
        this.LIZIZ = c17gj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C14SK) && Intrinsics.areEqual(this.LIZIZ, ((C14SK) obj).LIZIZ)) {
            return true;
        }
        return false;
    }
}
