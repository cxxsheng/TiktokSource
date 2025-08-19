package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VCL, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VCL {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Integer LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;

    public C0VCL() {
        this(null, null, null, null, null, null, null, null, null, null, 1023);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VCL)) {
            return false;
        }
        C0VCL c0vcl = (C0VCL) obj;
        return Intrinsics.areEqual(this.LIZ, c0vcl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vcl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0vcl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0vcl.LIZLLL) && Intrinsics.areEqual(this.LJ, c0vcl.LJ) && Intrinsics.areEqual(this.LJFF, c0vcl.LJFF) && Intrinsics.areEqual(this.LJI, c0vcl.LJI) && Intrinsics.areEqual(this.LJII, c0vcl.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0vcl.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0vcl.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.LJI;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhoneSMSVerifyResultMobParam(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZIZ);
        sb.append(", traceId=");
        sb.append(this.LIZJ);
        sb.append(", carrierSdkPhoneInfoResult=");
        sb.append(this.LIZLLL);
        sb.append(", carrierSdkPhoneInfoErrorCode=");
        sb.append(this.LJ);
        sb.append(", carrierSdkPhoneInfoFailInfo=");
        sb.append(this.LJFF);
        sb.append(", isPhoneNumberConsistent=");
        sb.append(this.LJI);
        sb.append(", carrierSdkTokenResult=");
        sb.append(this.LJII);
        sb.append(", carrierSdkTokenErrorCode=");
        sb.append(this.LJIIIIZZ);
        sb.append(", carrierSdkTokenFailInfo=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0VCL(String enterFrom, String enterMethod, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, int i) {
        enterFrom = (i & 1) != 0 ? "" : enterFrom;
        enterMethod = (i & 2) != 0 ? "" : enterMethod;
        str = (i & 4) != 0 ? null : str;
        str2 = (i & 8) != 0 ? null : str2;
        str3 = (i & 16) != 0 ? null : str3;
        str4 = (i & 32) != 0 ? null : str4;
        num = (i & 64) != 0 ? null : num;
        str5 = (i & 128) != 0 ? null : str5;
        str6 = (i & 256) != 0 ? null : str6;
        str7 = (i & 512) != 0 ? null : str7;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = enterFrom;
        this.LIZIZ = enterMethod;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = num;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str7;
    }
}
