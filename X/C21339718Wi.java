package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Wi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21339718Wi {
    public final String LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21339718Wi)) {
            return false;
        }
        C21339718Wi c21339718Wi = (C21339718Wi) obj;
        return Intrinsics.areEqual(this.LIZ, c21339718Wi.LIZ) && this.LIZIZ == c21339718Wi.LIZIZ && this.LIZJ == c21339718Wi.LIZJ && this.LIZLLL == c21339718Wi.LIZLLL && this.LJ == c21339718Wi.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        int i = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL) * 31;
        long j2 = this.LJ;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SplashUdpMonitorEntity(ipAddress=");
        sb.append(this.LIZ);
        sb.append(", stopShow=");
        sb.append(this.LIZIZ);
        sb.append(", action=");
        sb.append(this.LIZJ);
        sb.append(", requestStatus=");
        sb.append(this.LIZLLL);
        sb.append(", udpDuration=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21339718Wi(int i, long j, int i2, long j2, String str) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = i2;
        this.LJ = j2;
    }
}
