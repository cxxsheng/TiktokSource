package X;

import android.graphics.drawable.Drawable;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1488260oir {
    public Drawable LIZ;
    public final Drawable LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final Drawable LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final Drawable LJIILIIL;
    public final Drawable LJIILJJIL;
    public final Drawable LJIILL;
    public final int LJIILLIIL;
    public final int LJIIZILJ;
    public final Drawable LJIJ;
    public final int LJIJI;
    public final Drawable LJIJJ;
    public final int LJIJJLI;
    public final Drawable LJIL;
    public final Drawable LJJ;
    public final Drawable LJJI;

    public C1488260oir() {
        this(null, null, 0, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, null, null, 0, 0, null, 0, null, 0, null, null, 33554431);
    }

    public C1488260oir(Drawable drawable, Drawable drawable2, int i, int i2, int i3, int i4, int i5, int i6, int i7, Drawable drawable3, int i8, int i9, int i10, Drawable drawable4, Drawable drawable5, Drawable drawable6, int i11, int i12, Drawable drawable7, int i13, Drawable drawable8, int i14, Drawable drawable9, Drawable drawable10, int i15) {
        Drawable submitButtonEnable;
        int iLJ = i9;
        int iLJ2 = i8;
        Drawable submitBtnBgRes = drawable3;
        int iLJ3 = i5;
        int iLJ4 = i4;
        int iLJ5 = i3;
        Drawable bgColorResWithOutRadius = drawable2;
        int iLJ6 = i7;
        int iLJ7 = i2;
        int iLJ8 = i;
        int iLJ9 = i6;
        Drawable bgColorRes = drawable;
        Drawable backIvDrawable = drawable10;
        Drawable editBgDrawable = drawable5;
        int iLJ10 = i14;
        int iLJ11 = i13;
        Drawable submitButtonDisable = drawable9;
        Drawable auditStatusLeftDrawable = drawable7;
        Drawable fanGroupChooseAreaBg = drawable4;
        int iLJ12 = i10;
        int iLJ13 = i12;
        Drawable switchLeftDrawable = drawable8;
        int iLJ14 = i11;
        Drawable timeArrowDrawable = drawable6;
        bgColorRes = (i15 & 1) != 0 ? C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086454) : bgColorRes;
        bgColorResWithOutRadius = (i15 & 2) != 0 ? C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086455) : bgColorResWithOutRadius;
        iLJ8 = (i15 & 4) != 0 ? C1621630sBy.LJ(R.color.__res_0x7f061eb1) : iLJ8;
        iLJ7 = (i15 & 8) != 0 ? C1621630sBy.LJ(R.color.__res_0x7f062312) : iLJ7;
        iLJ5 = (i15 & 16) != 0 ? C1621630sBy.LJ(R.color.__res_0x7f061eb1) : iLJ5;
        iLJ4 = (i15 & 32) != 0 ? C1621630sBy.LJ(R.color.__res_0x7f062311) : iLJ4;
        iLJ3 = (i15 & 64) != 0 ? C1621630sBy.LJ(R.color.__res_0x7f062312) : iLJ3;
        iLJ9 = (i15 & 128) != 0 ? C1621630sBy.LJ(R.color.__res_0x7f061eb1) : iLJ9;
        iLJ6 = (i15 & 256) != 0 ? C1621630sBy.LJ(R.color.__res_0x7f061eb1) : iLJ6;
        submitBtnBgRes = (i15 & 512) != 0 ? C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086099) : submitBtnBgRes;
        iLJ2 = (i15 & 1024) != 0 ? C1621630sBy.LJ(R.color.__res_0x7f0623a8) : iLJ2;
        iLJ = (i15 & 2048) != 0 ? C1621630sBy.LJ(R.color.__res_0x7f061eaf) : iLJ;
        iLJ12 = (i15 & 4096) != 0 ? C1621630sBy.LJ(R.color.__res_0x7f061eb0) : iLJ12;
        fanGroupChooseAreaBg = (i15 & 8192) != 0 ? C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086086) : fanGroupChooseAreaBg;
        editBgDrawable = (i15 & 16384) != 0 ? C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086082) : editBgDrawable;
        timeArrowDrawable = (32768 & i15) != 0 ? C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0868a1) : timeArrowDrawable;
        iLJ14 = (65536 & i15) != 0 ? C1621630sBy.LJ(R.color.__res_0x7f061eb6) : iLJ14;
        iLJ13 = (131072 & i15) != 0 ? C1621630sBy.LJ(R.color.__res_0x7f061eb5) : iLJ13;
        auditStatusLeftDrawable = (262144 & i15) != 0 ? C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08689f) : auditStatusLeftDrawable;
        iLJ11 = (524288 & i15) != 0 ? C1621630sBy.LJ(R.color.__res_0x7f061eb1) : iLJ11;
        switchLeftDrawable = (1048576 & i15) != 0 ? C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0868a0) : switchLeftDrawable;
        iLJ10 = (2097152 & i15) != 0 ? C1621630sBy.LJ(R.color.__res_0x7f061eb7) : iLJ10;
        submitButtonDisable = (4194304 & i15) != 0 ? C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086086) : submitButtonDisable;
        if ((8388608 & i15) != 0) {
            submitButtonEnable = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086095);
        } else {
            submitButtonEnable = null;
        }
        backIvDrawable = (i15 & ViewCompat.MEASURED_STATE_TOO_SMALL) != 0 ? C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0866fa) : backIvDrawable;
        Intrinsics.checkNotNullParameter(bgColorRes, "bgColorRes");
        Intrinsics.checkNotNullParameter(bgColorResWithOutRadius, "bgColorResWithOutRadius");
        Intrinsics.checkNotNullParameter(submitBtnBgRes, "submitBtnBgRes");
        Intrinsics.checkNotNullParameter(fanGroupChooseAreaBg, "fanGroupChooseAreaBg");
        Intrinsics.checkNotNullParameter(editBgDrawable, "editBgDrawable");
        Intrinsics.checkNotNullParameter(timeArrowDrawable, "timeArrowDrawable");
        Intrinsics.checkNotNullParameter(auditStatusLeftDrawable, "auditStatusLeftDrawable");
        Intrinsics.checkNotNullParameter(switchLeftDrawable, "switchLeftDrawable");
        Intrinsics.checkNotNullParameter(submitButtonDisable, "submitButtonDisable");
        Intrinsics.checkNotNullParameter(submitButtonEnable, "submitButtonEnable");
        Intrinsics.checkNotNullParameter(backIvDrawable, "backIvDrawable");
        this.LIZ = bgColorRes;
        this.LIZIZ = bgColorResWithOutRadius;
        this.LIZJ = iLJ8;
        this.LIZLLL = iLJ7;
        this.LJ = iLJ5;
        this.LJFF = iLJ4;
        this.LJI = iLJ3;
        this.LJII = iLJ9;
        this.LJIIIIZZ = iLJ6;
        this.LJIIIZ = submitBtnBgRes;
        this.LJIIJ = iLJ2;
        this.LJIIJJI = iLJ;
        this.LJIIL = iLJ12;
        this.LJIILIIL = fanGroupChooseAreaBg;
        this.LJIILJJIL = editBgDrawable;
        this.LJIILL = timeArrowDrawable;
        this.LJIILLIIL = iLJ14;
        this.LJIIZILJ = iLJ13;
        this.LJIJ = auditStatusLeftDrawable;
        this.LJIJI = iLJ11;
        this.LJIJJ = switchLeftDrawable;
        this.LJIJJLI = iLJ10;
        this.LJIL = submitButtonDisable;
        this.LJJ = submitButtonEnable;
        this.LJJI = backIvDrawable;
    }
}
