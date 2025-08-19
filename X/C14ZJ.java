package X;

import android.os.Handler;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.14ZJ, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14ZJ implements Handler.Callback {
    public final C14ZV a;
    public final Map<Long, C14ZI> b = new ConcurrentHashMap();
    public final C14ZS c;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            StackCarrier.restore();
            return false;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public C14ZJ(C14ZS c14zs, C14ZP c14zp) {
        this.c = c14zs;
        this.a = c14zp;
    }
}
