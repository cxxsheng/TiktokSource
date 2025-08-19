package X;

import com.ss.android.ugc.aweme.im.pushrefresh.IMPushRefreshWsBridge;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0yYg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class RunnableC1866350yYg implements Runnable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        IMLog.i("run task");
        AtomicBoolean atomicBoolean = IMPushRefreshWsBridge.a;
        C1866320yYd.LIZ("InitTask");
    }
}
