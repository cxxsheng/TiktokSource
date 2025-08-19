package X;

import android.os.Looper;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0WNU, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WNU extends TransmitHandler {
    public final boolean r;

    @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
    public final void dispatchMessage(Message message) {
        try {
            StackCarrier.replay(message);
            try {
                super.dispatchMessage(message);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.os.threads.OscarHandler", "com_bytedance_oscar_threads_OscarHandler_fork_by_async_dispatchMessage", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } finally {
            StackCarrier.restore();
        }
    }

    public C0WNU(Looper looper, boolean z) {
        super(looper);
        this.r = z;
    }

    @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
    public final boolean sendMessageAtTime(Message message, long j) {
        try {
            if (this.r) {
                message.setAsynchronous(true);
            }
            return super.sendMessageAtTime(message, j);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.os.threads.OscarHandler", "sendMessageAtTime", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
