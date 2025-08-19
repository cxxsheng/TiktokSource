package X;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DSe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2260291DSe {
    public CharSequence LIZ;
    public String LIZIZ;
    public final boolean LIZJ;
    public String LIZLLL;
    public DialogInterface.OnClickListener LJ;
    public final Integer LJFF;
    public String LJI;
    public DialogInterface.OnClickListener LJII;
    public final Integer LJIIIIZZ;
    public final String LJIIIZ;
    public final DialogInterface.OnClickListener LJIIJ;
    public final Integer LJIIJJI;
    public final int LJIIL;
    public InterfaceC2260321DSh LJIILIIL;
    public final boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public final boolean LJIIZILJ;
    public final Drawable LJIJ;
    public final int LJIJI;
    public final DialogInterface.OnDismissListener LJIJJ;
    public final DialogInterface.OnCancelListener LJIJJLI;

    public C2260291DSe() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2260291DSe)) {
            return false;
        }
        C2260291DSe c2260291DSe = (C2260291DSe) obj;
        return Intrinsics.areEqual(this.LIZ, c2260291DSe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2260291DSe.LIZIZ) && this.LIZJ == c2260291DSe.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2260291DSe.LIZLLL) && Intrinsics.areEqual(this.LJ, c2260291DSe.LJ) && Intrinsics.areEqual(this.LJFF, c2260291DSe.LJFF) && Intrinsics.areEqual(this.LJI, c2260291DSe.LJI) && Intrinsics.areEqual(this.LJII, c2260291DSe.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2260291DSe.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2260291DSe.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2260291DSe.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2260291DSe.LJIIJJI) && this.LJIIL == c2260291DSe.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c2260291DSe.LJIILIIL) && this.LJIILJJIL == c2260291DSe.LJIILJJIL && this.LJIILL == c2260291DSe.LJIILL && this.LJIILLIIL == c2260291DSe.LJIILLIIL && this.LJIIZILJ == c2260291DSe.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c2260291DSe.LJIJ) && this.LJIJI == c2260291DSe.LJIJI && Intrinsics.areEqual(this.LJIJJ, c2260291DSe.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c2260291DSe.LJIJJLI);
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
        InterfaceC2260321DSh interfaceC2260321DSh = this.LJIILIIL;
        int iHashCode12 = (((((((((iHashCode11 + (interfaceC2260321DSh == null ? 0 : interfaceC2260321DSh.hashCode())) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31) + (this.LJIILL ? 1231 : 1237)) * 31) + (this.LJIILLIIL ? 1231 : 1237)) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31;
        Drawable drawable = this.LJIJ;
        int iHashCode13 = (((iHashCode12 + (drawable == null ? 0 : drawable.hashCode())) * 31) + this.LJIJI) * 31;
        DialogInterface.OnDismissListener onDismissListener = this.LJIJJ;
        int iHashCode14 = (iHashCode13 + (onDismissListener == null ? 0 : onDismissListener.hashCode())) * 31;
        DialogInterface.OnCancelListener onCancelListener = this.LJIJJLI;
        return iHashCode14 + (onCancelListener != null ? onCancelListener.hashCode() : 0);
    }

    public final String toString() {
        return "DialogConfig(message=" + ((Object) this.LIZ) + ", title=" + this.LIZIZ + ", buttonIsVertical=" + this.LIZJ + ", positiveMsg=" + this.LIZLLL + ", positiveClickListener=" + this.LJ + ", positiveTextColorType=" + this.LJFF + ", negativeMsg=" + this.LJI + ", negativeClickListener=" + this.LJII + ", negativeTextColorType=" + this.LJIIIIZZ + ", neutralMsg=" + this.LJIIIZ + ", neutralClickListener=" + this.LJIIJ + ", neutralTextColorType=" + this.LJIIJJI + ", buttonStyleType=" + this.LJIIL + ", createController=" + this.LJIILIIL + ", autoDismiss=" + this.LJIILJJIL + ", cancelable=" + this.LJIILL + ", canceledOnTouchOutside=" + this.LJIILLIIL + ", showCloseIcon=" + this.LJIIZILJ + ", topImageRes=" + this.LJIJ + ", topImageStyleType=" + this.LJIJI + ", dismissListener=" + this.LJIJJ + ", cancelListener=" + this.LJIJJLI + ')';
    }

    public C2260291DSe(int i) {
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
    }
}
