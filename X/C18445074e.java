package X;

import android.content.Context;
import android.content.DialogInterface;

/* renamed from: X.074e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18445074e {
    public final C18446074f LIZ;

    public final void LIZIZ(int i) {
        CharSequence text;
        Context context = this.LIZ.LIZIZ;
        if (context != null) {
            text = context.getText(i);
        } else {
            text = null;
        }
        this.LIZ.LIZLLL = text;
    }

    public C18445074e(Context context, int i) {
        C18446074f c18446074f = new C18446074f();
        this.LIZ = c18446074f;
        c18446074f.LIZIZ = context;
        c18446074f.LIZ = i;
    }

    public final void LIZ(int i, int i2, DialogInterface.OnClickListener onClickListener) {
        CharSequence text;
        Context context = this.LIZ.LIZIZ;
        if (context == null || (text = context.getText(i2)) == null) {
            text = "";
        }
        if (i <= 4) {
            C1276104sG[] c1276104sGArr = this.LIZ.LJ;
            C1276104sG c1276104sG = c1276104sGArr[i];
            if (c1276104sG == null) {
                c1276104sG = new C1276104sG();
                c1276104sGArr[i] = c1276104sG;
            }
            c1276104sG.LIZ = text;
            c1276104sG.LIZIZ = onClickListener;
        }
    }
}
