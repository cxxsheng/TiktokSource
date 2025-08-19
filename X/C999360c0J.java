package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c0J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C999360c0J {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final C989680bkh LJ;
    public final C993750brG LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C999360c0J)) {
            return false;
        }
        C999360c0J c999360c0J = (C999360c0J) obj;
        return this.LIZ == c999360c0J.LIZ && this.LIZIZ == c999360c0J.LIZIZ && this.LIZJ == c999360c0J.LIZJ && this.LIZLLL == c999360c0J.LIZLLL && Intrinsics.areEqual(this.LJ, c999360c0J.LJ) && Intrinsics.areEqual(this.LJFF, c999360c0J.LJFF);
    }

    public final int hashCode() {
        int i = (((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL) * 31;
        C989680bkh c989680bkh = this.LJ;
        int iHashCode = (i + (c989680bkh == null ? 0 : c989680bkh.hashCode())) * 31;
        C993750brG c993750brG = this.LJFF;
        return iHashCode + (c993750brG != null ? c993750brG.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FullDiamondRefreshEvent(isColdStart=");
        sb.append(this.LIZ);
        sb.append(", isActiveRequest=");
        sb.append(this.LIZIZ);
        sb.append(", isExposeCardRequest=");
        sb.append(this.LIZJ);
        sb.append(", requestSource=");
        sb.append(this.LIZLLL);
        sb.append(", refreshRequestModel=");
        sb.append(this.LJ);
        sb.append(", retryRequestModel=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C999360c0J(boolean z, boolean z2, boolean z3, int i, C989680bkh c989680bkh, C993750brG c993750brG) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = i;
        this.LJ = c989680bkh;
        this.LJFF = c993750brG;
    }
}
