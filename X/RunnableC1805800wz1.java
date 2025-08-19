package X;

import android.app.Dialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wz1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class RunnableC1805800wz1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1805760wyx a;

    @Override // java.lang.Runnable
    public final void run() {
        C1805760wyx c1805760wyx = this.a;
        Dialog dialog = c1805760wyx.LIZIZ;
        if (dialog != null && c1805760wyx.LIZJ) {
            c1805760wyx.LIZJ = false;
            dialog.dismiss();
            InterfaceC1805810wz2 interfaceC1805810wz2 = this.a.LIZLLL;
            if (interfaceC1805810wz2 != null) {
                interfaceC1805810wz2.LIZ("", "");
            }
        }
    }

    public RunnableC1805800wz1(C1805760wyx c1805760wyx) {
        this.a = c1805760wyx;
    }
}
