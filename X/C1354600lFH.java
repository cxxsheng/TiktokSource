package X;

import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lFH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1354600lFH {
    public final ConnectionState LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1354600lFH)) {
            return false;
        }
        C1354600lFH c1354600lFH = (C1354600lFH) obj;
        return this.LIZ == c1354600lFH.LIZ && Intrinsics.areEqual(this.LIZIZ, c1354600lFH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1354600lFH.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    static {
        new C1354600lFH(ConnectionState.CONNECTION_UNKNOWN, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("state + ");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public C1354600lFH(ConnectionState state, String str) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
        this.LIZIZ = str;
        this.LIZJ = null;
    }
}
