package X;

import android.app.Dialog;
import java.lang.ref.WeakReference;

/* renamed from: X.0OQl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C623400OQl implements InterfaceC623510OQw {
    public boolean LIZ;
    public C623390OQk LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public C625210OXk LJI;

    public final void LIZ() {
        Dialog dialog;
        C623390OQk c623390OQk = this.LIZIZ;
        if (c623390OQk != null) {
            WeakReference<Dialog> weakReference = c623390OQk.LIZ;
            if (weakReference != null && (dialog = weakReference.get()) != null && dialog.isShowing()) {
                dialog.dismiss();
            }
            WeakReference<Dialog> weakReference2 = c623390OQk.LIZ;
            if (weakReference2 != null) {
                weakReference2.clear();
                c623390OQk.LIZ = null;
            }
            c623390OQk.LIZIZ = null;
            c623390OQk.LIZJ = null;
            c623390OQk.LIZLLL = 0L;
            this.LIZIZ = null;
        }
        this.LIZJ = null;
        this.LJ = null;
        this.LJFF = null;
        this.LIZ = false;
    }
}
