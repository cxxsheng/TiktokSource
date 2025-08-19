package X;

import com.bytedance.ies.fluent2.net.RequestType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ADJ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ADJ extends C1ADX {
    public final RequestType LIZ;
    public final Throwable LIZIZ;

    @Override // X.C1ADX
    public final RequestType LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = this.LIZ.hashCode() * 31;
        Throwable th = this.LIZIZ;
        if (th == null) {
            iHashCode = 0;
        } else {
            iHashCode = th.hashCode();
        }
        return iHashCode2 + iHashCode;
    }

    @Override // X.C1ADX
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ErrorStatus(requestType=");
        sb.append(this.LIZ);
        sb.append(", throwable=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1ADJ)) {
            return false;
        }
        C1ADJ c1adj = (C1ADJ) obj;
        if (this.LIZ == c1adj.LIZ && Intrinsics.areEqual(this.LIZIZ, c1adj.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C1ADJ(RequestType requestType, Throwable th) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        this.LIZ = requestType;
        this.LIZIZ = th;
    }
}
