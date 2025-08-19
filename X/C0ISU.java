package X;

import android.os.Looper;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* renamed from: X.0ISU, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0ISU extends TransmitHandler {
    public final WeakReference<C0ISV> r;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            C0ISV c0isv = this.r.get();
            if (c0isv != null && message != null) {
                c0isv.handleMsg(message);
            }
        } finally {
            StackCarrier.restore();
        }
    }

    public C0ISU(Looper looper, C0ISV c0isv) {
        super(looper);
        this.r = new WeakReference<>(c0isv);
    }
}
