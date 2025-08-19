package X;

import android.os.CountDownTimer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.19IY, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19IY extends CountDownTimer {
    public final /* synthetic */ C19IX LIZ;
    public AsyncContext _async_context;

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            this.LIZ.LIZLLL = 0L;
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        C19IX c19ix = this.LIZ;
        c19ix.LIZLLL = j;
        c19ix.LIZIZ.invoke(Long.valueOf(j));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19IY(long j, C19IX c19ix) {
        super(j, 10L);
        this.LIZ = c19ix;
    }
}
