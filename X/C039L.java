package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.039L, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C039L implements C039G {
    public final Exception LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C039L) && Intrinsics.areEqual(this.LIZ, ((C039L) obj).LIZ);
    }

    public final int hashCode() {
        Exception exc = this.LIZ;
        if (exc == null) {
            return 0;
        }
        return exc.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowLoadErrorPayload(exception=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C039L() {
        this(null);
    }

    public C039L(Exception exc) {
        this.LIZ = exc;
    }
}
