package X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.FakeHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.HandlerHub;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0qqy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1570170qqy {
    public Handler LIZ;
    public FakeHandlerThread LIZIZ;
    public final String LIZJ;
    public final int LIZLLL = 3;

    public final void LIZ() {
        if (this.LIZ == null || this.LIZIZ.getLooper() == null) {
            FakeHandlerThread fakeHandlerThread = new FakeHandlerThread(this.LIZJ, this.LIZLLL);
            this.LIZIZ = fakeHandlerThread;
            ThreadMethodProxy.start(fakeHandlerThread);
            final Looper looper = this.LIZIZ.getLooper();
            TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0qqz
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        AbstractC1561250qca abstractC1561250qca = (AbstractC1561250qca) message.obj;
                        abstractC1561250qca.LIZ();
                        if (abstractC1561250qca.LIZ > 0) {
                            Message messageObtainMessage = this.r.LIZ.obtainMessage(message.what);
                            messageObtainMessage.obj = abstractC1561250qca;
                            this.r.LIZ.sendMessageDelayed(messageObtainMessage, abstractC1561250qca.LIZ);
                        }
                    } finally {
                        StackCarrier.restore();
                    }
                }
            };
            QmiHandler.setName2(transmitHandler, "HandlerTimerTask_initHandler");
            this.LIZ = HandlerHub.createHandler(transmitHandler);
        }
    }

    public C1570170qqy(String str) {
        this.LIZJ = str;
        LIZ();
    }

    public final void LIZIZ(AbstractC1561250qca abstractC1561250qca, long j, long j2) {
        LIZ();
        int iLIZIZ = abstractC1561250qca.LIZIZ();
        abstractC1561250qca.LIZ = j2;
        Message messageObtainMessage = this.LIZ.obtainMessage(iLIZIZ);
        messageObtainMessage.obj = abstractC1561250qca;
        messageObtainMessage.what = iLIZIZ;
        this.LIZ.sendMessageDelayed(messageObtainMessage, j);
    }
}
