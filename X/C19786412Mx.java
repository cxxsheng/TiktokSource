package X;

import android.os.Looper;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.12Mx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19786412Mx<I, D> {
    public final long LIZ;
    public final C12LM<D> LIZIZ;
    public final C12N0<I, D> LIZJ;
    public D LIZLLL;
    public final AtomicBoolean LJ = new AtomicBoolean(false);
    public final PthreadHandlerThreadV2 LJFF;
    public HandlerC19786512My LJI;

    public final void LIZ(I i) {
        HandlerC19786512My handlerC19786512My;
        if (this.LJI == null) {
            synchronized (this) {
                if (this.LJI == null) {
                    final Looper looper = this.LJFF.getLooper();
                    TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.12My
                        @Override // android.os.Handler
                        public final void handleMessage(Message message) {
                            try {
                                StackCarrier.replay(message);
                                LJI(message);
                            } finally {
                                StackCarrier.restore();
                            }
                        }

                        /* JADX WARN: Type inference failed for: r0v2, types: [D, java.lang.Object] */
                        public final void LJI(Message message) {
                            C19786412Mx c19786412Mx;
                            HandlerC19786512My handlerC19786512My2;
                            if (message != null && message.what == 1) {
                                C19786412Mx c19786412Mx2 = this.r;
                                D d = c19786412Mx2.LIZLLL;
                                C12LM<D> c12lm = c19786412Mx2.LIZIZ;
                                if (c12lm != 0 && d != 0) {
                                    if (c12lm.accept(d)) {
                                        C19786412Mx c19786412Mx3 = this.r;
                                        c19786412Mx3.LIZLLL = null;
                                        c19786412Mx3.LJ.compareAndSet(true, false);
                                        return;
                                    } else {
                                        C19786412Mx c19786412Mx4 = this.r;
                                        c19786412Mx4.LJI.sendEmptyMessageDelayed(1, c19786412Mx4.LIZ);
                                        return;
                                    }
                                }
                                return;
                            }
                            if (message.what != 2) {
                                return;
                            }
                            Object obj = message.obj;
                            C19786412Mx c19786412Mx5 = this.r;
                            c19786412Mx5.LIZLLL = c19786412Mx5.LIZJ.LIZ(obj, c19786412Mx5.LIZLLL);
                            if (!this.r.LJ.compareAndSet(false, true) || (handlerC19786512My2 = (c19786412Mx = this.r).LJI) == null) {
                                return;
                            }
                            handlerC19786512My2.sendEmptyMessageDelayed(1, c19786412Mx.LIZ);
                        }
                    };
                    QmiHandler.setName2(transmitHandler, "NetworkApmBufferHandler_checkHandlerStatus_mHandler");
                    this.LJI = (HandlerC19786512My) transmitHandler;
                }
            }
        }
        if (i != null && (handlerC19786512My = this.LJI) != null) {
            Message messageObtain = Message.obtain(handlerC19786512My);
            messageObtain.what = 2;
            messageObtain.obj = i;
            messageObtain.sendToTarget();
        }
    }

    public C19786412Mx(long j, C12LM<D> c12lm, C12N0<I, D> c12n0) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("BufferHandler");
        this.LJFF = pthreadHandlerThreadV2;
        this.LIZ = j;
        this.LIZIZ = c12lm;
        this.LIZJ = c12n0;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
    }
}
