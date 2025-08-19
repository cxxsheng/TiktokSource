package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rom, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607250rom<V> extends AbstractC1607270roo {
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

    public C1607250rom(V v) {
        this.LIZIZ = v;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C1607250rom) && Intrinsics.areEqual(this.LIZIZ, ((C1607250rom) obj).LIZIZ)) {
            return true;
        }
        return false;
    }
}
