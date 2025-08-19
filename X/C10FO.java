package X;

import com.bytedance.ies.fluent.net.RequestType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10FO, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10FO extends C10FP {
    public final RequestType LIZ;
    public final Throwable LIZIZ;

    @Override // X.C10FP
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

    @Override // X.C10FP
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
        if (!(obj instanceof C10FO)) {
            return false;
        }
        C10FO c10fo = (C10FO) obj;
        if (this.LIZ == c10fo.LIZ && Intrinsics.areEqual(this.LIZIZ, c10fo.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C10FO(RequestType requestType, Throwable th) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        this.LIZ = requestType;
        this.LIZIZ = th;
    }
}
