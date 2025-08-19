package com.amap.api.mapcore2d;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes41.dex */
public abstract class e {
    public int a;
    public int b;
    public Handler c;
    public int d;
    public boolean e;
    public boolean f = true;
    public Runnable g = new Runnable() { // from class: com.amap.api.mapcore2d.e.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            e.this.h();
            if (!e.this.f()) {
                if (e.this.c != null) {
                    QmiHandler.removeCallbacks2(e.this.c, this);
                }
                e.this.c = null;
                if (e.this.f) {
                    e.this.c();
                    return;
                } else {
                    e.this.b();
                    return;
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            e.this.a();
            e.this.i();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            int i = e.this.b;
            if (jCurrentTimeMillis2 >= i) {
                return;
            }
            try {
                Thread.sleep(i - jCurrentTimeMillis2);
            } catch (InterruptedException e) {
                cm.a(e, "AnimBase", "run");
            }
        }
    };

    private void g() {
        this.e = false;
    }

    public abstract void a();

    public abstract void b();

    public abstract void c();

    public boolean f() {
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        Handler handler = this.c;
        if (handler != null) {
            handler.post(this.g);
        }
    }

    public void e() {
        n.a().b();
        g();
        this.g.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        int i = this.d + this.b;
        this.d = i;
        int i2 = this.a;
        if (i2 != -1 && i > i2) {
            g();
            b(true);
        }
    }

    public void d() {
        if (!f()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "e_d_c");
            this.c = transmitHandler;
            this.e = true;
            this.f = false;
            this.d = 0;
        }
        i();
    }

    public void a(int i) {
        this.a = i;
    }

    public void b(boolean z) {
        this.f = z;
    }

    public void a(boolean z) {
        this.e = z;
    }

    public e(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
