package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.126r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197442126r extends AnonymousClass1292 {
    public final Integer LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C197442126r)) {
            return false;
        }
        C197442126r c197442126r = (C197442126r) obj;
        return Intrinsics.areEqual(this.LIZ, c197442126r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c197442126r.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueueError(code=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C197442126r(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
