package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m4Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1386310m4Q {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final C1386470m4g LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final C1386300m4P LJII;
    public final boolean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1386310m4Q)) {
            return false;
        }
        C1386310m4Q c1386310m4Q = (C1386310m4Q) obj;
        return this.LIZ == c1386310m4Q.LIZ && this.LIZIZ == c1386310m4Q.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1386310m4Q.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1386310m4Q.LIZLLL) && this.LJ == c1386310m4Q.LJ && this.LJFF == c1386310m4Q.LJFF && this.LJI == c1386310m4Q.LJI && Intrinsics.areEqual(this.LJII, c1386310m4Q.LJII) && this.LJIIIIZZ == c1386310m4Q.LJIIIIZZ;
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        C1386470m4g c1386470m4g = this.LIZJ;
        int iHashCode = (i + (c1386470m4g == null ? 0 : c1386470m4g.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        C1386300m4P c1386300m4P = this.LJII;
        return ((iHashCode2 + (c1386300m4P != null ? c1386300m4P.hashCode() : 0)) * 31) + (this.LJIIIIZZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomBarStates(isReeditMode=");
        sb.append(this.LIZ);
        sb.append(", saveDraftBtnVisibility=");
        sb.append(this.LIZIZ);
        sb.append(", publishButtonStatus=");
        sb.append(this.LIZJ);
        sb.append(", reeditTips=");
        sb.append(this.LIZLLL);
        sb.append(", reeditFromDraft=");
        sb.append(this.LJ);
        sb.append(", shouldChangeBottomBarStyle=");
        sb.append(this.LJFF);
        sb.append(", useNewSaveDraftBtnStyle=");
        sb.append(this.LJI);
        sb.append(", friendsDailyBtnStatus=");
        sb.append(this.LJII);
        sb.append(", enableShowFriendsDailyBubble=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C1386310m4Q LIZ(C1386310m4Q c1386310m4Q, C1386470m4g c1386470m4g, boolean z, C1386300m4P c1386300m4P, boolean z2, int i) {
        boolean z3;
        boolean z4;
        String str;
        boolean z5;
        boolean z6 = z2;
        C1386300m4P c1386300m4P2 = c1386300m4P;
        boolean z7 = z;
        C1386470m4g c1386470m4g2 = c1386470m4g;
        boolean z8 = false;
        if ((i & 1) != 0) {
            z3 = c1386310m4Q.LIZ;
        } else {
            z3 = false;
        }
        if ((i & 2) != 0) {
            z4 = c1386310m4Q.LIZIZ;
        } else {
            z4 = false;
        }
        if ((i & 4) != 0) {
            c1386470m4g2 = c1386310m4Q.LIZJ;
        }
        if ((i & 8) != 0) {
            str = c1386310m4Q.LIZLLL;
        } else {
            str = null;
        }
        if ((i & 16) != 0) {
            z5 = c1386310m4Q.LJ;
        } else {
            z5 = false;
        }
        if ((i & 32) != 0) {
            z7 = c1386310m4Q.LJFF;
        }
        if ((i & 64) != 0) {
            z8 = c1386310m4Q.LJI;
        }
        if ((i & 128) != 0) {
            c1386300m4P2 = c1386310m4Q.LJII;
        }
        if ((i & 256) != 0) {
            z6 = c1386310m4Q.LJIIIIZZ;
        }
        c1386310m4Q.getClass();
        return new C1386310m4Q(z3, z4, c1386470m4g2, str, z5, z7, z8, c1386300m4P2, z6);
    }

    public C1386310m4Q(boolean z, boolean z2, C1386470m4g c1386470m4g, String str, boolean z3, boolean z4, boolean z5, C1386300m4P c1386300m4P, boolean z6) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = c1386470m4g;
        this.LIZLLL = str;
        this.LJ = z3;
        this.LJFF = z4;
        this.LJI = z5;
        this.LJII = c1386300m4P;
        this.LJIIIIZZ = z6;
    }
}
