package cn.com.chinatelecom.account.api.c;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes46.dex */
public abstract class e implements Runnable {
    public static Handler c;
    public CallbackRunnable _d_p;
    public boolean a;
    public long b;
    public a d;

    public static class a implements Runnable {
        public CallbackRunnable _d_p;
        public e a;

        public a(e eVar) {
            this.a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar = this.a;
            if (eVar != null) {
                eVar.b();
            }
        }
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "e_<clinit>_c");
        c = transmitHandler;
    }

    public e() {
    }

    public e(long j) {
        this.b = j;
    }

    private void e() {
        a aVar = new a(this);
        this.d = aVar;
        c.postDelayed(aVar, this.b);
    }

    public abstract void a();

    public void a(boolean z) {
        this.a = z;
    }

    public void b() {
    }

    public boolean c() {
        return this.a;
    }

    public void d() {
        try {
            a aVar = this.d;
            if (aVar != null) {
                QmiHandler.removeCallbacks2(c, aVar);
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.b > 0) {
            e();
        }
        a();
    }
}
