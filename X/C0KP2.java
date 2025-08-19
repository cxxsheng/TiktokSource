package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KP2, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KP2<R> extends C0KP4<R> {
    public final String LIZIZ;
    public final Throwable LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0KP2)) {
            return false;
        }
        C0KP2 c0kp2 = (C0KP2) obj;
        return Intrinsics.areEqual(this.LIZIZ, c0kp2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0kp2.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Throwable th = this.LIZJ;
        return iHashCode + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Failed(message=");
        sb.append(this.LIZIZ);
        sb.append(", error=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0KP2(String str, Throwable th) {
        this.LIZIZ = str;
        this.LIZJ = th;
    }
}
