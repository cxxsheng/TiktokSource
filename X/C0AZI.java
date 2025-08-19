package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AZI, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AZI {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AZI)) {
            return false;
        }
        C0AZI c0azi = (C0AZI) obj;
        return this.LIZ == c0azi.LIZ && Intrinsics.areEqual(this.LIZIZ, c0azi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0azi.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0azi.LIZLLL);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefreshInfo(timestamp=");
        sb.append(this.LIZ);
        sb.append(", from=");
        sb.append(this.LIZIZ);
        sb.append(", logId=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0AZI(long j, String from, String str, String str2) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = j;
        this.LIZIZ = from;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
