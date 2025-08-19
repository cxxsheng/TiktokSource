package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xGC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1816450xGC {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1816450xGC)) {
            return false;
        }
        C1816450xGC c1816450xGC = (C1816450xGC) obj;
        return Intrinsics.areEqual(this.LIZ, c1816450xGC.LIZ) && this.LIZIZ == c1816450xGC.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1816450xGC.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LIZJ;
        return i + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApiRequestInfo(api=");
        sb.append(this.LIZ);
        sb.append(", startTime=");
        sb.append(this.LIZIZ);
        sb.append(", source=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1816450xGC() {
        this(null, 0L, null);
    }

    public C1816450xGC(String str, long j, String str2) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = str2;
    }
}
