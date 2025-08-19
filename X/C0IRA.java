package X;

import android.os.Looper;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* renamed from: X.0IRA, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IRA extends TransmitHandler {
    public final WeakReference<C0IRB> r;

    public C0IRA(C0IRB c0irb) {
        this.r = new WeakReference<>(c0irb);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            C0IRB c0irb = this.r.get();
            if (c0irb != null && message != null) {
                c0irb.handleMsg(message);
            }
        } finally {
            StackCarrier.restore();
        }
    }

    public C0IRA(Looper looper, C0IRB c0irb) {
        super(looper);
        this.r = new WeakReference<>(c0irb);
    }
}
