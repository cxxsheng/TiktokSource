package X;

import android.content.Context;
import android.os.Looper;
import android.os.MessageQueue;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0H99, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H99 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;

    public C0H99(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0H9A
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                C0H9C.LIZ(this.LIZ.a);
                return false;
            }
        });
    }
}
