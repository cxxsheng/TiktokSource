package X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.19kI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21667919kI implements Handler.Callback {
    public final C21664919jo a;
    public final TransmitHandler b;
    public boolean c = true;
    public int d;
    public boolean e;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LIZ(message);
            StackCarrier.restore();
            return false;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public final void LIZ(Message message) {
        if (message.what == 9999) {
            this.e = true;
            this.a.LJJLIL.LJ("App enter to background...", new Object[0]);
            if (this.a.getInitConfig() != null) {
                this.a.getInitConfig().getClass();
            }
            if (this.a.getInitConfig() != null) {
                this.a.getInitConfig().getClass();
            }
            this.a.LJJJJL.LIZIZ();
        }
    }

    public C21667919kI(C21664919jo c21664919jo, Looper looper) {
        this.a = c21664919jo;
        TransmitHandler transmitHandler = new TransmitHandler(looper, this);
        QmiHandler.setName2(transmitHandler, "NavigatorHelper_<init>_handler");
        this.b = transmitHandler;
    }
}
