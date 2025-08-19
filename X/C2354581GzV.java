package X;

import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.lang.ref.WeakReference;

/* renamed from: X.1GzV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2354581GzV implements C0ISX {
    public static final C2354651Gzc LJFF = new InterfaceC2335641GNz() { // from class: X.1Gzc
        @Override // X.InterfaceC2335641GNz
        public final void onProgress(long j) {
        }
    };
    public InterfaceC2354601GzX<C658060Pkn<C658060Pkn>> LIZ;
    public InterfaceC2335641GNz LIZIZ = LJFF;
    public long LIZJ = 500;
    public C0ISW LIZLLL;
    public PthreadHandlerThreadV2 LJ;

    public final void LIZLLL() {
        if (this.LIZ != null && this.LIZIZ != LJFF) {
            LIZ();
        }
    }

    public final void LIZ() {
        synchronized (C2354581GzV.class) {
            C0ISW c0isw = this.LIZLLL;
            if (c0isw != null) {
                QmiHandler.removeCallbacksAndMessages2(c0isw, null);
                this.LIZLLL = null;
            }
        }
    }

    public final void LIZJ() {
        if (this.LIZ != null && this.LIZIZ != LJFF) {
            LIZ();
            if (this.LJ == null) {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("progress - thread");
                this.LJ = pthreadHandlerThreadV2;
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
            }
            synchronized (C2354581GzV.class) {
                final Looper looper = this.LJ.getLooper();
                TransmitHandler transmitHandler = new TransmitHandler(this, looper) { // from class: X.0ISW
                    public final WeakReference<C0ISX> r;

                    @Override // android.os.Handler
                    public final void handleMessage(Message message) {
                        try {
                            StackCarrier.replay(message);
                            C0ISX c0isx = this.r.get();
                            if (c0isx != null && message != null) {
                                c0isx.handleMsg(message);
                            }
                        } finally {
                            StackCarrier.restore();
                        }
                    }

                    {
                        this.r = new WeakReference<>(this);
                    }
                };
                QmiHandler.setName2(transmitHandler, "PlayerProgressHelper_start_mHandler");
                this.LIZLLL = (C0ISW) transmitHandler;
            }
            LIZIZ(this.LIZJ - (this.LIZ.getCurrentPosition() % this.LIZJ));
        }
    }

    public final void LIZIZ(long j) {
        synchronized (C2354581GzV.class) {
            if (this.LIZLLL != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 0;
                sendMessageDelayed(messageObtain, j);
            }
        }
    }

    @Override // X.C0ISX
    public final void handleMsg(Message message) {
        if (message.what == 0) {
            if (this.LIZ != null && this.LIZIZ != null) {
                try {
                    this.LIZIZ.onProgress(r1.getCurrentPosition());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.alp.ut.PlayerProgressHelper", "hms", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            LIZIZ(this.LIZJ);
        }
    }
}
