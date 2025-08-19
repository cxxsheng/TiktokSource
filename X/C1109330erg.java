package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0erg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109330erg {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final boolean LJI;
    public final String LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final Integer LJIILIIL;
    public final Integer LJIILJJIL;

    public C1109330erg() {
        this(null, null, null, null, null, false, 32767);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1109330erg)) {
            return false;
        }
        C1109330erg c1109330erg = (C1109330erg) obj;
        return Intrinsics.areEqual(this.LIZ, c1109330erg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1109330erg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1109330erg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1109330erg.LIZLLL) && Intrinsics.areEqual(this.LJ, c1109330erg.LJ) && Intrinsics.areEqual(this.LJFF, c1109330erg.LJFF) && this.LJI == c1109330erg.LJI && Intrinsics.areEqual(this.LJII, c1109330erg.LJII) && this.LJIIIIZZ == c1109330erg.LJIIIIZZ && this.LJIIIZ == c1109330erg.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1109330erg.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1109330erg.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1109330erg.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1109330erg.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1109330erg.LJIILJJIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (((((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        String str5 = this.LJII;
        int iHashCode5 = (((((((((((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode()) * 31;
        Integer num = this.LJIILIIL;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJIILJJIL;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "ContactConfig(title=" + this.LIZ + ", imageUrl=" + this.LIZIZ + ", iconUrl=" + this.LIZJ + ", desc=" + this.LIZLLL + ", confirmBtnTitle=" + this.LJ + ", cancelBtnTitle=" + this.LJFF + ", hideCancelBtn=" + this.LJI + ", tag=" + this.LJII + ", hasShownIncentiveTimes=" + this.LJIIIIZZ + ", totalCanShowIncentiveTimes=" + this.LJIIIZ + ", taskId=" + this.LJIIJ + ", incentiveType=" + this.LJIIJJI + ", incentiveAmount=" + this.LJIIL + ", startIndex=" + this.LJIILIIL + ", endIndex=" + this.LJIILJJIL + ')';
    }

    public C1109330erg(String str, String str2, String str3, String confirmBtnTitle, String cancelBtnTitle, boolean z, int i) {
        String str4;
        String str5;
        String taskId;
        String incentiveType;
        str = (i & 1) != 0 ? "" : str;
        str2 = (i & 2) != 0 ? "" : str2;
        if ((i & 4) != 0) {
            str4 = "";
        } else {
            str4 = null;
        }
        str3 = (i & 8) != 0 ? "" : str3;
        confirmBtnTitle = (i & 16) != 0 ? "" : confirmBtnTitle;
        cancelBtnTitle = (i & 32) != 0 ? "" : cancelBtnTitle;
        z = (i & 64) != 0 ? false : z;
        if ((i & 128) != 0) {
            str5 = "";
        } else {
            str5 = null;
        }
        if ((i & 1024) != 0) {
            taskId = "";
        } else {
            taskId = null;
        }
        if ((i & 2048) != 0) {
            incentiveType = "";
        } else {
            incentiveType = null;
        }
        String incentiveAmount = (i & 4096) == 0 ? null : "";
        Intrinsics.checkNotNullParameter(confirmBtnTitle, "confirmBtnTitle");
        Intrinsics.checkNotNullParameter(cancelBtnTitle, "cancelBtnTitle");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(incentiveType, "incentiveType");
        Intrinsics.checkNotNullParameter(incentiveAmount, "incentiveAmount");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str4;
        this.LIZLLL = str3;
        this.LJ = confirmBtnTitle;
        this.LJFF = cancelBtnTitle;
        this.LJI = z;
        this.LJII = str5;
        this.LJIIIIZZ = 0;
        this.LJIIIZ = 0;
        this.LJIIJ = taskId;
        this.LJIIJJI = incentiveType;
        this.LJIIL = incentiveAmount;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
    }
}
