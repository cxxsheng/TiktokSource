package X;

import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* renamed from: X.05yE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractHandlerC1567905yE extends TransmitHandler {
    public final WeakReference<Object> r;

    public abstract void LJI(Object obj, Message message);

    public AbstractHandlerC1567905yE(Object obj) {
        this.r = new WeakReference<>(obj);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            super.handleMessage(message);
            Object obj = this.r.get();
            if (obj != null) {
                LJI(obj, message);
            }
        } finally {
            StackCarrier.restore();
        }
    }
}
