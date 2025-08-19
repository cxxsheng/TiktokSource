package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b3j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963040b3j {
    public final int LIZ;
    public final Throwable LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963040b3j)) {
            return false;
        }
        C963040b3j c963040b3j = (C963040b3j) obj;
        return this.LIZ == c963040b3j.LIZ && Intrinsics.areEqual(this.LIZIZ, c963040b3j.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Throwable th = this.LIZIZ;
        return i + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongImageErrorData(code=");
        sb.append(this.LIZ);
        sb.append(", throwable=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C963040b3j(int i, Throwable th) {
        this.LIZ = i;
        this.LIZIZ = th;
    }
}
