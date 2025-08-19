package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XOJ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XOJ {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XOJ)) {
            return false;
        }
        C0XOJ c0xoj = (C0XOJ) obj;
        return this.LIZ == c0xoj.LIZ && Intrinsics.areEqual(this.LIZIZ, c0xoj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0xoj.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LastBubbleInfo(showTimeStamp=");
        sb.append(this.LIZ);
        sb.append(", businessId=");
        sb.append(this.LIZIZ);
        sb.append(", itemId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0XOJ(long j, String businessId, String str) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.LIZ = j;
        this.LIZIZ = businessId;
        this.LIZJ = str;
    }
}
