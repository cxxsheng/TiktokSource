package X;

import android.os.Looper;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* renamed from: X.0IPk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class HandlerC470250IPk extends TransmitHandler {
    public final WeakReference<InterfaceC470260IPl> r;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            InterfaceC470260IPl interfaceC470260IPl = this.r.get();
            if (interfaceC470260IPl != null && message != null) {
                interfaceC470260IPl.handleMsg(message);
            }
        } finally {
            StackCarrier.restore();
        }
    }

    public HandlerC470250IPk(Looper looper, InterfaceC470260IPl interfaceC470260IPl) {
        super(looper);
        this.r = new WeakReference<>(interfaceC470260IPl);
    }
}
