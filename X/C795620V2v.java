package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V2v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C795620V2v {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Boolean LIZLLL;
    public final Integer LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C795620V2v)) {
            return false;
        }
        C795620V2v c795620V2v = (C795620V2v) obj;
        return Intrinsics.areEqual(this.LIZ, c795620V2v.LIZ) && Intrinsics.areEqual(this.LIZIZ, c795620V2v.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c795620V2v.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c795620V2v.LIZLLL) && Intrinsics.areEqual(this.LJ, c795620V2v.LJ) && Intrinsics.areEqual(this.LJFF, c795620V2v.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LJFF;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FindPasswordParams(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZIZ);
        sb.append(", verifyMethod=");
        sb.append(this.LIZJ);
        sb.append(", status=");
        sb.append(this.LIZLLL);
        sb.append(", errorCode=");
        sb.append(this.LJ);
        sb.append(", errorMsg=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C795620V2v(String str, String str2, String str3) {
        this(null, str, str2, null, str3, null);
    }

    public C795620V2v(Integer num, String enterFrom, String enterMethod, Boolean bool, String verifyMethod, String str) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(verifyMethod, "verifyMethod");
        this.LIZ = enterFrom;
        this.LIZIZ = enterMethod;
        this.LIZJ = verifyMethod;
        this.LIZLLL = bool;
        this.LJ = num;
        this.LJFF = str;
    }
}
