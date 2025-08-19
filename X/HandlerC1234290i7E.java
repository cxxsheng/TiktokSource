package X;

import android.os.Looper;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* renamed from: X.0i7E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class HandlerC1234290i7E extends TransmitHandler {
    public final WeakReference<InterfaceC1234300i7F> r;

    public HandlerC1234290i7E(InterfaceC1234300i7F interfaceC1234300i7F) {
        this.r = new WeakReference<>(interfaceC1234300i7F);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            InterfaceC1234300i7F interfaceC1234300i7F = this.r.get();
            if (interfaceC1234300i7F != null && message != null) {
                interfaceC1234300i7F.handleMsg(message);
            }
        } finally {
            StackCarrier.restore();
        }
    }

    public HandlerC1234290i7E(Looper looper, InterfaceC1234300i7F interfaceC1234300i7F) {
        super(looper);
        this.r = new WeakReference<>(interfaceC1234300i7F);
    }
}
