package X;

import android.graphics.Typeface;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w73, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1772340w73 {
    public final int LIZ;
    public final int LIZIZ;
    public final Integer LIZJ;
    public final Typeface LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final Integer LJI;
    public final Integer LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final Integer LJIIJ;
    public final Integer LJIIJJI;

    public C1772340w73() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1772340w73)) {
            return false;
        }
        C1772340w73 c1772340w73 = (C1772340w73) obj;
        return this.LIZ == c1772340w73.LIZ && this.LIZIZ == c1772340w73.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1772340w73.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1772340w73.LIZLLL) && Intrinsics.areEqual(this.LJ, c1772340w73.LJ) && this.LJFF == c1772340w73.LJFF && Intrinsics.areEqual(this.LJI, c1772340w73.LJI) && Intrinsics.areEqual(this.LJII, c1772340w73.LJII) && this.LJIIIIZZ == c1772340w73.LJIIIIZZ && this.LJIIIZ == c1772340w73.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1772340w73.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1772340w73.LJIIJJI);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        Integer num = this.LIZJ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Typeface typeface = this.LIZLLL;
        int iHashCode2 = (iHashCode + (typeface == null ? 0 : typeface.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.LJFF) * 31;
        Integer num2 = this.LJI;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJII;
        int iHashCode5 = (((((iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31;
        Integer num4 = this.LJIIJ;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJIIJJI;
        return iHashCode6 + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        return "MomentCameraUIConfigure(permissionButtonHeightDp=" + this.LIZ + ", permissionButtonTextSizeDp=" + this.LIZIZ + ", permissionButtonTextSizeSp=" + this.LIZJ + ", permissionButtonTextTypeface=" + this.LIZLLL + ", permissionButtonPrefixText=" + this.LJ + ", permissionButtonIconSizeDp=" + this.LJFF + ", permissionButtonBgColor=" + this.LJI + ", cameraPermissionButtonIconResId=" + this.LJII + ", requestPermissionButtonMarginDp=" + this.LJIIIIZZ + ", previewSwitchAnimationDuration=" + this.LJIIIZ + ", requestPermissionTitleResId=" + this.LJIIJ + ", requestPermissionMaskColorResId=" + this.LJIIJJI + ')';
    }

    public C1772340w73(int i) {
        this.LIZ = 44;
        this.LIZIZ = 14;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = 20;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = 64;
        this.LJIIIZ = 250;
        this.LJIIJ = null;
        this.LJIIJJI = null;
    }
}
