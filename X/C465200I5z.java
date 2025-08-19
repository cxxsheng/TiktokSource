package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.SoftReference;
import java.util.concurrent.ExecutorService;

/* renamed from: X.0I5z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465200I5z {
    public static volatile C465200I5z LIZJ;
    public final ExecutorService LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    public final C0I60 LIZIZ;

    public C465200I5z() {
        TransmitHandler transmitHandler = new TransmitHandler(this) { // from class: X.0I60
            public final SoftReference<C465200I5z> r;

            {
                this.r = new SoftReference<>(this);
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    if (this.r.get() != null) {
                        AbstractRunnableC465190I5y abstractRunnableC465190I5y = (AbstractRunnableC465190I5y) message.obj;
                        C0I64 c0i64 = (C0I64) abstractRunnableC465190I5y.e.get();
                        if (c0i64 != null) {
                            int i = message.what;
                            if (i != 0) {
                                if (i == 1) {
                                    c0i64.onFail(abstractRunnableC465190I5y.h);
                                }
                            } else {
                                c0i64.onSuccess(abstractRunnableC465190I5y.g);
                            }
                        }
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "TaskExecutor_<init>_mExecutorHandler");
        this.LIZIZ = (C0I60) transmitHandler;
    }

    public static C465200I5z LIZ() {
        if (LIZJ == null) {
            synchronized (C465200I5z.class) {
                if (LIZJ == null) {
                    LIZJ = new C465200I5z();
                }
            }
        }
        return LIZJ;
    }

    public final <T> void LIZIZ(AbstractRunnableC465190I5y<T> abstractRunnableC465190I5y) {
        if (abstractRunnableC465190I5y.e.get() != null) {
            abstractRunnableC465190I5y.d = new C0I62(this, abstractRunnableC465190I5y);
            this.LIZ.submit(abstractRunnableC465190I5y);
        }
    }
}
