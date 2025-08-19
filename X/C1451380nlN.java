package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nlN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451380nlN {
    public String LIZ;
    public String LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public long LJFF;
    public long LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;

    public C1451380nlN() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1451380nlN)) {
            return false;
        }
        C1451380nlN c1451380nlN = (C1451380nlN) obj;
        return Intrinsics.areEqual(this.LIZ, c1451380nlN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1451380nlN.LIZIZ) && this.LIZJ == c1451380nlN.LIZJ && this.LIZLLL == c1451380nlN.LIZLLL && this.LJ == c1451380nlN.LJ && this.LJFF == c1451380nlN.LJFF && this.LJI == c1451380nlN.LJI && this.LJII == c1451380nlN.LJII && this.LJIIIIZZ == c1451380nlN.LJIIIIZZ;
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        long j = this.LJFF;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJI;
        return ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameLiveTraceParam(traceId='");
        sb.append(this.LIZ);
        sb.append("', roomId='");
        sb.append(this.LIZIZ);
        sb.append("', liveSource=");
        sb.append(this.LIZJ);
        sb.append(", retryState=");
        sb.append(this.LIZLLL);
        sb.append(", reconnectState=");
        sb.append(this.LJ);
        sb.append(", pushStreamTimestamp=");
        sb.append(this.LJFF);
        sb.append(", enterLiveFragmentTimestamp=");
        sb.append(this.LJI);
        sb.append(", savedStateFromFragment=");
        sb.append(this.LJII);
        sb.append(", savedStateFromActivity=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static long LIZ(long j) {
        if (j == 0) {
            return j;
        }
        return System.currentTimeMillis() - j;
    }

    public C1451380nlN(int i) {
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LJ = 0;
        this.LJFF = 0L;
        this.LJI = 0L;
        this.LJII = false;
        this.LJIIIIZZ = false;
    }
}
