package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11jW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19624711jW implements InterfaceC19626311jm {
    public static final /* synthetic */ int LJII = 0;
    public final boolean LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19624711jW)) {
            return false;
        }
        C19624711jW c19624711jW = (C19624711jW) obj;
        return this.LIZ == c19624711jW.LIZ && Intrinsics.areEqual(this.LIZIZ, c19624711jW.LIZIZ) && this.LIZJ == c19624711jW.LIZJ && this.LIZLLL == c19624711jW.LIZLLL && this.LJ == c19624711jW.LJ && Intrinsics.areEqual(this.LJFF, c19624711jW.LJFF) && this.LJI == c19624711jW.LJI;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (((((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ) * 31;
        String str2 = this.LJFF;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BetaDownloadQualificationState(showLoading=");
        sb.append(this.LIZ);
        sb.append(", planId=");
        sb.append(this.LIZIZ);
        sb.append(", reservedStatus=");
        sb.append(this.LIZJ);
        sb.append(", isQualified=");
        sb.append(this.LIZLLL);
        sb.append(", testQualificationType=");
        sb.append(this.LJ);
        sb.append(", activationCode=");
        sb.append(this.LJFF);
        sb.append(", onBetaQualificationReady=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19624711jW() {
        this("", false, "", false, false, 0, 0);
    }

    public static C19624711jW LIZJ(C19624711jW c19624711jW, int i, int i2) {
        boolean z;
        String str;
        boolean z2;
        int i3;
        int i4 = i;
        boolean z3 = false;
        if ((i2 & 1) != 0) {
            z = c19624711jW.LIZ;
        } else {
            z = false;
        }
        String str2 = null;
        if ((i2 & 2) != 0) {
            str = c19624711jW.LIZIZ;
        } else {
            str = null;
        }
        if ((i2 & 4) != 0) {
            i4 = c19624711jW.LIZJ;
        }
        if ((i2 & 8) != 0) {
            z2 = c19624711jW.LIZLLL;
        } else {
            z2 = false;
        }
        if ((i2 & 16) != 0) {
            i3 = c19624711jW.LJ;
        } else {
            i3 = 0;
        }
        if ((i2 & 32) != 0) {
            str2 = c19624711jW.LJFF;
        }
        if ((i2 & 64) != 0) {
            z3 = c19624711jW.LJI;
        }
        c19624711jW.getClass();
        return new C19624711jW(str, z, str2, z2, z3, i4, i3);
    }

    public C19624711jW(String str, boolean z, String str2, boolean z2, boolean z3, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = z2;
        this.LJ = i2;
        this.LJFF = str2;
        this.LJI = z3;
    }
}
