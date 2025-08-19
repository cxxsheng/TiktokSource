package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UZj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778600UZj {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C778600UZj)) {
            return false;
        }
        C778600UZj c778600UZj = (C778600UZj) obj;
        return Intrinsics.areEqual(this.LIZ, c778600UZj.LIZ) && this.LIZIZ == c778600UZj.LIZIZ && Intrinsics.areEqual(this.LIZJ, c778600UZj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c778600UZj.LIZLLL) && Intrinsics.areEqual(this.LJ, c778600UZj.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhoneOneKeyAuthToken(oneKeyAuthToken=");
        sb.append(this.LIZ);
        sb.append(", authTokenExpireTime=");
        sb.append(this.LIZIZ);
        sb.append(", from=");
        sb.append(this.LIZJ);
        sb.append(", providerAppId=");
        sb.append(this.LIZLLL);
        sb.append(", mobile=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C778600UZj() {
        this(null, 0L, null, null, null);
    }

    public final boolean LIZ() {
        String str;
        String str2;
        String str3 = this.LIZJ;
        if (str3 == null || str3.length() == 0 || (str = this.LIZLLL) == null || str.length() == 0 || (str2 = this.LIZ) == null || str2.length() == 0 || System.currentTimeMillis() >= this.LIZIZ) {
            return false;
        }
        return true;
    }

    public C778600UZj(String str, long j, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
