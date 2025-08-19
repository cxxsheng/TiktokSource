package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ADL, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ADL<RequestParam> {
    public final C10FP LIZ;
    public final RequestParam LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1ADL)) {
            return false;
        }
        C1ADL c1adl = (C1ADL) obj;
        return Intrinsics.areEqual(this.LIZ, c1adl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1adl.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        RequestParam requestparam = this.LIZIZ;
        return iHashCode + (requestparam == null ? 0 : requestparam.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestStatus(statusType=");
        sb.append(this.LIZ);
        sb.append(", requestParam=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1ADL(C10FP statusType, RequestParam requestparam) {
        Intrinsics.checkNotNullParameter(statusType, "statusType");
        this.LIZ = statusType;
        this.LIZIZ = requestparam;
    }
}
