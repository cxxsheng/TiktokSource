package X;

import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.gamecp.common.ui.LiveDialog;

/* renamed from: X.0WNl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C826460WNl {
    public final C826450WNk LIZ;

    public final LiveDialog LIZ() {
        C826450WNk c826450WNk = this.LIZ;
        return new LiveDialog(c826450WNk.LIZIZ, c826450WNk, null);
    }

    public final void LJ(float f) {
        this.LIZ.LJIIIIZZ = Float.valueOf(f);
    }

    public final void LJFF(int i) {
        this.LIZ.LIZLLL = this.LIZ.LIZIZ.getText(i);
    }

    public final void LJI(int i) {
        this.LIZ.LIZJ = this.LIZ.LIZIZ.getText(i);
    }

    public final C826460WNl LIZLLL(int i) {
        if (i > 4) {
            return this;
        }
        C826470WNm[] c826470WNmArr = this.LIZ.LJ;
        C826470WNm c826470WNm = c826470WNmArr[i];
        if (c826470WNm == null) {
            c826470WNm = new C826470WNm();
            c826470WNmArr[i] = c826470WNm;
        }
        c826470WNm.LIZJ = true;
        return this;
    }

    public C826460WNl(Context context, int i) {
        C826450WNk c826450WNk = new C826450WNk();
        this.LIZ = c826450WNk;
        c826450WNk.LIZIZ = context;
        c826450WNk.LIZ = i;
    }

    public final C826460WNl LIZIZ(int i, int i2, DialogInterface.OnClickListener onClickListener) {
        LIZJ(i, this.LIZ.LIZIZ.getText(i2), onClickListener);
        return this;
    }

    public final void LIZJ(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        if (i > 4) {
            return;
        }
        C826470WNm[] c826470WNmArr = this.LIZ.LJ;
        C826470WNm c826470WNm = c826470WNmArr[i];
        if (c826470WNm == null) {
            c826470WNm = new C826470WNm();
            c826470WNmArr[i] = c826470WNm;
        }
        c826470WNm.LIZ = charSequence;
        c826470WNm.LIZIZ = onClickListener;
    }
}
