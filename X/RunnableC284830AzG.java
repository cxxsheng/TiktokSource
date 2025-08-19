package X;

import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Callable;

/* renamed from: X.0AzG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class RunnableC284830AzG implements Runnable {
    public CallbackRunnable _d_p;
    public final Callable<?> a;
    public final Message b;

    public RunnableC284830AzG() {
        throw null;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        Object objCall;
        try {
            objCall = this.a.call();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.tas58", "ru", "java/lang/Exception", ProfileManager.VERSION);
            objCall = e;
        }
        Message message = this.b;
        if (message != null) {
            message.obj = objCall;
            message.sendToTarget();
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskManager[");
        sb.append(this.a.toString());
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public RunnableC284830AzG(Callable callable, Message message) {
        this.a = callable;
        this.b = message;
    }
}
