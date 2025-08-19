package X;

import android.os.Looper;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.12Mw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19786312Mw<I, D> {
    public final long LIZ;
    public final C12LG<D> LIZIZ;
    public final InterfaceC19786612Mz<I, D> LIZJ;
    public D LIZLLL;
    public final AtomicBoolean LJ = new AtomicBoolean(false);
    public final PthreadHandlerThreadV2 LJFF;
    public HandlerC19786212Mv LJI;

    public final void LIZ(I i) {
        HandlerC19786212Mv handlerC19786212Mv;
        if (this.LJI == null) {
            synchronized (this) {
                if (this.LJI == null) {
                    final Looper looper = this.LJFF.getLooper();
                    TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.12Mv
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
                            C19786312Mw c19786312Mw;
                            HandlerC19786212Mv handlerC19786212Mv2;
                            if (message != null && message.what == 1) {
                                C19786312Mw c19786312Mw2 = this.r;
                                D d = c19786312Mw2.LIZLLL;
                                C12LG<D> c12lg = c19786312Mw2.LIZIZ;
                                if (c12lg != 0 && d != 0) {
                                    if (c12lg.accept(d)) {
                                        C19786312Mw c19786312Mw3 = this.r;
                                        c19786312Mw3.LIZLLL = null;
                                        c19786312Mw3.LJ.compareAndSet(true, false);
                                        return;
                                    } else {
                                        C19786312Mw c19786312Mw4 = this.r;
                                        c19786312Mw4.LJI.sendEmptyMessageDelayed(1, c19786312Mw4.LIZ);
                                        return;
                                    }
                                }
                                return;
                            }
                            if (message.what != 2) {
                                return;
                            }
                            Object obj = message.obj;
                            C19786312Mw c19786312Mw5 = this.r;
                            c19786312Mw5.LIZLLL = c19786312Mw5.LIZJ.LIZ(obj, c19786312Mw5.LIZLLL);
                            if (!this.r.LJ.compareAndSet(false, true) || (handlerC19786212Mv2 = (c19786312Mw = this.r).LJI) == null) {
                                return;
                            }
                            handlerC19786212Mv2.sendEmptyMessageDelayed(1, c19786312Mw.LIZ);
                        }
                    };
                    QmiHandler.setName2(transmitHandler, "NetworkApmBufferHandler_checkHandlerStatus_mHandler");
                    this.LJI = (HandlerC19786212Mv) transmitHandler;
                }
            }
        }
        if (i != null && (handlerC19786212Mv = this.LJI) != null) {
            Message messageObtain = Message.obtain(handlerC19786212Mv);
            messageObtain.what = 2;
            messageObtain.obj = i;
            messageObtain.sendToTarget();
        }
    }

    public C19786312Mw(long j, C12LG<D> c12lg, InterfaceC19786612Mz<I, D> interfaceC19786612Mz) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("BufferHandler");
        this.LJFF = pthreadHandlerThreadV2;
        this.LIZ = j;
        this.LIZIZ = c12lg;
        this.LIZJ = interfaceC19786612Mz;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
    }
}
