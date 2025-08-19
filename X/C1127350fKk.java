package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fKk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127350fKk {
    public final C1135130fXI LIZ;
    public final C1132900fTh LIZIZ;
    public final C1132900fTh LIZJ;
    public final C1126490fJM LIZLLL;
    public int LJ;
    public final int LJFF;
    public final int LJI;
    public final float LJII;
    public final float LJIIIIZZ;
    public final float LJIIIZ;
    public int LJIIJ;
    public final int LJIIJJI;
    public final View.OnClickListener LJIIL;
    public final View.OnClickListener LJIILIIL;

    public C1127350fKk() {
        this(null, null, null, null, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0, null, null, 16383);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1127350fKk)) {
            return false;
        }
        C1127350fKk c1127350fKk = (C1127350fKk) obj;
        return Intrinsics.areEqual(this.LIZ, c1127350fKk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1127350fKk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1127350fKk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1127350fKk.LIZLLL) && this.LJ == c1127350fKk.LJ && this.LJFF == c1127350fKk.LJFF && this.LJI == c1127350fKk.LJI && Float.compare(this.LJII, c1127350fKk.LJII) == 0 && Float.compare(this.LJIIIIZZ, c1127350fKk.LJIIIIZZ) == 0 && Float.compare(this.LJIIIZ, c1127350fKk.LJIIIZ) == 0 && this.LJIIJ == c1127350fKk.LJIIJ && this.LJIIJJI == c1127350fKk.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1127350fKk.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1127350fKk.LJIILIIL);
    }

    public final int hashCode() {
        C1135130fXI c1135130fXI = this.LIZ;
        int iHashCode = (c1135130fXI == null ? 0 : c1135130fXI.hashCode()) * 31;
        C1132900fTh c1132900fTh = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1132900fTh == null ? 0 : c1132900fTh.hashCode())) * 31;
        C1132900fTh c1132900fTh2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1132900fTh2 == null ? 0 : c1132900fTh2.hashCode())) * 31;
        C1126490fJM c1126490fJM = this.LIZLLL;
        int iHashCode4 = (((((((((((((((((iHashCode3 + (c1126490fJM == null ? 0 : c1126490fJM.hashCode())) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + Float.floatToIntBits(this.LJII)) * 31) + Float.floatToIntBits(this.LJIIIIZZ)) * 31) + Float.floatToIntBits(this.LJIIIZ)) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31;
        View.OnClickListener onClickListener = this.LJIIL;
        int iHashCode5 = (iHashCode4 + (onClickListener == null ? 0 : onClickListener.hashCode())) * 31;
        View.OnClickListener onClickListener2 = this.LJIILIIL;
        return iHashCode5 + (onClickListener2 != null ? onClickListener2.hashCode() : 0);
    }

    public final String toString() {
        return "PendantCapsuleData(background=" + this.LIZ + ", capsuleText=" + this.LIZIZ + ", preCapsuleText=" + this.LIZJ + ", preCapsuleTextFrequency=" + this.LIZLLL + ", marginTopDip=" + this.LJ + ", capsuleWidthDip=" + this.LJFF + ", capsuleHeightDip=" + this.LJI + ", capsuleTextSizeDip=" + this.LJII + ", capsuleTopPadding=" + this.LJIIIIZZ + ", capsuleBottomPadding=" + this.LJIIIZ + ", capsuleContainerWidthDip=" + this.LJIIJ + ", capsuleContainerHeightDip=" + this.LJIIJJI + ", capsuleAreaClickListener=" + this.LJIIL + ", centerAreaClickListener=" + this.LJIILIIL + ')';
    }

    public C1127350fKk(C1135130fXI c1135130fXI, C1132900fTh c1132900fTh, C1132900fTh c1132900fTh2, C1126490fJM c1126490fJM, int i, int i2, int i3, float f, float f2, float f3, int i4, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, int i5) {
        int i6;
        C1132900fTh c1132900fTh3 = c1132900fTh;
        C1132900fTh c1132900fTh4 = c1132900fTh2;
        C1126490fJM c1126490fJM2 = c1126490fJM;
        int i7 = i;
        int i8 = i2;
        int i9 = i3;
        float f4 = f;
        float f5 = f2;
        View.OnClickListener onClickListener3 = onClickListener;
        C1135130fXI c1135130fXI2 = (i5 & 1) != 0 ? null : c1135130fXI;
        c1132900fTh3 = (i5 & 2) != 0 ? null : c1132900fTh3;
        c1132900fTh4 = (i5 & 4) != 0 ? null : c1132900fTh4;
        c1126490fJM2 = (i5 & 8) != 0 ? null : c1126490fJM2;
        i7 = (i5 & 16) != 0 ? 36 : i7;
        i8 = (i5 & 32) != 0 ? -2 : i8;
        i9 = (i5 & 64) != 0 ? -2 : i9;
        f4 = (i5 & 128) != 0 ? 0.0f : f4;
        f5 = (i5 & 256) != 0 ? 0.0f : f5;
        float f6 = (i5 & 512) == 0 ? f3 : 0.0f;
        if ((i5 & 1024) != 0) {
            i6 = 72;
        } else {
            i6 = 0;
        }
        int i10 = (i5 & 2048) == 0 ? i4 : -2;
        onClickListener3 = (i5 & 4096) != 0 ? null : onClickListener3;
        View.OnClickListener onClickListener4 = (i5 & 8192) == 0 ? onClickListener2 : null;
        this.LIZ = c1135130fXI2;
        this.LIZIZ = c1132900fTh3;
        this.LIZJ = c1132900fTh4;
        this.LIZLLL = c1126490fJM2;
        this.LJ = i7;
        this.LJFF = i8;
        this.LJI = i9;
        this.LJII = f4;
        this.LJIIIIZZ = f5;
        this.LJIIIZ = f6;
        this.LJIIJ = i6;
        this.LJIIJJI = i10;
        this.LJIIL = onClickListener3;
        this.LJIILIIL = onClickListener4;
    }
}
