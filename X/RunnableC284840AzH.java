package X;

import android.os.Handler;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Callable;

/* renamed from: X.0AzH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class RunnableC284840AzH implements Runnable {
    public CallbackRunnable _d_p;
    public final Callable<?> a;
    public final Handler b;
    public final int c = 0;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskManager[");
        sb.append(this.a.toString());
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        Object objCall;
        try {
            objCall = this.a.call();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.tas59", "ru", "java/lang/Exception", ProfileManager.VERSION);
            objCall = e;
        }
        Message messageObtainMessage = this.b.obtainMessage(this.c);
        messageObtainMessage.obj = objCall;
        AsyncStackHandler.sendMessageAtFrontOfQueue(this.b, messageObtainMessage);
    }

    public RunnableC284840AzH(Callable callable, WeakHandler weakHandler) {
        this.a = callable;
        this.b = weakHandler;
    }
}
