package X;

import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* renamed from: X.0i7G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class HandlerC1234310i7G extends TransmitHandler {
    public final WeakReference<InterfaceC1234320i7H> r;

    public HandlerC1234310i7G(InterfaceC1234320i7H interfaceC1234320i7H) {
        this.r = new WeakReference<>(interfaceC1234320i7H);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            InterfaceC1234320i7H interfaceC1234320i7H = this.r.get();
            if (interfaceC1234320i7H != null && message != null) {
                interfaceC1234320i7H.handleMsg(message);
            }
        } finally {
            StackCarrier.restore();
        }
    }
}
