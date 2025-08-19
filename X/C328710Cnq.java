package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cnq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328710Cnq {
    public final Long LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C328710Cnq) && Intrinsics.areEqual(this.LIZ, ((C328710Cnq) obj).LIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LastPageState(auctionStatus=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C328710Cnq() {
        this(null);
    }

    public C328710Cnq(Long l) {
        this.LIZ = l;
    }
}
