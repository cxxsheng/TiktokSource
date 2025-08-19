package X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.19kc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21669919kc {
    public static volatile C21669919kc LJIIJJI;
    public boolean LIZ;
    public volatile boolean LIZIZ;
    public C21661019jB LJ;
    public HandlerC21670119ke LJFF;
    public final C21660819j9 LJI;
    public boolean LIZJ = true;
    public long LIZLLL = System.currentTimeMillis();
    public final List<C21661019jB> LJII = new ArrayList();
    public boolean LJIIIIZZ = false;
    public final RunnableC21671219kp LJIIIZ = new RunnableC21671219kp(this);
    public final RunnableC21670519ki LJIIJ = new RunnableC21670519ki(this);

    public final Handler LIZ() {
        if (this.LJFF == null) {
            synchronized (this) {
                if (this.LJFF == null) {
                    final Looper looper = C0H2B.LJI().getLooper();
                    TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.19ke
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
                            boolean zEquals;
                            super.handleMessage(message);
                            boolean z = true;
                            if (message.what == 1) {
                                C21661019jB c21661019jB = this.r.LJ;
                                if (c21661019jB != null) {
                                    Object obj = message.obj;
                                    if (obj instanceof String) {
                                        String str = (String) obj;
                                        String str2 = c21661019jB.LIZIZ;
                                        if (str == null) {
                                            if (str2 == null) {
                                                zEquals = true;
                                            } else {
                                                zEquals = false;
                                            }
                                        } else {
                                            zEquals = str.equals(str2);
                                        }
                                        C21669919kc c21669919kc = this.r;
                                        if (!c21669919kc.LIZJ || !c21669919kc.LIZIZ) {
                                            z = false;
                                        }
                                        if (zEquals && z) {
                                            this.r.LJ.LJI = System.currentTimeMillis();
                                            C21669919kc c21669919kc2 = this.r;
                                            c21669919kc2.LJI.LIZLLL(c21669919kc2.LJ);
                                            this.r.LIZJ(str);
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
                    this.LJFF = (HandlerC21670119ke) transmitHandler;
                }
            }
        }
        return this.LJFF;
    }

    public static C21669919kc LIZIZ(Context context) {
        if (LJIIJJI == null) {
            synchronized (C21669919kc.class) {
                if (LJIIJJI == null) {
                    LJIIJJI = new C21669919kc(context.getApplicationContext());
                }
            }
        }
        return LJIIJJI;
    }

    public final void LIZJ(String str) {
        Handler handlerLIZ = LIZ();
        QmiHandler.removeMessages2(handlerLIZ, 1);
        handlerLIZ.sendMessageDelayed(Message.obtain(handlerLIZ, 1, str), 5000L);
    }

    public C21669919kc(Context context) {
        context.getApplicationContext();
        this.LJI = new C21660819j9(context);
    }
}
