package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t43, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1655160t43 {
    public final Long LIZ;
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1655160t43)) {
            return false;
        }
        C1655160t43 c1655160t43 = (C1655160t43) obj;
        return Intrinsics.areEqual(this.LIZ, c1655160t43.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1655160t43.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeRecord(startTime=");
        sb.append(this.LIZ);
        sb.append(", endTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1655160t43(Long l, Long l2) {
        this.LIZ = l;
        this.LIZIZ = l2;
    }
}
