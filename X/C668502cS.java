package X;

import android.os.Handler;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.02cS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C668502cS implements Handler.Callback {
    public final Handler.Callback a;
    public final List<Handler.Callback> b = new ArrayList();

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            boolean zHandleMessage = false;
            if (message == null) {
                Handler.Callback callback = this.a;
                if (callback != null) {
                    zHandleMessage = callback.handleMessage(message);
                }
            } else {
                Iterator it = ((ArrayList) this.b).iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((Handler.Callback) it.next()).handleMessage(message)) {
                            zHandleMessage = true;
                            break;
                        }
                    } else {
                        Handler.Callback callback2 = this.a;
                        if (callback2 != null) {
                            zHandleMessage = callback2.handleMessage(message);
                        }
                    }
                }
            }
            return zHandleMessage;
        } finally {
            StackCarrier.restore();
        }
    }

    public C668502cS(Handler handler, Handler.Callback callback) {
        this.a = callback;
    }
}
