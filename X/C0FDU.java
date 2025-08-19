package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FDU, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FDU extends C0FDV {
    public final Throwable LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FDU)) {
            return false;
        }
        C0FDU c0fdu = (C0FDU) obj;
        return Intrinsics.areEqual(this.LIZ, c0fdu.LIZ) && this.LIZIZ == c0fdu.LIZIZ;
    }

    public final int hashCode() {
        Throwable th = this.LIZ;
        return ((th == null ? 0 : th.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactLoadError(throwable: ");
        sb.append(this.LIZ);
        sb.append(", isLoadMore: ");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0FDU(Throwable th, boolean z) {
        this.LIZ = th;
        this.LIZIZ = z;
    }
}
