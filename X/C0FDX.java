package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FDX, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FDX extends C0FDV {
    public final Throwable LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FDX)) {
            return false;
        }
        C0FDX c0fdx = (C0FDX) obj;
        return Intrinsics.areEqual(this.LIZ, c0fdx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0fdx.LIZIZ) && this.LIZJ == c0fdx.LIZJ;
    }

    public final int hashCode() {
        Throwable th = this.LIZ;
        int iHashCode = (th == null ? 0 : th.hashCode()) * 31;
        String str = this.LIZIZ;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactLoadError(throwable: ");
        sb.append(this.LIZ);
        sb.append(", isLoadMore: ");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0FDX(String str, Throwable th, boolean z) {
        this.LIZ = th;
        this.LIZIZ = str;
        this.LIZJ = z;
    }
}
