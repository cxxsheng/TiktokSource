package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.126p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197440126p extends AnonymousClass1292 {
    public final Integer LIZ;
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C197440126p)) {
            return false;
        }
        C197440126p c197440126p = (C197440126p) obj;
        return Intrinsics.areEqual(this.LIZ, c197440126p.LIZ) && Intrinsics.areEqual(this.LIZIZ, c197440126p.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueueStart(ranking=");
        sb.append(this.LIZ);
        sb.append(", waitingTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C197440126p(Integer num, Long l) {
        this.LIZ = num;
        this.LIZIZ = l;
    }
}
