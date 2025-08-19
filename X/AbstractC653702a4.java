package X;

import android.os.Handler;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02a4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC653702a4 implements InterfaceC19526311Kw {
    public static final Object LIZJ = new Object();
    public static final Object LIZLLL = new Object();
    public final Handler LIZ;
    public Message LIZIZ;

    @Override // X.InterfaceC19526311Kw
    public final void LIZ() {
        Message message = this.LIZIZ;
        if (message == null) {
            return;
        }
        this.LIZIZ = null;
        Object obj = message.obj;
        Object obj2 = LIZJ;
        if (Intrinsics.areEqual(obj, obj2) && Intrinsics.areEqual(message.getTarget(), this.LIZ)) {
            Message messageObtain = Message.obtain(message);
            messageObtain.obj = LIZLLL;
            AsyncStackHandler.sendMessageAtFrontOfQueue(this.LIZ, messageObtain);
            QmiHandler.removeMessages2(this.LIZ, message.what, obj2);
        }
    }

    public AbstractC653702a4(Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ = handler;
    }

    @Override // X.InterfaceC19526311Kw
    public final boolean LIZIZ(Message doFrameMessage, long j) {
        Intrinsics.checkNotNullParameter(doFrameMessage, "doFrameMessage");
        if (doFrameMessage.obj != null) {
            return false;
        }
        this.LIZIZ = doFrameMessage;
        doFrameMessage.obj = LIZJ;
        return this.LIZ.sendMessageAtTime(doFrameMessage, j);
    }
}
