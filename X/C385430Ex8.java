package X;

import com.bytedance.kmp.live.commonui.feed.QueryType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ex8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C385430Ex8<P> {
    public final QueryType LIZ;
    public final P LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C385430Ex8)) {
            return false;
        }
        C385430Ex8 c385430Ex8 = (C385430Ex8) obj;
        return this.LIZ == c385430Ex8.LIZ && Intrinsics.areEqual(this.LIZIZ, c385430Ex8.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        P p = this.LIZIZ;
        return iHashCode + (p == null ? 0 : p.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestParam(requestType=");
        sb.append(this.LIZ);
        sb.append(", requestExtra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C385430Ex8(QueryType requestType, P p) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        this.LIZ = requestType;
        this.LIZIZ = p;
    }
}
