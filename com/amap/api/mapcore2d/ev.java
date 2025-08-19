package com.amap.api.mapcore2d;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.net.Proxy;

/* loaded from: classes41.dex */
public class ev extends er {
    public static ev c;
    public fw d;
    public Handler e;

    public static class a extends TransmitHandler {
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_amap_api_mapcore2d_ev$a_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public a() {
        }

        public a(Looper looper) {
            super(looper);
        }

        public void com_amap_api_mapcore2d_ev$a_fork_by_async_handleMessage(Message message) {
            try {
                int i = message.what;
                if (i != 0) {
                    if (i != 1) {
                        return;
                    }
                    ez ezVar = (ez) message.obj;
                    ezVar.b.a(ezVar.a);
                    return;
                }
                ((ez) message.obj).b.a();
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }

        public /* synthetic */ a(Looper looper, AnonymousClass1 anonymousClass1) {
            this(looper);
        }
    }

    /* renamed from: com.amap.api.mapcore2d.ev$1, reason: invalid class name */
    public class AnonymousClass1 extends fx {
        public CallbackRunnable _d_p;
        public final /* synthetic */ ew a;
        public final /* synthetic */ ex b;
        public final /* synthetic */ ev c;

        @Override // com.amap.api.mapcore2d.fx
        public void a() {
            try {
                this.c.a(this.c.b(this.a, false), this.b);
            } catch (cp e) {
                this.c.a(e, this.b);
            }
        }
    }

    public static ev a(boolean z) {
        return a(z, 5);
    }

    public byte[] d(ew ewVar) throws cp {
        try {
            ey eyVarB = b(ewVar, false);
            if (eyVarB != null) {
                return eyVarB.a;
            }
            return null;
        } catch (cp e) {
            throw e;
        }
    }

    public byte[] e(ew ewVar) throws cp {
        try {
            ey eyVarB = b(ewVar, true);
            if (eyVarB != null) {
                return eyVarB.a;
            }
            return null;
        } catch (cp e) {
            throw e;
        }
    }

    @Override // com.amap.api.mapcore2d.er
    public byte[] b(ew ewVar) throws cp {
        try {
            ey eyVarA = a(ewVar, false);
            if (eyVarA != null) {
                return eyVarA.a;
            }
            return null;
        } catch (cp e) {
            throw e;
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            Cdo.e().b(th, "NetManager", "makeSyncPostRequest");
            throw new cp("未知的错误");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ey eyVar, ex exVar) {
        exVar.a(eyVar.b, eyVar.a);
        ez ezVar = new ez();
        ezVar.b = exVar;
        Message messageObtain = Message.obtain();
        messageObtain.obj = ezVar;
        messageObtain.what = 0;
        this.e.sendMessage(messageObtain);
    }

    public ev(boolean z, int i) {
        if (z) {
            try {
                this.d = fw.a(i);
            } catch (Throwable th) {
                Cdo.c(th, "NetManger", "NetManger1");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return;
            }
        }
        if (Looper.myLooper() == null) {
            a aVar = new a(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), null);
            QmiHandler.setName2(aVar, "ev_<init>_e");
            this.e = aVar;
        } else {
            a aVar2 = new a();
            QmiHandler.setName2(aVar2, "ev_<init>_e");
            this.e = aVar2;
        }
    }

    public static synchronized ev a(boolean z, int i) {
        try {
            ev evVar = c;
            if (evVar == null) {
                c = new ev(z, i);
            } else if (z && evVar.d == null) {
                evVar.d = fw.a(i);
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return c;
    }

    public ey b(ew ewVar, boolean z) throws cp {
        try {
            c(ewVar);
            Proxy proxy = ewVar.e;
            if (proxy == null) {
                proxy = null;
            }
            return new eu(ewVar.c, ewVar.d, proxy, z).a(ewVar.h(), ewVar.n(), ewVar.m(), ewVar.f(), ewVar.g(), ewVar.o());
        } catch (cp e) {
            throw e;
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            throw new cp("未知的错误");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(cp cpVar, ex exVar) {
        ez ezVar = new ez();
        ezVar.a = cpVar;
        ezVar.b = exVar;
        Message messageObtain = Message.obtain();
        messageObtain.obj = ezVar;
        messageObtain.what = 1;
        this.e.sendMessage(messageObtain);
    }
}
