package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UZT, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UZT {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final long LJFF;
    public final long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UZT)) {
            return false;
        }
        C0UZT c0uzt = (C0UZT) obj;
        return Intrinsics.areEqual(this.LIZ, c0uzt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0uzt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0uzt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0uzt.LIZLLL) && Intrinsics.areEqual(this.LJ, c0uzt.LJ) && this.LJFF == c0uzt.LJFF && this.LJI == c0uzt.LJI;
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
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        long j = this.LJFF;
        int i = (iHashCode5 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJI;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhoneOneKeyParam(maskMobile=");
        sb.append(this.LIZ);
        sb.append(", oneKeyAuthToken=");
        sb.append(this.LIZIZ);
        sb.append(", validateToken=");
        sb.append(this.LIZJ);
        sb.append(", from=");
        sb.append(this.LIZLLL);
        sb.append(", providerAppId=");
        sb.append(this.LJ);
        sb.append(", authTokenExpireTime=");
        sb.append(this.LJFF);
        sb.append(", validateTokenExpireTime=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UZT(String str, long j, String str2, long j2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = j;
        this.LJI = j2;
    }
}
