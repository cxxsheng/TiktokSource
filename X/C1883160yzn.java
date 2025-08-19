package X;

import android.content.DialogInterface;
import android.util.Size;
import android.view.View;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yzn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1883160yzn {
    public CreativeStyleProgressBuilder.CancelType LIZ;
    public boolean LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public DialogInterface.OnDismissListener LJ;
    public DialogInterface.OnShowListener LJFF;
    public DialogInterface.OnCancelListener LJI;
    public View.OnClickListener LJII;
    public int LJIIIIZZ;
    public Size LJIIIZ;
    public Integer LJIIJ;
    public int[] LJIIJJI;
    public int LJIIL;

    public C1883160yzn() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1883160yzn)) {
            return false;
        }
        C1883160yzn c1883160yzn = (C1883160yzn) obj;
        return this.LIZ == c1883160yzn.LIZ && this.LIZIZ == c1883160yzn.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1883160yzn.LIZJ) && this.LIZLLL == c1883160yzn.LIZLLL && Intrinsics.areEqual(this.LJ, c1883160yzn.LJ) && Intrinsics.areEqual(this.LJFF, c1883160yzn.LJFF) && Intrinsics.areEqual(this.LJI, c1883160yzn.LJI) && Intrinsics.areEqual(this.LJII, c1883160yzn.LJII) && this.LJIIIIZZ == c1883160yzn.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1883160yzn.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1883160yzn.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1883160yzn.LJIIJJI) && this.LJIIL == c1883160yzn.LJIIL;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        DialogInterface.OnDismissListener onDismissListener = this.LJ;
        int iHashCode3 = (iHashCode2 + (onDismissListener == null ? 0 : onDismissListener.hashCode())) * 31;
        DialogInterface.OnShowListener onShowListener = this.LJFF;
        int iHashCode4 = (iHashCode3 + (onShowListener == null ? 0 : onShowListener.hashCode())) * 31;
        DialogInterface.OnCancelListener onCancelListener = this.LJI;
        int iHashCode5 = (iHashCode4 + (onCancelListener == null ? 0 : onCancelListener.hashCode())) * 31;
        View.OnClickListener onClickListener = this.LJII;
        int iHashCode6 = (((iHashCode5 + (onClickListener == null ? 0 : onClickListener.hashCode())) * 31) + this.LJIIIIZZ) * 31;
        Size size = this.LJIIIZ;
        int iHashCode7 = (iHashCode6 + (size == null ? 0 : size.hashCode())) * 31;
        Integer num = this.LJIIJ;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        int[] iArr = this.LJIIJJI;
        return ((iHashCode8 + (iArr != null ? Arrays.hashCode(iArr) : 0)) * 31) + this.LJIIL;
    }

    public final String toString() {
        return "CreativeStyleProgressConfig(cancelViewVisibleType=" + this.LIZ + ", isShowProgress=" + this.LIZIZ + ", message=" + this.LIZJ + ", cancelable=" + this.LIZLLL + ", dismissListener=" + this.LJ + ", showListener=" + this.LJFF + ", cancelListener=" + this.LJI + ", clickCancelListener=" + this.LJII + ", backgroundRes=" + this.LJIIIIZZ + ", contentViewSize=" + this.LJIIIZ + ", statusViewGravity=" + this.LJIIJ + ", rootViewPadding=" + Arrays.toString(this.LJIIJJI) + ", actionScene=" + this.LJIIL + ')';
    }

    public C1883160yzn(int i) {
        CreativeStyleProgressBuilder.CancelType cancelViewVisibleType = CreativeStyleProgressBuilder.CancelType.GONE;
        Intrinsics.checkNotNullParameter(cancelViewVisibleType, "cancelViewVisibleType");
        this.LIZ = cancelViewVisibleType;
        this.LIZIZ = false;
        this.LIZJ = null;
        this.LIZLLL = false;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = -1;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = -1;
    }
}
