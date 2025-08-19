package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CdT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2239001CdT {
    public final String LIZ;
    public final long LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2239001CdT)) {
            return false;
        }
        C2239001CdT c2239001CdT = (C2239001CdT) obj;
        return Intrinsics.areEqual(this.LIZ, c2239001CdT.LIZ) && this.LIZIZ == c2239001CdT.LIZIZ && this.LIZJ == c2239001CdT.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        return ((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(this.LIZ);
        sb.append('*');
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2239001CdT(String eventToken, long j, int i) {
        Intrinsics.checkNotNullParameter(eventToken, "eventToken");
        this.LIZ = eventToken;
        this.LIZIZ = j;
        this.LIZJ = i;
    }
}
