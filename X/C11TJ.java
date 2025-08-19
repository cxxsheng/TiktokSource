package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11TJ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11TJ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11TJ)) {
            return false;
        }
        C11TJ c11tj = (C11TJ) obj;
        return Intrinsics.areEqual(this.LIZ, c11tj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c11tj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c11tj.LIZJ) && this.LIZLLL == c11tj.LIZLLL && this.LJ == c11tj.LJ && Intrinsics.areEqual(this.LJFF, c11tj.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str3 = this.LJFF;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Md5Info(packageName=");
        sb.append(this.LIZ);
        sb.append(", md5=");
        sb.append(this.LIZIZ);
        sb.append(", versionName=");
        sb.append(this.LIZJ);
        sb.append(", versionCode=");
        sb.append(this.LIZLLL);
        sb.append(", isSuccess=");
        sb.append(this.LJ);
        sb.append(", errorMessage=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C11TJ(int i, String packageName, String str, String str2, String str3, boolean z) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.LIZ = packageName;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = i;
        this.LJ = z;
        this.LJFF = str3;
    }
}
