package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07wq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2068907wq {
    public Boolean LIZ;
    public Integer LIZIZ;

    public C2068907wq() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2068907wq)) {
            return false;
        }
        C2068907wq c2068907wq = (C2068907wq) obj;
        return Intrinsics.areEqual(this.LIZ, c2068907wq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2068907wq.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InsertVerification(canInsert=");
        sb.append(this.LIZ);
        sb.append(", duplicateIndex=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2068907wq(int i) {
        this.LIZ = Boolean.FALSE;
        this.LIZIZ = -1;
    }
}
