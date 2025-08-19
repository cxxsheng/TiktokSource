package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVQ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CVQ {
    public Integer LIZ;
    public Integer LIZIZ;

    public C0CVQ() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CVQ)) {
            return false;
        }
        C0CVQ c0cvq = (C0CVQ) obj;
        return Intrinsics.areEqual(this.LIZ, c0cvq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cvq.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftShowInfo(showTimes=");
        sb.append(this.LIZ);
        sb.append(", showTimesInFirstScreen=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CVQ(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
    }
}
