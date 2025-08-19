package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C356901Ka {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C356901Ka)) {
            return false;
        }
        C356901Ka c356901Ka = (C356901Ka) obj;
        return this.LIZ == c356901Ka.LIZ && Intrinsics.areEqual(this.LIZIZ, c356901Ka.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c356901Ka.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c356901Ka.LIZLLL) && this.LJ == c356901Ka.LJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CachedValue(enable=");
        sb.append(this.LIZ);
        sb.append(", scalpelStr=");
        sb.append(this.LIZIZ);
        sb.append(", appListStr=");
        sb.append(this.LIZJ);
        sb.append(", readPhoneStr=");
        sb.append(this.LIZLLL);
        sb.append(", readCalendar=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C356901Ka(boolean z, String str, String str2, String str3, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = z2;
    }
}
