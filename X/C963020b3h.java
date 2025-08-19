package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b3h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963020b3h {
    public final boolean LIZ;
    public final Throwable LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963020b3h)) {
            return false;
        }
        C963020b3h c963020b3h = (C963020b3h) obj;
        return this.LIZ == c963020b3h.LIZ && Intrinsics.areEqual(this.LIZIZ, c963020b3h.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Throwable th = this.LIZIZ;
        return i + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RealUpdateDatabaseResponse(status=");
        sb.append(this.LIZ);
        sb.append(", throwable=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C963020b3h(Throwable th, boolean z) {
        this.LIZ = z;
        this.LIZIZ = th;
    }
}
