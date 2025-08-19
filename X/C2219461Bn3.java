package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bn3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219461Bn3 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2219461Bn3)) {
            return false;
        }
        C2219461Bn3 c2219461Bn3 = (C2219461Bn3) obj;
        return Intrinsics.areEqual(this.LIZ, c2219461Bn3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2219461Bn3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2219461Bn3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2219461Bn3.LIZLLL) && Intrinsics.areEqual(this.LJ, c2219461Bn3.LJ) && Intrinsics.areEqual(this.LJFF, c2219461Bn3.LJFF) && Intrinsics.areEqual(this.LJI, c2219461Bn3.LJI) && Intrinsics.areEqual(this.LJII, c2219461Bn3.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2219461Bn3.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2219461Bn3.LJIIIZ);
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
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIIZ;
        return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadScreenSharaMobParam(authorId=");
        sb.append(this.LIZ);
        sb.append(", roomId=");
        sb.append(this.LIZIZ);
        sb.append(", fromDeviceId=");
        sb.append(this.LIZJ);
        sb.append(", fromUserId=");
        sb.append(this.LIZLLL);
        sb.append(", scene=");
        sb.append(this.LJ);
        sb.append(", enterFromOnCellphone=");
        sb.append(this.LJFF);
        sb.append(", previousPage=");
        sb.append(this.LJI);
        sb.append(", isLandScapePhone=");
        sb.append(this.LJII);
        sb.append(", enterMethod=");
        sb.append(this.LJIIIIZZ);
        sb.append(", awemeType=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2219461Bn3() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public C2219461Bn3(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = str9;
        this.LJIIIZ = str10;
    }
}
