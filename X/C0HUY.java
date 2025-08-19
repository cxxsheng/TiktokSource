package X;

import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0HUY, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HUY extends TransmitTimerTask {
    public static volatile C0HUY c;
    public CallbackRunnable _d_p;
    public final AtomicBoolean b = new AtomicBoolean(false);

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay(this);
            C0HZA.LIZIZ("NotificationTimer", "on NotificationTimer#run,handleMessageNotBeenShown");
            this.b.compareAndSet(true, false);
            ((C443820HLt) C0HZ3.LJIJJLI.LJFF()).LIZLLL();
        } finally {
            StackCarrier.restore(this);
        }
    }
}
