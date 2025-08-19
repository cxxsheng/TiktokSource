package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eOO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091170eOO {
    public final String LIZ;
    public final long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1091170eOO)) {
            return false;
        }
        C1091170eOO c1091170eOO = (C1091170eOO) obj;
        return Intrinsics.areEqual(this.LIZ, c1091170eOO.LIZ) && this.LIZIZ == c1091170eOO.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LaunchRecord(aid=");
        sb.append(this.LIZ);
        sb.append(", timestamp=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1091170eOO(String str, long j) {
        this.LIZ = str;
        this.LIZIZ = j;
    }
}
