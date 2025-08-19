package X;

import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* renamed from: X.0IOE, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IOE extends TransmitHandler {
    public final WeakReference<C0IOF> r;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0IOE(C0IOF c0iof) {
        Looper looperMyLooper;
        if (Looper.myLooper() == null) {
            looperMyLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        } else {
            looperMyLooper = Looper.myLooper();
        }
        super(looperMyLooper);
        this.r = new WeakReference<>(c0iof);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            C0IOF c0iof = this.r.get();
            if (c0iof != null && message != null) {
                c0iof.handleMsg(message);
            }
        } finally {
            StackCarrier.restore();
        }
    }
}
