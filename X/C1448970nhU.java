package X;

import android.os.CountDownTimer;
import android.view.View;
import android.widget.TextView;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0nhU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1448970nhU {
    public TextView LIZ;
    public View LIZIZ;
    public C1438090nPw LIZJ;
    public final CountDownTimerC1448960nhT LIZLLL = new CountDownTimer() { // from class: X.0nhT
        public AsyncContext _async_context;

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                C1438090nPw c1438090nPw = this.LIZ.LIZJ;
                if (c1438090nPw != null) {
                    c1438090nPw.LIZLLL();
                }
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        {
            super(PageSessionHandleDelay.DEFAULT, 1000L);
        }
    };
}
