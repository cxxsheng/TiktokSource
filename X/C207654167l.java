package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.167l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207654167l {
    public final String LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final boolean LJII;
    public final String LJIIIIZZ;
    public final boolean LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C207654167l)) {
            return false;
        }
        C207654167l c207654167l = (C207654167l) obj;
        return Intrinsics.areEqual(this.LIZ, c207654167l.LIZ) && this.LIZIZ == c207654167l.LIZIZ && this.LIZJ == c207654167l.LIZJ && Intrinsics.areEqual(this.LIZLLL, c207654167l.LIZLLL) && Intrinsics.areEqual(this.LJ, c207654167l.LJ) && Intrinsics.areEqual(this.LJFF, c207654167l.LJFF) && Intrinsics.areEqual(this.LJI, c207654167l.LJI) && this.LJII == c207654167l.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c207654167l.LJIIIIZZ) && this.LJIIIZ == c207654167l.LJIIIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        String str6 = this.LJIIIIZZ;
        return ((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + (this.LJIIIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SaasAwemeInfo(awemeid=");
        sb.append(this.LIZ);
        sb.append(", awemeType=");
        sb.append(this.LIZIZ);
        sb.append(", awemeLikeCount=");
        sb.append(this.LIZJ);
        sb.append(", distanceInfo=");
        sb.append(this.LIZLLL);
        sb.append(", requestId=");
        sb.append(this.LJ);
        sb.append(", authorId=");
        sb.append(this.LJFF);
        sb.append(", anchorRelLogExtraParams=");
        sb.append(this.LJI);
        sb.append(", isLifeItem=");
        sb.append(this.LJII);
        sb.append(", serviceType=");
        sb.append(this.LJIIIIZZ);
        sb.append(", anchorHasMp=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C207654167l() {
        this(null, 0, 0L, null, null, null, null, false, null, false);
    }

    public C207654167l(String str, int i, long j, String str2, String str3, String str4, String str5, boolean z, String str6, boolean z2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = z;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = z2;
    }
}
