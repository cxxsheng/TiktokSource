package X;

import android.os.CountDownTimer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0NDx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class CountDownTimerC594660NDx extends CountDownTimer {
    public C0NEJ LIZ;
    public AsyncContext _async_context;

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            C0NEJ c0nej = this.LIZ;
            if (c0nej != null) {
                c0nej.onFinish();
            }
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public CountDownTimerC594660NDx(long j) {
        super(j, 1000L);
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        C0NEJ c0nej = this.LIZ;
        if (c0nej != null) {
            c0nej.LIZ();
        }
    }
}
