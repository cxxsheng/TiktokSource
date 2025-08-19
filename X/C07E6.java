package X;

import android.content.DialogInterface;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.message.Text;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07E6, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07E6 {
    public int LIZ;
    public ImageModel LIZIZ;
    public Text LIZJ;
    public Text LIZLLL;
    public String LJ;
    public DialogInterface.OnClickListener LJFF;
    public String LJI;
    public DialogInterface.OnClickListener LJII;
    public String LJIIIIZZ;
    public final DialogInterface.OnClickListener LJIIIZ;
    public Text LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public DialogInterface.OnClickListener LJIILIIL;
    public DialogInterface.OnClickListener LJIILJJIL;
    public final DialogInterface.OnCancelListener LJIILL;
    public DialogInterface.OnShowListener LJIILLIIL;
    public final DialogInterface.OnDismissListener LJIIZILJ;
    public String LJIJ;
    public String LJIJI;
    public String LJIJJ;
    public String LJIJJLI;

    public C07E6() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C07E6)) {
            return false;
        }
        C07E6 c07e6 = (C07E6) obj;
        return this.LIZ == c07e6.LIZ && Intrinsics.areEqual(this.LIZIZ, c07e6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c07e6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c07e6.LIZLLL) && Intrinsics.areEqual(this.LJ, c07e6.LJ) && Intrinsics.areEqual(this.LJFF, c07e6.LJFF) && Intrinsics.areEqual(this.LJI, c07e6.LJI) && Intrinsics.areEqual(this.LJII, c07e6.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c07e6.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c07e6.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c07e6.LJIIJ) && this.LJIIJJI == c07e6.LJIIJJI && this.LJIIL == c07e6.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c07e6.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c07e6.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c07e6.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c07e6.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c07e6.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c07e6.LJIJ) && Intrinsics.areEqual(this.LJIJI, c07e6.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c07e6.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c07e6.LJIJJLI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        ImageModel imageModel = this.LIZIZ;
        int iHashCode = (i + (imageModel == null ? 0 : imageModel.hashCode())) * 31;
        Text text = this.LIZJ;
        int iHashCode2 = (iHashCode + (text == null ? 0 : text.hashCode())) * 31;
        Text text2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (text2 == null ? 0 : text2.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        DialogInterface.OnClickListener onClickListener = this.LJFF;
        int iHashCode5 = (iHashCode4 + (onClickListener == null ? 0 : onClickListener.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        DialogInterface.OnClickListener onClickListener2 = this.LJII;
        int iHashCode7 = (iHashCode6 + (onClickListener2 == null ? 0 : onClickListener2.hashCode())) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        DialogInterface.OnClickListener onClickListener3 = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (onClickListener3 == null ? 0 : onClickListener3.hashCode())) * 31;
        Text text3 = this.LJIIJ;
        int iHashCode10 = (((((iHashCode9 + (text3 == null ? 0 : text3.hashCode())) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31;
        DialogInterface.OnClickListener onClickListener4 = this.LJIILIIL;
        int iHashCode11 = (iHashCode10 + (onClickListener4 == null ? 0 : onClickListener4.hashCode())) * 31;
        DialogInterface.OnClickListener onClickListener5 = this.LJIILJJIL;
        int iHashCode12 = (iHashCode11 + (onClickListener5 == null ? 0 : onClickListener5.hashCode())) * 31;
        DialogInterface.OnCancelListener onCancelListener = this.LJIILL;
        int iHashCode13 = (iHashCode12 + (onCancelListener == null ? 0 : onCancelListener.hashCode())) * 31;
        DialogInterface.OnShowListener onShowListener = this.LJIILLIIL;
        int iHashCode14 = (iHashCode13 + (onShowListener == null ? 0 : onShowListener.hashCode())) * 31;
        DialogInterface.OnDismissListener onDismissListener = this.LJIIZILJ;
        int iHashCode15 = (iHashCode14 + (onDismissListener == null ? 0 : onDismissListener.hashCode())) * 31;
        String str4 = this.LJIJ;
        int iHashCode16 = (iHashCode15 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIJI;
        int iHashCode17 = (iHashCode16 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIJJ;
        int iHashCode18 = (iHashCode17 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIJJLI;
        return iHashCode18 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        return "DialogParameter(mType=" + this.LIZ + ", mIcon=" + this.LIZIZ + ", mTitle=" + this.LIZJ + ", mSubTitle=" + this.LIZLLL + ", mFirstButtonText=" + this.LJ + ", mFirstButtonClickListener=" + this.LJFF + ", mSecondButtonText=" + this.LJI + ", mSecondButtonClickListener=" + this.LJII + ", mThirdButtonText=" + this.LJIIIIZZ + ", mThirdButtonClickListener=" + this.LJIIIZ + ", mExtraMessage=" + this.LJIIJ + ", mCancelable=" + this.LJIIJJI + ", mCancelOutside=" + this.LJIIL + ", mCloseViewListener=" + this.LJIILIIL + ", mExtraMessageClickListener=" + this.LJIILJJIL + ", mOnCancelListener=" + this.LJIILL + ", mOnShowListener=" + this.LJIILLIIL + ", mOnDismissListener=" + this.LJIIZILJ + ", mFirstButtonTextV2=" + this.LJIJ + ", mFirstButtonV2Schema=" + this.LJIJI + ", mSecondButtonTextV2=" + this.LJIJJ + ", mSecondButtonV2Schema=" + this.LJIJJLI + ')';
    }

    public C07E6(int i) {
        this.LIZ = 0;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = true;
        this.LJIIL = true;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = null;
        this.LJIILLIIL = null;
        this.LJIIZILJ = null;
        this.LJIJ = null;
        this.LJIJI = null;
        this.LJIJJ = null;
        this.LJIJJLI = null;
    }
}
