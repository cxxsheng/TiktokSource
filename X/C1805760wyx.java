package X;

import android.app.Activity;
import android.app.Dialog;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wyx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1805760wyx {
    public final Activity LIZ;
    public Dialog LIZIZ;
    public boolean LIZJ;
    public InterfaceC1805810wz2 LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public long LJIIIIZZ;
    public BdpAppContext LJIIIZ;

    public C1805760wyx(Activity activity) {
        this.LIZ = activity;
    }

    public final void LIZ(final String str, final String str2) {
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0wyz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1805760wyx c1805760wyx = this.c;
                Dialog dialog = c1805760wyx.LIZIZ;
                if (dialog != null && c1805760wyx.LIZJ) {
                    c1805760wyx.LIZJ = false;
                    dialog.dismiss();
                    C1805760wyx c1805760wyx2 = this.c;
                    C482310Ip0.LJJJIL(c1805760wyx2.LJIIIZ, c1805760wyx2.LJFF, c1805760wyx2.LJII, c1805760wyx2.LJ, c1805760wyx2.LJI, c1805760wyx2.LJIIIIZZ);
                    InterfaceC1805810wz2 interfaceC1805810wz2 = this.c.LIZLLL;
                    if (interfaceC1805810wz2 != null) {
                        interfaceC1805810wz2.LIZ(str, str2);
                    }
                }
            }
        });
    }
}
