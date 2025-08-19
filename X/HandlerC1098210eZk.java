package X;

import android.os.Looper;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* renamed from: X.0eZk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class HandlerC1098210eZk extends TransmitHandler {
    public WeakReference<InterfaceC1098220eZl> r;

    public HandlerC1098210eZk(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        InterfaceC1098220eZl interfaceC1098220eZl;
        try {
            StackCarrier.replay(message);
            WeakReference<InterfaceC1098220eZl> weakReference = this.r;
            if (weakReference != null && (interfaceC1098220eZl = weakReference.get()) != null && message != null) {
                interfaceC1098220eZl.a();
            }
        } finally {
            StackCarrier.restore();
        }
    }
}
