package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tcg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754950Tcg {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final long LJI;
    public final int LJII;
    public final int LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C754950Tcg)) {
            return false;
        }
        C754950Tcg c754950Tcg = (C754950Tcg) obj;
        return Intrinsics.areEqual(this.LIZ, c754950Tcg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c754950Tcg.LIZIZ) && this.LIZJ == c754950Tcg.LIZJ && this.LIZLLL == c754950Tcg.LIZLLL && this.LJ == c754950Tcg.LJ && this.LJFF == c754950Tcg.LJFF && this.LJI == c754950Tcg.LJI && this.LJII == c754950Tcg.LJII && this.LJIIIIZZ == c754950Tcg.LJIIIIZZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        long j = this.LIZJ;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJ;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJFF;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.LJI;
        return ((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.LJII) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NLEAudioParams(path=");
        sb.append(this.LIZ);
        sb.append(", id=");
        sb.append(this.LIZIZ);
        sb.append(", duration=");
        sb.append(this.LIZJ);
        sb.append(", clipStartTime=");
        sb.append(this.LIZLLL);
        sb.append(", clipEndTime=");
        sb.append(this.LJ);
        sb.append(", startTime=");
        sb.append(this.LJFF);
        sb.append(", endTime=");
        sb.append(this.LJI);
        sb.append(", volume=");
        sb.append(this.LJII);
        sb.append(", type=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C754950Tcg(String str, String str2, long j, long j2, long j3, long j4, long j5, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = j3;
        this.LJFF = j4;
        this.LJI = j5;
        this.LJII = i;
        this.LJIIIIZZ = i2;
    }
}
