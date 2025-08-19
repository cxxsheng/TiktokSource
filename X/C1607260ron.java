package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.Throwable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ron, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607260ron<E extends Throwable> extends AbstractC1607270roo {
    public final E LIZIZ;

    public final int hashCode() {
        return this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Failure: ");
        sb.append(this.LIZIZ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C1607260ron(E error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.LIZIZ = error;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C1607260ron) && Intrinsics.areEqual(this.LIZIZ, ((C1607260ron) obj).LIZIZ)) {
            return true;
        }
        return false;
    }
}
