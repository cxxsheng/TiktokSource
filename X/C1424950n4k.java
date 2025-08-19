package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n4k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1424950n4k {
    public final boolean LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;

    public C1424950n4k() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1424950n4k)) {
            return false;
        }
        C1424950n4k c1424950n4k = (C1424950n4k) obj;
        return this.LIZ == c1424950n4k.LIZ && Intrinsics.areEqual(this.LIZIZ, c1424950n4k.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1424950n4k.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Integer num = this.LIZIZ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupContainerBusinessState(isRunning=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", currentPayload=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1424950n4k(int i) {
        this(false, null, null);
    }

    public C1424950n4k(boolean z, Integer num, String str) {
        this.LIZ = z;
        this.LIZIZ = num;
        this.LIZJ = str;
    }
}
