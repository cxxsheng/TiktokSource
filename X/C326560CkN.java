package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CkN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326560CkN {
    public final Pair<Integer, Integer> LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final long LJ;
    public final boolean LJFF;

    public C326560CkN() {
        this(null, false, 0L, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C326560CkN)) {
            return false;
        }
        C326560CkN c326560CkN = (C326560CkN) obj;
        return Intrinsics.areEqual(this.LIZ, c326560CkN.LIZ) && this.LIZIZ == c326560CkN.LIZIZ && this.LIZJ == c326560CkN.LIZJ && this.LIZLLL == c326560CkN.LIZLLL && this.LJ == c326560CkN.LJ && this.LJFF == c326560CkN.LJFF;
    }

    public final int hashCode() {
        Pair<Integer, Integer> pair = this.LIZ;
        int iHashCode = (((((pair == null ? 0 : pair.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        int i = this.LIZLLL ? 1231 : 1237;
        long j = this.LJ;
        return ((((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExpConfig(size=");
        sb.append(this.LIZ);
        sb.append(", showHigher=");
        sb.append(this.LIZIZ);
        sb.append(", audioShow=");
        sb.append(this.LIZJ);
        sb.append(", tvCenter=");
        sb.append(this.LIZLLL);
        sb.append(", delayTime=");
        sb.append(this.LJ);
        sb.append(", addToState=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C326560CkN(Pair pair, boolean z, long j, int i) {
        boolean z2;
        boolean z3;
        long j2 = j;
        boolean z4 = z;
        Pair pair2 = (i & 1) != 0 ? null : pair;
        z4 = (i & 2) != 0 ? false : z4;
        if ((i & 4) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        j2 = (i & 16) != 0 ? 0L : j2;
        if ((i & 32) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this(pair2, z4, z2, false, j2, z3);
    }

    public C326560CkN(Pair<Integer, Integer> pair, boolean z, boolean z2, boolean z3, long j, boolean z4) {
        this.LIZ = pair;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = j;
        this.LJFF = z4;
    }
}
