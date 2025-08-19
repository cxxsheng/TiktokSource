package X;

import android.graphics.drawable.Drawable;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oiv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1488300oiv {
    public final Drawable LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final Drawable LJFF;
    public final Drawable LJI;
    public final Drawable LJII;

    public C1488300oiv() {
        this(null, null, 0, 0, null, null, null, null, 0, 0, null, null, null, null, 33554431);
    }

    public C1488300oiv(Drawable drawable, Drawable drawable2, int i, int i2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6, int i3, int i4, Drawable drawable7, Drawable drawable8, Drawable drawable9, Drawable drawable10, int i5) {
        Drawable submitButtonEnable;
        int iLJ = i;
        Drawable bgColorResWithOutRadius = drawable2;
        Drawable bgColorRes = drawable;
        Drawable fanGroupChooseAreaBg = drawable4;
        Drawable submitBtnBgRes = drawable3;
        int iLJ2 = i2;
        int iLJ3 = i3;
        Drawable timeArrowDrawable = drawable6;
        Drawable editBgDrawable = drawable5;
        Drawable switchLeftDrawable = drawable8;
        Drawable auditStatusLeftDrawable = drawable7;
        int iLJ4 = i4;
        Drawable backIvDrawable = drawable10;
        Drawable submitButtonDisable = drawable9;
        bgColorRes = (i5 & 1) != 0 ? C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086454) : bgColorRes;
        bgColorResWithOutRadius = (i5 & 2) != 0 ? C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086455) : bgColorResWithOutRadius;
        iLJ = (i5 & 4) != 0 ? C1621630sBy.LJ(R.color.__res_0x7f061eb1) : iLJ;
        if ((i5 & 8) != 0) {
            C1621630sBy.LJ(R.color.__res_0x7f062312);
        }
        if ((i5 & 16) != 0) {
            C1621630sBy.LJ(R.color.__res_0x7f061eb1);
        }
        if ((i5 & 32) != 0) {
            C1621630sBy.LJ(R.color.__res_0x7f062311);
        }
        if ((i5 & 64) != 0) {
            C1621630sBy.LJ(R.color.__res_0x7f062312);
        }
        iLJ2 = (i5 & 128) != 0 ? C1621630sBy.LJ(R.color.__res_0x7f061eb1) : iLJ2;
        if ((i5 & 256) != 0) {
            C1621630sBy.LJ(R.color.__res_0x7f061eb1);
        }
        submitBtnBgRes = (i5 & 512) != 0 ? C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086099) : submitBtnBgRes;
        if ((i5 & 1024) != 0) {
            C1621630sBy.LJ(R.color.__res_0x7f0623a8);
        }
        if ((i5 & 2048) != 0) {
            C1621630sBy.LJ(R.color.__res_0x7f061eaf);
        }
        if ((i5 & 4096) != 0) {
            C1621630sBy.LJ(R.color.__res_0x7f061eb0);
        }
        fanGroupChooseAreaBg = (i5 & 8192) != 0 ? C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086086) : fanGroupChooseAreaBg;
        editBgDrawable = (i5 & 16384) != 0 ? C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086082) : editBgDrawable;
        timeArrowDrawable = (32768 & i5) != 0 ? C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0868a1) : timeArrowDrawable;
        iLJ3 = (65536 & i5) != 0 ? C1621630sBy.LJ(R.color.__res_0x7f061eb6) : iLJ3;
        iLJ4 = (131072 & i5) != 0 ? C1621630sBy.LJ(R.color.__res_0x7f061eb5) : iLJ4;
        auditStatusLeftDrawable = (262144 & i5) != 0 ? C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08689f) : auditStatusLeftDrawable;
        if ((524288 & i5) != 0) {
            C1621630sBy.LJ(R.color.__res_0x7f061eb1);
        }
        switchLeftDrawable = (1048576 & i5) != 0 ? C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0868a0) : switchLeftDrawable;
        if ((2097152 & i5) != 0) {
            C1621630sBy.LJ(R.color.__res_0x7f061eb7);
        }
        submitButtonDisable = (4194304 & i5) != 0 ? C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086086) : submitButtonDisable;
        if ((8388608 & i5) != 0) {
            submitButtonEnable = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086095);
        } else {
            submitButtonEnable = null;
        }
        backIvDrawable = (i5 & ViewCompat.MEASURED_STATE_TOO_SMALL) != 0 ? C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0866fa) : backIvDrawable;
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
        this.LIZIZ = iLJ;
        this.LIZJ = iLJ2;
        this.LIZLLL = iLJ3;
        this.LJ = iLJ4;
        this.LJFF = submitButtonDisable;
        this.LJI = submitButtonEnable;
        this.LJII = backIvDrawable;
    }
}
