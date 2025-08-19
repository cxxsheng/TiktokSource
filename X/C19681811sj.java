package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11sj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19681811sj {
    public final C963810b4y LIZ;
    public final C19681011sb LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final List<C963220b41> LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19681811sj)) {
            return false;
        }
        C19681811sj c19681811sj = (C19681811sj) obj;
        return Intrinsics.areEqual(this.LIZ, c19681811sj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19681811sj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19681811sj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19681811sj.LIZLLL) && Intrinsics.areEqual(this.LJ, c19681811sj.LJ) && Intrinsics.areEqual(this.LJFF, c19681811sj.LJFF) && Intrinsics.areEqual(this.LJI, c19681811sj.LJI) && Intrinsics.areEqual(this.LJII, c19681811sj.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19681811sj.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19681811sj.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19681811sj.LJIIJ);
    }

    public final int hashCode() {
        C963810b4y c963810b4y = this.LIZ;
        int iHashCode = (c963810b4y == null ? 0 : c963810b4y.hashCode()) * 31;
        C19681011sb c19681011sb = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c19681011sb == null ? 0 : c19681011sb.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<C963220b41> list = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIJ;
        return iHashCode10 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        return "AudienceGameDetailInfoV6FiveElement(officialSamePackageTips=" + this.LIZ + ", officialAccountInfo=" + this.LIZIZ + ", company=" + this.LIZJ + ", ageLimit=" + this.LIZLLL + ", version=" + this.LJ + ", packageSize=" + this.LJFF + ", authorizationUrl=" + this.LJI + ", privacyUrl=" + this.LJII + ", pcConfigsInfo=" + this.LJIIIIZZ + ", icpRegistration=" + this.LJIIIZ + ", icpFillingEntityName=" + this.LJIIJ + ')';
    }

    public C19681811sj(C963810b4y c963810b4y, C19681011sb c19681011sb, String str, String str2, String str3, String str4, String str5, String str6, List<C963220b41> list, String str7, String str8) {
        this.LIZ = c963810b4y;
        this.LIZIZ = c19681011sb;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = list;
        this.LJIIIZ = str7;
        this.LJIIJ = str8;
    }
}
