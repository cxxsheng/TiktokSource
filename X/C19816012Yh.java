package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Yh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19816012Yh {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public C19816012Yh() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19816012Yh)) {
            return false;
        }
        C19816012Yh c19816012Yh = (C19816012Yh) obj;
        return Intrinsics.areEqual(this.LIZ, c19816012Yh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19816012Yh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19816012Yh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19816012Yh.LIZLLL) && Intrinsics.areEqual(this.LJ, c19816012Yh.LJ) && Intrinsics.areEqual(this.LJFF, c19816012Yh.LJFF) && Intrinsics.areEqual(this.LJI, c19816012Yh.LJI) && Intrinsics.areEqual(this.LJII, c19816012Yh.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19816012Yh.LJIIIIZZ);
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
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoCutComplianceInfo(developerInfo=");
        sb.append(this.LIZ);
        sb.append(", displayName=");
        sb.append(this.LIZIZ);
        sb.append(", privacyPolicyName=");
        sb.append(this.LIZJ);
        sb.append(", privacyPolicyURL=");
        sb.append(this.LIZLLL);
        sb.append(", privilegeListName=");
        sb.append(this.LJ);
        sb.append(", privilegeListURL=");
        sb.append(this.LJFF);
        sb.append(", featureDescName=");
        sb.append(this.LJI);
        sb.append(", featureDescURL=");
        sb.append(this.LJII);
        sb.append(", versionName=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C19816012Yh(int i) {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C19816012Yh(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = str9;
    }
}
