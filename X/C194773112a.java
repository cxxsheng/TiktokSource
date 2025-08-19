package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.112a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194773112a {
    public final int LIZ;
    public final Throwable LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C194773112a)) {
            return false;
        }
        C194773112a c194773112a = (C194773112a) obj;
        return this.LIZ == c194773112a.LIZ && Intrinsics.areEqual(this.LIZIZ, c194773112a.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Throwable th = this.LIZIZ;
        return i + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadingState(state=");
        sb.append(this.LIZ);
        sb.append(", throwable=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C194773112a(int i, Throwable th) {
        this.LIZ = i;
        this.LIZIZ = th;
    }

    public static C194773112a LIZ(C194773112a c194773112a, int i) {
        Throwable th = c194773112a.LIZIZ;
        c194773112a.getClass();
        return new C194773112a(i, th);
    }
}
