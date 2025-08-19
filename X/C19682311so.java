package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11so, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19682311so {
    public final C19681011sb LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19682311so)) {
            return false;
        }
        C19682311so c19682311so = (C19682311so) obj;
        return Intrinsics.areEqual(this.LIZ, c19682311so.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19682311so.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19682311so.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19682311so.LIZLLL) && Intrinsics.areEqual(this.LJ, c19682311so.LJ) && Intrinsics.areEqual(this.LJFF, c19682311so.LJFF) && Intrinsics.areEqual(this.LJI, c19682311so.LJI) && Intrinsics.areEqual(this.LJII, c19682311so.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19682311so.LJIIIIZZ);
    }

    public final int hashCode() {
        C19681011sb c19681011sb = this.LIZ;
        int iHashCode = (c19681011sb == null ? 0 : c19681011sb.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIIZZ;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudienceGameDetailInfoV5FiveElement(officialAccountInfo=");
        sb.append(this.LIZ);
        sb.append(", company=");
        sb.append(this.LIZIZ);
        sb.append(", ageLimit=");
        sb.append(this.LIZJ);
        sb.append(", version=");
        sb.append(this.LIZLLL);
        sb.append(", packageSize=");
        sb.append(this.LJ);
        sb.append(", authorizationUrl=");
        sb.append(this.LJFF);
        sb.append(", privacyUrl=");
        sb.append(this.LJI);
        sb.append(", icpRegistration=");
        sb.append(this.LJII);
        sb.append(", icpFillingEntityName=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19682311so(C19681011sb c19681011sb, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.LIZ = c19681011sb;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = str8;
    }
}
