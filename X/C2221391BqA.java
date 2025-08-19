package X;

import com.bytedance.gkfs.storage.GkFSChunkStorageInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BqA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221391BqA {
    public final long LIZ;
    public final long LIZIZ;
    public final C2221491BqK LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final C637300OsP LJFF;
    public final long LJI;
    public final long LJII;
    public final long LJIIIIZZ;
    public final long LJIIIZ;

    public C2221391BqA() {
        this((C2221491BqK) null, 0L, 0L, (C637300OsP) null, 0L, 0L, 0L, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2221391BqA)) {
            return false;
        }
        C2221391BqA c2221391BqA = (C2221391BqA) obj;
        return Intrinsics.areEqual(this.LIZJ, c2221391BqA.LIZJ) && this.LIZLLL == c2221391BqA.LIZLLL && this.LJ == c2221391BqA.LJ && Intrinsics.areEqual(this.LJFF, c2221391BqA.LJFF) && this.LJI == c2221391BqA.LJI && this.LJII == c2221391BqA.LJII && this.LJIIIIZZ == c2221391BqA.LJIIIIZZ && this.LJIIIZ == c2221391BqA.LJIIIZ;
    }

    public final int hashCode() {
        C2221491BqK c2221491BqK = this.LIZJ;
        int iHashCode = c2221491BqK != null ? c2221491BqK.hashCode() : 0;
        long j = this.LIZLLL;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        C637300OsP c637300OsP = this.LJFF;
        int iHashCode2 = c637300OsP != null ? c637300OsP.hashCode() : 0;
        long j3 = this.LJI;
        int i3 = (((i2 + iHashCode2) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJII;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.LJIIIIZZ;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.LJIIIZ;
        return i5 + ((int) (j6 ^ (j6 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GkFSIOStatistics(status=");
        sb.append(this.LIZJ);
        sb.append(", headerTimeCost=");
        sb.append(this.LIZLLL);
        sb.append(", headerStorageCost=");
        sb.append(this.LJ);
        sb.append(", chunkStatistics=");
        sb.append(this.LJFF);
        sb.append(", tailTimeCost=");
        sb.append(this.LJII);
        sb.append(", tailStorageCost=");
        sb.append(this.LJIIIIZZ);
        sb.append(", totalTimeCost=");
        sb.append(this.LJIIIZ);
        sb.append(", fileDilutedStorageCost=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2221391BqA(C2221491BqK c2221491BqK, long j, long j2, C637300OsP c637300OsP, long j3, long j4, long j5, long j6) {
        this.LIZJ = c2221491BqK;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = c637300OsP;
        this.LJI = j3;
        this.LJII = j4;
        this.LJIIIIZZ = j5;
        this.LJIIIZ = j6;
        Iterator<T> it = c637300OsP.LIZJ.entrySet().iterator();
        int i = 0;
        int iLIZIZ = 0;
        while (it.hasNext()) {
            iLIZIZ += ((GkFSChunkStorageInfo) ((Map.Entry) it.next()).getValue()).LIZIZ();
        }
        this.LIZ = j2 + iLIZIZ + this.LJIIIIZZ;
        long j7 = this.LJ;
        Iterator<T> it2 = this.LJFF.LIZJ.entrySet().iterator();
        while (it2.hasNext()) {
            i += ((GkFSChunkStorageInfo) ((Map.Entry) it2.next()).getValue()).LJIIIIZZ;
        }
        this.LIZIZ = j7 + i + this.LJIIIIZZ;
    }

    public C2221391BqA(C2221491BqK c2221491BqK, long j, long j2, C637300OsP c637300OsP, long j3, long j4, long j5, int i) {
        this((i & 1) != 0 ? C2221491BqK.LIZLLL : c2221491BqK, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? 0L : j2, (i & 8) != 0 ? C637300OsP.LIZLLL : c637300OsP, 0L, (i & 32) != 0 ? 0L : j3, (i & 64) != 0 ? 0L : j4, (i & 128) != 0 ? 0L : j5);
    }
}
