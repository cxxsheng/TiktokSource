package X;

import android.os.Looper;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* renamed from: X.0fvR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class HandlerC1150100fvR extends TransmitHandler {
    public final WeakReference<InterfaceC1150110fvS> r;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            InterfaceC1150110fvS interfaceC1150110fvS = this.r.get();
            if (interfaceC1150110fvS != null && message != null) {
                interfaceC1150110fvS.handleMsg(message);
            }
        } finally {
            StackCarrier.restore();
        }
    }

    public HandlerC1150100fvR(Looper looper, InterfaceC1150110fvS interfaceC1150110fvS) {
        super(looper);
        this.r = new WeakReference<>(interfaceC1150110fvS);
    }
}
