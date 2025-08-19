package X;

import android.os.CountDownTimer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;

/* renamed from: X.19Ke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class CountDownTimerC21562919Ke extends CountDownTimer {
    public final /* synthetic */ C21563119Kg LIZ;
    public AsyncContext _async_context;

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        TransmitHandler transmitHandler;
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            this.LIZ.LIZLLL = 0L;
            final C21563119Kg c21563119Kg = this.LIZ;
            Runnable runnable = (Runnable) new WeakReference(new Runnable() { // from class: X.19Km
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c21563119Kg.LIZ.invoke();
                }
            }).get();
            if (runnable != null && (transmitHandler = this.LIZ.LJ) != null) {
                transmitHandler.post(runnable);
            }
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        this.LIZ.LIZLLL = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownTimerC21562919Ke(long j, C21563119Kg c21563119Kg) {
        super(j, 100L);
        this.LIZ = c21563119Kg;
    }
}
