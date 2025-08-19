package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P2Q, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P2Q {
    public int LIZ;
    public String LIZIZ;
    public C642330P1g LIZJ;

    public C0P2Q() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0P2Q)) {
            return false;
        }
        C0P2Q c0p2q = (C0P2Q) obj;
        return this.LIZ == c0p2q.LIZ && Intrinsics.areEqual(this.LIZIZ, c0p2q.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0p2q.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C642330P1g c642330P1g = this.LIZJ;
        return iHashCode + (c642330P1g != null ? c642330P1g.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RTCServerMixParam(maxBitrateKbps=");
        sb.append(this.LIZ);
        sb.append(", streamTaskId=");
        sb.append(this.LIZIZ);
        sb.append(", mixVideoParam=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0P2Q(int i) {
        this.LIZ = 0;
        this.LIZIZ = null;
        this.LIZJ = null;
    }
}
