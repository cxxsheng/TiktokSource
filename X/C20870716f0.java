package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16f0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20870716f0 {
    public final AbstractC20930516oe LIZ;
    public final InterfaceC20910516lQ LIZIZ;
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20870716f0)) {
            return false;
        }
        C20870716f0 c20870716f0 = (C20870716f0) obj;
        return Intrinsics.areEqual(this.LIZ, c20870716f0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20870716f0.LIZIZ) && this.LIZJ == c20870716f0.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        InterfaceC20910516lQ interfaceC20910516lQ = this.LIZIZ;
        int iHashCode2 = interfaceC20910516lQ == null ? 0 : interfaceC20910516lQ.hashCode();
        long j = this.LIZJ;
        return ((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiPkBeforeFinishData(pkStateBeforeFinish=");
        sb.append(this.LIZ);
        sb.append(", battleSetting=");
        sb.append(this.LIZIZ);
        sb.append(", timestamp=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20870716f0(AbstractC20930516oe pkStateBeforeFinish, InterfaceC20910516lQ interfaceC20910516lQ) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(pkStateBeforeFinish, "pkStateBeforeFinish");
        this.LIZ = pkStateBeforeFinish;
        this.LIZIZ = interfaceC20910516lQ;
        this.LIZJ = jCurrentTimeMillis;
    }
}
