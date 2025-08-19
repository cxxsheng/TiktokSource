package X;

import android.app.Activity;
import android.app.Dialog;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.event.InnerEventHelper;

/* renamed from: X.0x1F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1807180x1F {
    public final Activity LIZ;
    public Dialog LIZIZ;
    public boolean LIZJ;
    public InterfaceC1807230x1K LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public long LJIIIIZZ;
    public BdpAppContext LJIIIZ;

    public final void LIZIZ() {
        BdpThreadUtil.runOnUIThread(new RunnableC1807190x1G(this));
    }

    public C1807180x1F(Activity activity) {
        this.LIZ = activity;
    }

    public C1807180x1F(Activity activity, InterfaceC1807230x1K interfaceC1807230x1K) {
        this.LIZ = activity;
        this.LIZLLL = interfaceC1807230x1K;
    }

    public final void LIZ(final String str, final String str2) {
        BdpThreadUtil.runOnUIThread(new Runnable(str, str2) { // from class: X.0x1H
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1807180x1F c1807180x1F = this.a;
                if (c1807180x1F.LIZIZ != null && c1807180x1F.LIZJ) {
                    c1807180x1F.LIZJ = false;
                    Activity activity = c1807180x1F.LIZ;
                    if (activity != null && !activity.isFinishing()) {
                        this.a.LIZIZ.dismiss();
                    }
                    C1807180x1F c1807180x1F2 = this.a;
                    InnerEventHelper.mpShareWindow(c1807180x1F2.LJIIIZ, c1807180x1F2.LJFF, c1807180x1F2.LJII, c1807180x1F2.LJ, c1807180x1F2.LJI, "cancel", c1807180x1F2.LJIIIIZZ, null);
                    InterfaceC1807230x1K interfaceC1807230x1K = this.a.LIZLLL;
                    if (interfaceC1807230x1K != null) {
                        interfaceC1807230x1K.onHide();
                    }
                }
            }
        });
    }
}
