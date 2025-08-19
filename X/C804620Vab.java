package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804620Vab {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final Map<String, Long> LJI;
    public final Map<String, String> LJII;

    public C804620Vab() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C804620Vab) {
                C804620Vab c804620Vab = (C804620Vab) obj;
                if (this.LIZ != c804620Vab.LIZ || this.LIZIZ != c804620Vab.LIZIZ || this.LIZJ != c804620Vab.LIZJ || this.LIZLLL != c804620Vab.LIZLLL || this.LJ != c804620Vab.LJ || this.LJFF != c804620Vab.LJFF || !Intrinsics.areEqual(this.LJI, c804620Vab.LJI) || !Intrinsics.areEqual(this.LJII, c804620Vab.LJII)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LIZJ;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LIZLLL;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.LJ;
        long j6 = this.LJFF;
        int i5 = (((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + ((int) ((j6 >>> 32) ^ j6))) * 31;
        Map<String, Long> map = this.LJI;
        int iHashCode = (i5 + (map != null ? map.hashCode() : 0)) * 31;
        Map<String, String> map2 = this.LJII;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimePoints(providedAppStartTime=");
        sb.append(C804630Vac.LIZJ(this.LIZ));
        sb.append(", providerOnCreateTime=");
        sb.append(C804630Vac.LIZJ(this.LIZIZ));
        sb.append(", tokenManagerInitTime=");
        sb.append(C804630Vac.LIZJ(this.LIZJ));
        sb.append(", initFinishTime=");
        sb.append(C804630Vac.LIZJ(this.LIZLLL));
        sb.append(", preInitTime=");
        sb.append(C804630Vac.LIZJ(this.LJ));
        sb.append(", ticketSdkInitTime=");
        sb.append(C804630Vac.LIZJ(this.LJFF));
        sb.append(", taskDurations=");
        sb.append(this.LJI);
        sb.append(", taskStatus=");
        sb.append(this.LJII);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public C804620Vab(int i) {
        this(0L, 0L, 0L, 0L, 0L, 0L, new ConcurrentHashMap(), new ConcurrentHashMap());
    }

    public C804620Vab(long j, long j2, long j3, long j4, long j5, long j6, Map<String, Long> map, Map<String, String> map2) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
        this.LJ = j5;
        this.LJFF = j6;
        this.LJI = map;
        this.LJII = map2;
    }

    public static C804620Vab LIZ(C804620Vab c804620Vab, long j, long j2, long j3, long j4, long j5, long j6, int i) {
        Map<String, Long> map;
        long j7 = j6;
        long j8 = j5;
        long j9 = j4;
        long j10 = j3;
        long j11 = j2;
        long j12 = j;
        if ((i & 1) != 0) {
            j12 = c804620Vab.LIZ;
        }
        if ((i & 2) != 0) {
            j11 = c804620Vab.LIZIZ;
        }
        if ((i & 4) != 0) {
            j10 = c804620Vab.LIZJ;
        }
        if ((i & 8) != 0) {
            j9 = c804620Vab.LIZLLL;
        }
        if ((i & 16) != 0) {
            j8 = c804620Vab.LJ;
        }
        if ((i & 32) != 0) {
            j7 = c804620Vab.LJFF;
        }
        Map<String, String> map2 = null;
        if ((i & 64) != 0) {
            map = c804620Vab.LJI;
        } else {
            map = null;
        }
        if ((i & 128) != 0) {
            map2 = c804620Vab.LJII;
        }
        c804620Vab.getClass();
        return new C804620Vab(j12, j11, j10, j9, j8, j7, map, map2);
    }
}
