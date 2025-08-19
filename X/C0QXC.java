package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QXC, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QXC {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0QXC)) {
            return false;
        }
        C0QXC c0qxc = (C0QXC) obj;
        return Intrinsics.areEqual(this.LIZ, c0qxc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0qxc.LIZIZ) && this.LIZJ == c0qxc.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0qxc.LIZLLL) && Intrinsics.areEqual(this.LJ, c0qxc.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j = this.LIZJ;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (i + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhoneValidateParam(maskMobile=");
        sb.append(this.LIZ);
        sb.append(", validateToken=");
        sb.append(this.LIZIZ);
        sb.append(", validateTokenExpireTime=");
        sb.append(this.LIZJ);
        sb.append(", from=");
        sb.append(this.LIZLLL);
        sb.append(", providerAppId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0QXC() {
        this("", null, 0L, null, null);
    }

    public final boolean LIZ() {
        String str;
        String str2;
        String str3;
        String str4 = this.LIZ;
        if (str4 == null || str4.length() == 0 || (str = this.LIZLLL) == null || str.length() == 0 || (str2 = this.LJ) == null || str2.length() == 0 || (str3 = this.LIZIZ) == null || str3.length() == 0 || System.currentTimeMillis() >= this.LIZJ) {
            return false;
        }
        return true;
    }

    public C0QXC(String str, String str2, long j, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = j;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
