package X;

import android.os.Looper;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* renamed from: X.0HmW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class HandlerC455290HmW extends TransmitHandler {
    public final WeakReference<InterfaceC455300HmX> r;

    public HandlerC455290HmW(InterfaceC455300HmX interfaceC455300HmX) {
        this.r = new WeakReference<>(interfaceC455300HmX);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            InterfaceC455300HmX interfaceC455300HmX = this.r.get();
            if (interfaceC455300HmX != null && message != null) {
                interfaceC455300HmX.handleMsg(message);
            }
        } finally {
            StackCarrier.restore();
        }
    }

    public HandlerC455290HmW(Looper looper, InterfaceC455300HmX interfaceC455300HmX) {
        super(looper);
        this.r = new WeakReference<>(interfaceC455300HmX);
    }
}
