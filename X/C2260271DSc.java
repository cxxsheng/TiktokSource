package X;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DSc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2260271DSc {
    public CharSequence LIZ;
    public String LIZIZ;
    public final boolean LIZJ;
    public String LIZLLL;
    public DialogInterface.OnClickListener LJ;
    public Integer LJFF;
    public String LJI;
    public DialogInterface.OnClickListener LJII;
    public Integer LJIIIIZZ;
    public final String LJIIIZ;
    public final DialogInterface.OnClickListener LJIIJ;
    public final Integer LJIIJJI;
    public int LJIIL;
    public InterfaceC2260331DSi LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public Drawable LJIJ;
    public int LJIJI;
    public DialogInterface.OnDismissListener LJIJJ;
    public DialogInterface.OnCancelListener LJIJJLI;
    public int LJIL;
    public boolean LJJ;

    public C2260271DSc() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2260271DSc)) {
            return false;
        }
        C2260271DSc c2260271DSc = (C2260271DSc) obj;
        return Intrinsics.areEqual(this.LIZ, c2260271DSc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2260271DSc.LIZIZ) && this.LIZJ == c2260271DSc.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2260271DSc.LIZLLL) && Intrinsics.areEqual(this.LJ, c2260271DSc.LJ) && Intrinsics.areEqual(this.LJFF, c2260271DSc.LJFF) && Intrinsics.areEqual(this.LJI, c2260271DSc.LJI) && Intrinsics.areEqual(this.LJII, c2260271DSc.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2260271DSc.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2260271DSc.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2260271DSc.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2260271DSc.LJIIJJI) && this.LJIIL == c2260271DSc.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c2260271DSc.LJIILIIL) && this.LJIILJJIL == c2260271DSc.LJIILJJIL && this.LJIILL == c2260271DSc.LJIILL && this.LJIILLIIL == c2260271DSc.LJIILLIIL && this.LJIIZILJ == c2260271DSc.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c2260271DSc.LJIJ) && this.LJIJI == c2260271DSc.LJIJI && Intrinsics.areEqual(this.LJIJJ, c2260271DSc.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c2260271DSc.LJIJJLI) && this.LJIL == c2260271DSc.LJIL && this.LJJ == c2260271DSc.LJJ;
    }

    public final int hashCode() {
        CharSequence charSequence = this.LIZ;
        int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        DialogInterface.OnClickListener onClickListener = this.LJ;
        int iHashCode4 = (iHashCode3 + (onClickListener == null ? 0 : onClickListener.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        DialogInterface.OnClickListener onClickListener2 = this.LJII;
        int iHashCode7 = (iHashCode6 + (onClickListener2 == null ? 0 : onClickListener2.hashCode())) * 31;
        Integer num2 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        DialogInterface.OnClickListener onClickListener3 = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (onClickListener3 == null ? 0 : onClickListener3.hashCode())) * 31;
        Integer num3 = this.LJIIJJI;
        int iHashCode11 = (((iHashCode10 + (num3 == null ? 0 : num3.hashCode())) * 31) + this.LJIIL) * 31;
        InterfaceC2260331DSi interfaceC2260331DSi = this.LJIILIIL;
        int iHashCode12 = (((((((((iHashCode11 + (interfaceC2260331DSi == null ? 0 : interfaceC2260331DSi.hashCode())) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31) + (this.LJIILL ? 1231 : 1237)) * 31) + (this.LJIILLIIL ? 1231 : 1237)) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31;
        Drawable drawable = this.LJIJ;
        int iHashCode13 = (((iHashCode12 + (drawable == null ? 0 : drawable.hashCode())) * 31) + this.LJIJI) * 31;
        DialogInterface.OnDismissListener onDismissListener = this.LJIJJ;
        int iHashCode14 = (iHashCode13 + (onDismissListener == null ? 0 : onDismissListener.hashCode())) * 31;
        DialogInterface.OnCancelListener onCancelListener = this.LJIJJLI;
        return ((((iHashCode14 + (onCancelListener != null ? onCancelListener.hashCode() : 0)) * 31) + this.LJIL) * 31) + (this.LJJ ? 1231 : 1237);
    }

    public final String toString() {
        return "DialogConfig(message=" + ((Object) this.LIZ) + ", title=" + this.LIZIZ + ", buttonIsVertical=" + this.LIZJ + ", positiveMsg=" + this.LIZLLL + ", positiveClickListener=" + this.LJ + ", positiveTextColorType=" + this.LJFF + ", negativeMsg=" + this.LJI + ", negativeClickListener=" + this.LJII + ", negativeTextColorType=" + this.LJIIIIZZ + ", neutralMsg=" + this.LJIIIZ + ", neutralClickListener=" + this.LJIIJ + ", neutralTextColorType=" + this.LJIIJJI + ", buttonStyleType=" + this.LJIIL + ", createController=" + this.LJIILIIL + ", autoDismiss=" + this.LJIILJJIL + ", cancelable=" + this.LJIILL + ", canceledOnTouchOutside=" + this.LJIILLIIL + ", showCloseIcon=" + this.LJIIZILJ + ", topImageRes=" + this.LJIJ + ", topImageStyleType=" + this.LJIJI + ", dismissListener=" + this.LJIJJ + ", cancelListener=" + this.LJIJJLI + ", dialogScene=" + this.LJIL + ", invisiblePixelDialog=" + this.LJJ + ')';
    }

    public C2260271DSc(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = false;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = 0;
        this.LJIILIIL = null;
        this.LJIILJJIL = false;
        this.LJIILL = true;
        this.LJIILLIIL = true;
        this.LJIIZILJ = false;
        this.LJIJ = null;
        this.LJIJI = 0;
        this.LJIJJ = null;
        this.LJIJJLI = null;
        this.LJIL = -1;
        this.LJJ = false;
    }
}
