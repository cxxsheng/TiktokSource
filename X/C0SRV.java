package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SRV, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SRV {
    public final long LIZ;
    public final boolean LIZIZ;
    public C0SRV LIZJ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SRV)) {
            return false;
        }
        C0SRV c0srv = (C0SRV) obj;
        return this.LIZ == c0srv.LIZ && this.LIZIZ == c0srv.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0srv.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        C0SRV c0srv = this.LIZJ;
        return i + (c0srv == null ? 0 : c0srv.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrackTimeNode(time=");
        sb.append(this.LIZ);
        sb.append(", isSlotStart=");
        sb.append(this.LIZIZ);
        sb.append(", nextNode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0SRV(long j, boolean z) {
        this.LIZ = j;
        this.LIZIZ = z;
    }
}
