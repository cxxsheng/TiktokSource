package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dRB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054460dRB {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final boolean LJIIIZ;

    public C1054460dRB() {
        this(null, null, null, null, null, null, null, null, null, false, 1023);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1054460dRB)) {
            return false;
        }
        C1054460dRB c1054460dRB = (C1054460dRB) obj;
        return Intrinsics.areEqual(this.LIZ, c1054460dRB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1054460dRB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1054460dRB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1054460dRB.LIZLLL) && Intrinsics.areEqual(this.LJ, c1054460dRB.LJ) && Intrinsics.areEqual(this.LJFF, c1054460dRB.LJFF) && Intrinsics.areEqual(this.LJI, c1054460dRB.LJI) && Intrinsics.areEqual(this.LJII, c1054460dRB.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1054460dRB.LJIIIIZZ) && this.LJIIIZ == c1054460dRB.LJIIIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        return ((iHashCode8 + (str7 != null ? str7.hashCode() : 0)) * 31) + (this.LJIIIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CmtPicAddMobParams(groupId=");
        sb.append(this.LIZ);
        sb.append(", authorId=");
        sb.append(this.LIZIZ);
        sb.append(", isAuthor=");
        sb.append(this.LIZJ);
        sb.append(", addType=");
        sb.append(this.LIZLLL);
        sb.append(", innerPicInflow=");
        sb.append(this.LJ);
        sb.append(", fromFloatingBar=");
        sb.append(this.LJFF);
        sb.append(", cid=");
        sb.append(this.LJI);
        sb.append(", functions=");
        sb.append(this.LJII);
        sb.append(", shootPicCmt=");
        sb.append(this.LJIIIIZZ);
        sb.append(", isLivePhoto=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1054460dRB(String str, String str2, String str3, String str4, Integer num, Integer num2, String str5, String str6, String str7, boolean z, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        str3 = (i & 4) != 0 ? null : str3;
        str4 = (i & 8) != 0 ? null : str4;
        num = (i & 16) != 0 ? null : num;
        num2 = (i & 32) != 0 ? null : num2;
        str5 = (i & 64) != 0 ? null : str5;
        str6 = (i & 128) != 0 ? null : str6;
        str7 = (i & 256) != 0 ? null : str7;
        z = (i & 512) != 0 ? false : z;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = num;
        this.LJFF = num2;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = z;
    }
}
