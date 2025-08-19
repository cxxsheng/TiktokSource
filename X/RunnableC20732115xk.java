package X;

import Y.ARunnableS173S0200000_42;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.net.HttpType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;

/* renamed from: X.15xk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class RunnableC20732115xk implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;
    public final /* synthetic */ C20732215xl b;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C20732215xl c20732215xl = this.b;
            HttpType httpType = c20732215xl.LIZJ;
            String str = c20732215xl.LIZIZ;
            List<C2376871HuM> list = c20732215xl.LIZLLL;
            Object objLIZ = C20732215xl.LIZ(httpType, c20732215xl.LJ, str, c20732215xl.LJFF, list);
            if (this.b.LIZ != null) {
                Worker.postMain(new ARunnableS173S0200000_42(this, objLIZ, 0));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.AsyncHttpTask$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
            if (this.b.LIZ != null) {
                Worker.postMain(new Runnable() { // from class: X.15xj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        RunnableC20732115xk runnableC20732115xk = this.b;
                        if (runnableC20732115xk.b.LJI) {
                            C819590Vyk.LJ(runnableC20732115xk.a, e);
                        }
                        InterfaceC20732315xm<T> interfaceC20732315xm = this.b.b.LIZ;
                        if (interfaceC20732315xm != 0) {
                            interfaceC20732315xm.onError(e);
                        }
                    }
                });
            } else {
                C819590Vyk.LJ(this.a, e);
            }
        }
    }

    public RunnableC20732115xk(C20732215xl c20732215xl, Context context) {
        this.b = c20732215xl;
        this.a = context;
    }
}
