package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2080907ym {
    public final boolean LIZ;
    public final Exception LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2080907ym)) {
            return false;
        }
        C2080907ym c2080907ym = (C2080907ym) obj;
        return this.LIZ == c2080907ym.LIZ && Intrinsics.areEqual(this.LIZIZ, c2080907ym.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Exception exc = this.LIZIZ;
        return i + (exc == null ? 0 : exc.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowUserResult(success=");
        sb.append(this.LIZ);
        sb.append(", exception=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2080907ym(boolean z, Exception exc) {
        this.LIZ = z;
        this.LIZIZ = exc;
    }
}
