package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vmB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759400vmB {
    public final String LIZ;
    public final Throwable LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1759400vmB)) {
            return false;
        }
        C1759400vmB c1759400vmB = (C1759400vmB) obj;
        return Intrinsics.areEqual(this.LIZ, c1759400vmB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1759400vmB.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Throwable th = this.LIZIZ;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlogParams(msg=");
        sb.append(this.LIZ);
        sb.append(", error=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1759400vmB(String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = msg;
        this.LIZIZ = th;
    }
}
