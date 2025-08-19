package X;

import Y.ACallableS135S0200000_42;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;

/* renamed from: X.162K, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C162K implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C162J<Object> a;

    public C162K(C162J<Object> c162j) {
        this.a = c162j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list;
        if (!this.a.d.isEmpty()) {
            try {
                Object objClone = this.a.d.clone();
                if (objClone instanceof List) {
                    list = (List) objClone;
                } else {
                    list = null;
                }
                this.a.d.clear();
                Task.call(new ACallableS135S0200000_42(list, this.a, 3), ImThreadManager.LJFF());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.com.RecyclerViewItemShowReporter$mobRunnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog.e("RecyclerViewBuriedPoint", "Mob Item error" + th);
            }
        }
        this.a.LIZ();
    }
}
