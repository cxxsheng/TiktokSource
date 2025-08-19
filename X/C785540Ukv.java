package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ukv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785540Ukv<R> extends AbstractC785550Ukw {
    public final R LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C785540Ukv) && Intrinsics.areEqual(this.LIZ, ((C785540Ukv) obj).LIZ);
    }

    public final int hashCode() {
        R r = this.LIZ;
        if (r == null) {
            return 0;
        }
        return r.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Right(b=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C785540Ukv(R r) {
        this.LIZ = r;
    }
}
