package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VO4, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VO4 {
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VO4)) {
            return false;
        }
        C0VO4 c0vo4 = (C0VO4) obj;
        return Intrinsics.areEqual(this.LIZ, c0vo4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vo4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0vo4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0vo4.LIZLLL) && Intrinsics.areEqual(this.LJ, c0vo4.LJ) && Intrinsics.areEqual(this.LJFF, c0vo4.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TwoStepAuthResponse(successTicket=");
        sb.append(this.LIZ);
        sb.append(", profileKey=");
        sb.append(this.LIZIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZJ);
        sb.append(", errorMessage=");
        sb.append(this.LIZLLL);
        sb.append(", originTicket=");
        sb.append(this.LJ);
        sb.append(", secCaptchaResult=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0VO4(String str, String str2, Integer num, String str3, String str4, int i) {
        this(str, str2, num, str3, (i & 16) != 0 ? null : str4, (String) null);
    }

    public C0VO4(String str, String str2, Integer num, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
    }
}
