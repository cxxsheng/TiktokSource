package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ihq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477870Ihq {
    public final Object LIZ;
    public final long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C477870Ihq)) {
            return false;
        }
        C477870Ihq c477870Ihq = (C477870Ihq) obj;
        return Intrinsics.areEqual(this.LIZ, c477870Ihq.LIZ) && this.LIZIZ == c477870Ihq.LIZIZ;
    }

    public final int hashCode() {
        Object obj = this.LIZ;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        long j = this.LIZIZ;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeatureCache(value=");
        sb.append(this.LIZ);
        sb.append(", expiredTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C477870Ihq(Object obj, long j) {
        this.LIZ = obj;
        this.LIZIZ = j;
    }
}
