package X;

import android.os.Message;
import android.os.SystemClock;
import com.bytedance.qmi.handler.base.QmiHandler;

/* renamed from: X.18tb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21470818tb extends AbstractC21471018td implements C0IRB {
    public final long e;
    public long f;
    public long g;
    public boolean h;
    public boolean i;
    public final C0IRA j;

    @Override // X.AbstractC21471018td
    public final synchronized void LIZJ() {
        if (!this.i) {
            return;
        }
        this.h = true;
        QmiHandler.removeMessages2(this.j, 1);
    }

    @Override // X.AbstractC21471018td
    public final synchronized void LIZLLL() {
        if (!this.i) {
            return;
        }
        this.h = false;
        if (this.e <= 0) {
            this.c = this.a;
            InterfaceC21471318tg interfaceC21471318tg = this.b;
            if (interfaceC21471318tg != null) {
                interfaceC21471318tg.onFinish();
            }
            return;
        }
        this.g = SystemClock.elapsedRealtime() + this.f;
        C0IRA c0ira = this.j;
        c0ira.sendMessage(c0ira.obtainMessage(1));
    }

    @Override // X.AbstractC21471018td
    public final synchronized void LJFF() {
        if (this.i) {
            return;
        }
        this.i = true;
        this.h = false;
        if (this.e <= 0) {
            this.c = this.a;
            InterfaceC21471318tg interfaceC21471318tg = this.b;
            if (interfaceC21471318tg != null) {
                interfaceC21471318tg.onFinish();
            }
            return;
        }
        InterfaceC21471318tg interfaceC21471318tg2 = this.b;
        if (interfaceC21471318tg2 != null) {
            interfaceC21471318tg2.onStart();
        }
        this.g = SystemClock.elapsedRealtime() + this.e;
        C0IRA c0ira = this.j;
        c0ira.sendMessage(c0ira.obtainMessage(1));
    }

    @Override // X.C0IRB
    public final void handleMsg(Message message) {
        long j;
        synchronized (this) {
            if (this.h) {
                return;
            }
            long jElapsedRealtime = this.g - SystemClock.elapsedRealtime();
            this.f = jElapsedRealtime;
            long j2 = 0;
            if (jElapsedRealtime <= 0) {
                this.c = this.a;
                InterfaceC21471318tg interfaceC21471318tg = this.b;
                if (interfaceC21471318tg != null) {
                    interfaceC21471318tg.onFinish();
                }
            } else {
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                this.c = (int) ((this.e - this.f) / 1000);
                InterfaceC21471318tg interfaceC21471318tg2 = this.b;
                if (interfaceC21471318tg2 != null) {
                    interfaceC21471318tg2.LIZ();
                }
                long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                long j3 = this.f;
                if (j3 < 1000) {
                    j = j3 - jElapsedRealtime3;
                    if (j < 0) {
                    }
                    C0IRA c0ira = this.j;
                    c0ira.sendMessageDelayed(c0ira.obtainMessage(1), j2);
                } else {
                    j = 1000 - jElapsedRealtime3;
                    while (j < 0) {
                        j += 1000;
                    }
                }
                j2 = j;
                C0IRA c0ira2 = this.j;
                c0ira2.sendMessageDelayed(c0ira2.obtainMessage(1), j2);
            }
        }
    }

    public C21470818tb(int i, C21470718ta c21470718ta) {
        super(i, c21470718ta);
        long j = i * 1000;
        this.e = j;
        this.f = j;
        C0IRA c0ira = new C0IRA(this);
        QmiHandler.setName2(c0ira, "ClockTimer_<init>_mHandler");
        this.j = c0ira;
    }
}
