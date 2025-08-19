package X;

import android.os.CountDownTimer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0wPI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class CountDownTimerC1783650wPI extends CountDownTimer {
    public final /* synthetic */ C1783640wPH LIZ;
    public AsyncContext _async_context;

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            InterfaceC1783750wPS interfaceC1783750wPS = this.LIZ.LIZJ;
            if (interfaceC1783750wPS != null) {
                ((C1783720wPP) interfaceC1783750wPS).LIZ.LJIIIIZZ();
            }
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        C1783640wPH c1783640wPH = this.LIZ;
        c1783640wPH.LIZ = j;
        c1783640wPH.LIZJ.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownTimerC1783650wPI(C1783640wPH c1783640wPH, long j) {
        super(j, 100L);
        this.LIZ = c1783640wPH;
    }
}
