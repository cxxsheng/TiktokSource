package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j37, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1270180j37 {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1270180j37)) {
            return false;
        }
        C1270180j37 c1270180j37 = (C1270180j37) obj;
        return Intrinsics.areEqual(this.LIZ, c1270180j37.LIZ) && this.LIZIZ == c1270180j37.LIZIZ && this.LIZJ == c1270180j37.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Triplet(activityName=");
        sb.append(this.LIZ);
        sb.append(", dropTime=");
        sb.append(this.LIZIZ);
        sb.append(", frameEndTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1270180j37(String str, long j, long j2) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
