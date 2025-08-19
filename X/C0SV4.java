package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SV4, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SV4 {
    public final Exception LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SV4)) {
            return false;
        }
        C0SV4 c0sv4 = (C0SV4) obj;
        return Intrinsics.areEqual(this.LIZ, c0sv4.LIZ) && this.LIZIZ == c0sv4.LIZIZ;
    }

    public final int hashCode() {
        Exception exc = this.LIZ;
        return ((exc == null ? 0 : exc.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExceptionResultData(exception=");
        sb.append(this.LIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0SV4(Exception exc, int i) {
        this.LIZ = exc;
        this.LIZIZ = i;
    }
}
