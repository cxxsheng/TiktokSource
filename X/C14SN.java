package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.Exception;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14SN, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14SN<E extends Exception> extends C14SL {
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

    public C14SN(E error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.LIZIZ = error;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C14SN) && Intrinsics.areEqual(this.LIZIZ, ((C14SN) obj).LIZIZ)) {
            return true;
        }
        return false;
    }
}
