package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06De, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1613106De {
    public final String LIZ;
    public final long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1613106De)) {
            return false;
        }
        C1613106De c1613106De = (C1613106De) obj;
        return Intrinsics.areEqual(this.LIZ, c1613106De.LIZ) && this.LIZIZ == c1613106De.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HighlightTipsParams(tipsContent=");
        sb.append(this.LIZ);
        sb.append(", tipsDuration=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1613106De() {
        this(null, 8000L);
    }

    public C1613106De(String str, long j) {
        this.LIZ = str;
        this.LIZIZ = j;
    }
}
