package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UZc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778530UZc {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final String LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C778530UZc)) {
            return false;
        }
        C778530UZc c778530UZc = (C778530UZc) obj;
        return Intrinsics.areEqual(this.LIZ, c778530UZc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c778530UZc.LIZIZ) && this.LIZJ == c778530UZc.LIZJ && Intrinsics.areEqual(this.LIZLLL, c778530UZc.LIZLLL) && this.LJ == c778530UZc.LJ && Intrinsics.areEqual(this.LJFF, c778530UZc.LJFF) && Intrinsics.areEqual(this.LJI, c778530UZc.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j = this.LIZJ;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = str3 == null ? 0 : str3.hashCode();
        long j2 = this.LJ;
        int i2 = (((i + iHashCode3) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str4 = this.LJFF;
        int iHashCode4 = (i2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IntegratedLoginPhoneOneKeyParam(maskMobile=");
        sb.append(this.LIZ);
        sb.append(", oneKeyAuthToken=");
        sb.append(this.LIZIZ);
        sb.append(", authTokenExpireTime=");
        sb.append(this.LIZJ);
        sb.append(", validateToken=");
        sb.append(this.LIZLLL);
        sb.append(", validateTokenExpireTime=");
        sb.append(this.LJ);
        sb.append(", from=");
        sb.append(this.LJFF);
        sb.append(", providerAppId=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C778530UZc() {
        this("", 0L, null, 0L, null, null, null);
    }

    public final boolean LIZ() {
        String str;
        String str2;
        String str3;
        String str4 = this.LIZ;
        if (str4 == null || str4.length() == 0 || (str = this.LJFF) == null || str.length() == 0 || (str2 = this.LJI) == null || str2.length() == 0 || (str3 = this.LIZIZ) == null || str3.length() == 0 || System.currentTimeMillis() >= this.LIZJ) {
            return false;
        }
        return true;
    }

    public final boolean LIZIZ() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5 = this.LIZ;
        if (str5 == null || str5.length() == 0 || (str = this.LIZIZ) == null || str.length() == 0 || (str2 = this.LIZLLL) == null || str2.length() == 0 || (str3 = this.LJFF) == null || str3.length() == 0 || (str4 = this.LJI) == null || str4.length() == 0) {
            return false;
        }
        return true;
    }

    public C778530UZc(String str, long j, String str2, long j2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = j;
        this.LIZLLL = str3;
        this.LJ = j2;
        this.LJFF = str4;
        this.LJI = str5;
    }
}
