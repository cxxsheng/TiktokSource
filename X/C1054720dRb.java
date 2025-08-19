package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dRb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054720dRb {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final int LJI;
    public final boolean LJII;
    public final Integer LJIIIIZZ;
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1054720dRb)) {
            return false;
        }
        C1054720dRb c1054720dRb = (C1054720dRb) obj;
        return Intrinsics.areEqual(this.LIZ, c1054720dRb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1054720dRb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1054720dRb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1054720dRb.LIZLLL) && Intrinsics.areEqual(this.LJ, c1054720dRb.LJ) && this.LJFF == c1054720dRb.LJFF && this.LJI == c1054720dRb.LJI && this.LJII == c1054720dRb.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1054720dRb.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1054720dRb.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (((((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJFF) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        Integer num = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.LJIIIZ;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentActionSliMobParams(type=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", groupId=");
        sb.append(this.LIZJ);
        sb.append(", commentId=");
        sb.append(this.LIZLLL);
        sb.append(", commentIds=");
        sb.append(this.LJ);
        sb.append(", deleteCount=");
        sb.append(this.LJFF);
        sb.append(", awemeType=");
        sb.append(this.LJI);
        sb.append(", isSuccess=");
        sb.append(this.LJII);
        sb.append(", errorCode=");
        sb.append(this.LJIIIIZZ);
        sb.append(", errorMsg=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1054720dRb(String type, String str, String str2, String str3, String str4, int i, int i2, boolean z, Integer num, String str5) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = i;
        this.LJI = i2;
        this.LJII = z;
        this.LJIIIIZZ = num;
        this.LJIIIZ = str5;
    }
}
