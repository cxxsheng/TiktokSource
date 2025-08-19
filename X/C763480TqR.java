package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TqR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763480TqR {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C763480TqR)) {
            return false;
        }
        C763480TqR c763480TqR = (C763480TqR) obj;
        return this.LIZ == c763480TqR.LIZ && Intrinsics.areEqual(this.LIZIZ, c763480TqR.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c763480TqR.LIZJ) && this.LIZLLL == c763480TqR.LIZLLL && Intrinsics.areEqual(this.LJ, c763480TqR.LJ) && Intrinsics.areEqual(this.LJFF, c763480TqR.LJFF) && this.LJI == c763480TqR.LJI;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZLLL) * 31;
        String str3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MentionSpanParam(color=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", id=");
        sb.append(this.LIZJ);
        sb.append(", type=");
        sb.append(this.LIZLLL);
        sb.append(", atUserType=");
        sb.append(this.LJ);
        sb.append(", secid=");
        sb.append(this.LJFF);
        sb.append(", followStatus=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C763480TqR(int i, int i2, int i3, String str, String str2, String str3, String str4) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = i2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = i3;
    }
}
