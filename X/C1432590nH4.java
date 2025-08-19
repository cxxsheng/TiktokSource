package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nH4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1432590nH4<R> extends AbstractC1432720nHH {
    public final Throwable LIZ;
    public final R LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1432590nH4)) {
            return false;
        }
        C1432590nH4 c1432590nH4 = (C1432590nH4) obj;
        return Intrinsics.areEqual(this.LIZ, c1432590nH4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1432590nH4.LIZIZ);
    }

    public final int hashCode() {
        Throwable th = this.LIZ;
        int iHashCode = (th == null ? 0 : th.hashCode()) * 31;
        R r = this.LIZIZ;
        return iHashCode + (r != null ? r.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Error(exception=");
        sb.append(this.LIZ);
        sb.append(", trace=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1432590nH4(C1432580nH3 c1432580nH3, Throwable th) {
        this.LIZ = th;
        this.LIZIZ = c1432580nH3;
    }
}
