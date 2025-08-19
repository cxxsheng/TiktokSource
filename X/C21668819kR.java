package X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* renamed from: X.19kR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21668819kR {
    public static final List<String> LJIIL = Collections.singletonList("TaskPresenter");
    public boolean LIZ;
    public volatile boolean LIZIZ;
    public C21667319kC LJ;
    public HandlerC21669219kV LJFF;
    public final C21666019jz LJI;
    public final C21664919jo LJIIIZ;
    public boolean LIZJ = true;
    public long LIZLLL = System.currentTimeMillis();
    public final List<C21667319kC> LJII = new ArrayList();
    public boolean LJIIIIZZ = false;
    public final RunnableC21669119kU LJIIJ = new RunnableC21669119kU(this);
    public final RunnableC21669319kW LJIIJJI = new RunnableC21669319kW(this);

    public final Handler LIZ() {
        if (this.LJFF == null) {
            synchronized (this) {
                if (this.LJFF == null) {
                    final Looper looper = C0H2A.LJFF().getLooper();
                    TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.19kV
                        @Override // android.os.Handler
                        public final void handleMessage(Message message) {
                            try {
                                StackCarrier.replay(message);
                                LJI(message);
                            } finally {
                                StackCarrier.restore();
                            }
                        }

                        public final void LJI(Message message) {
                            super.handleMessage(message);
                            boolean z = true;
                            if (message.what == 1) {
                                C21667319kC c21667319kC = this.r.LJ;
                                if (c21667319kC != null) {
                                    Object obj = message.obj;
                                    if (obj instanceof String) {
                                        String str = (String) obj;
                                        boolean zEquals = Objects.equals(str, c21667319kC.LIZIZ);
                                        C21668819kR c21668819kR = this.r;
                                        if (!c21668819kR.LIZJ || !c21668819kR.LIZIZ) {
                                            z = false;
                                        }
                                        if (zEquals && z) {
                                            this.r.LJ.LJII = System.currentTimeMillis();
                                            C21668819kR c21668819kR2 = this.r;
                                            c21668819kR2.LJI.LIZLLL(c21668819kR2.LJ);
                                            this.r.LIZIZ(str);
                                            this.r.getClass();
                                            return;
                                        }
                                    }
                                }
                                this.r.LJI.LIZ();
                                this.r.getClass();
                            }
                        }
                    };
                    QmiHandler.setName2(transmitHandler, "TaskPresenter_createHandler");
                    this.LJFF = (HandlerC21669219kV) transmitHandler;
                }
            }
        }
        return this.LJFF;
    }

    public final void LIZIZ(String str) {
        Handler handlerLIZ = LIZ();
        QmiHandler.removeMessages2(handlerLIZ, 1);
        handlerLIZ.sendMessageDelayed(Message.obtain(handlerLIZ, 1, str), 5000L);
    }

    public C21668819kR(C21664919jo c21664919jo, C21664719jm c21664719jm, C21661419jF c21661419jF) {
        this.LJIIIZ = c21664919jo;
        this.LJI = new C21666019jz(c21664919jo, c21664719jm, c21661419jF);
    }
}
