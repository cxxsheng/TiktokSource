package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.126o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197439126o extends AnonymousClass1292 {
    public final Integer LIZ;
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C197439126o)) {
            return false;
        }
        C197439126o c197439126o = (C197439126o) obj;
        return Intrinsics.areEqual(this.LIZ, c197439126o.LIZ) && Intrinsics.areEqual(this.LIZIZ, c197439126o.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContinueLastQueue(ranking=");
        sb.append(this.LIZ);
        sb.append(", waitingTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C197439126o(Integer num, Long l) {
        this.LIZ = num;
        this.LIZIZ = l;
    }
}
