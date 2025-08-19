package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hEc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1200430hEc {
    public final C0Z0P LIZ;
    public final C1184690gpE LIZIZ;
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1200430hEc)) {
            return false;
        }
        C1200430hEc c1200430hEc = (C1200430hEc) obj;
        return Intrinsics.areEqual(this.LIZ, c1200430hEc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1200430hEc.LIZIZ) && this.LIZJ == c1200430hEc.LIZJ;
    }

    public final int hashCode() {
        C0Z0P c0z0p = this.LIZ;
        int iHashCode = (c0z0p == null ? 0 : c0z0p.hashCode()) * 31;
        C1184690gpE c1184690gpE = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1184690gpE != null ? c1184690gpE.hashCode() : 0)) * 31;
        long j = this.LIZJ;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SSERequestEnv(requestParamsWrapper=");
        sb.append(this.LIZ);
        sb.append(", resultExtra=");
        sb.append(this.LIZIZ);
        sb.append(", aiPlaceHolderReceiveTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1200430hEc(C0Z0P c0z0p, C1184690gpE c1184690gpE, long j) {
        this.LIZ = c0z0p;
        this.LIZIZ = c1184690gpE;
        this.LIZJ = j;
    }
}
