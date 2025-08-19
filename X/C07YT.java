package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07YT, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07YT {
    public final String LIZ;
    public final Throwable LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C07YT)) {
            return false;
        }
        C07YT c07yt = (C07YT) obj;
        return Intrinsics.areEqual(this.LIZ, c07yt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c07yt.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Throwable th = this.LIZIZ;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardAlogParams(msg=");
        sb.append(this.LIZ);
        sb.append(", error=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C07YT(String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = msg;
        this.LIZIZ = th;
    }
}
