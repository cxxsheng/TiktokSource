package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nxs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1459130nxs {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final long LJI;

    public C1459130nxs() {
        this(null, 0L, 0L, 0L, 0L, 0L, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1459130nxs)) {
            return false;
        }
        C1459130nxs c1459130nxs = (C1459130nxs) obj;
        return Intrinsics.areEqual(this.LIZ, c1459130nxs.LIZ) && this.LIZIZ == c1459130nxs.LIZIZ && this.LIZJ == c1459130nxs.LIZJ && this.LIZLLL == c1459130nxs.LIZLLL && this.LJ == c1459130nxs.LJ && this.LJFF == c1459130nxs.LJFF && this.LJI == c1459130nxs.LJI;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LIZLLL;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJ;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.LJFF;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.LJI;
        return i5 + ((int) (j6 ^ (j6 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnimaDuration(source=");
        sb.append(this.LIZ);
        sb.append(", inDuration=");
        sb.append(this.LIZIZ);
        sb.append(", outDuration=");
        sb.append(this.LIZJ);
        sb.append(", stayDuration=");
        sb.append(this.LIZLLL);
        sb.append(", extraDuration=");
        sb.append(this.LJ);
        sb.append(", switchDuration:");
        sb.append(this.LJFF);
        sb.append(", specialInDuration:");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1459130nxs(String source, long j, long j2, long j3, long j4, long j5, int i) {
        long j6;
        source = (i & 1) != 0 ? "" : source;
        j = (i & 2) != 0 ? 800L : j;
        j2 = (i & 4) != 0 ? 1000L : j2;
        j3 = (i & 8) != 0 ? 2000L : j3;
        j4 = (i & 16) != 0 ? 2000L : j4;
        j5 = (i & 32) != 0 ? 500L : j5;
        if ((i & 64) != 0) {
            j6 = 200;
        } else {
            j6 = 0;
        }
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = source;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = j4;
        this.LJFF = j5;
        this.LJI = j6;
    }
}
