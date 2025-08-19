package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Qz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1903807Qz {
    public final String LIZ;
    public final Throwable LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1903807Qz)) {
            return false;
        }
        C1903807Qz c1903807Qz = (C1903807Qz) obj;
        return Intrinsics.areEqual(this.LIZ, c1903807Qz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1903807Qz.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Throwable th = this.LIZIZ;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimpleAlogArgs(msg=");
        sb.append(this.LIZ);
        sb.append(", error=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1903807Qz(String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = msg;
        this.LIZIZ = th;
    }
}
