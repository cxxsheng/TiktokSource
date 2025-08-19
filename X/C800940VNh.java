package X;

import android.os.Message;
import android.os.SystemClock;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;

/* renamed from: X.0VNh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800940VNh implements WeakHandler.IHandler {
    public final long a;
    public long b;
    public long c;
    public final WeakHandler d;
    public final InterfaceC800950VNi e;

    public final synchronized void LIZ() {
        if (this.a <= 0) {
            InterfaceC800950VNi interfaceC800950VNi = this.e;
            if (interfaceC800950VNi != null) {
                interfaceC800950VNi.onFinish();
            }
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.a;
        this.c = jElapsedRealtime + j;
        this.b = j;
        InterfaceC800950VNi interfaceC800950VNi2 = this.e;
        if (interfaceC800950VNi2 != null) {
            interfaceC800950VNi2.onStart();
        }
        WeakHandler weakHandler = this.d;
        weakHandler.sendMessage(weakHandler.obtainMessage(1));
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        long j;
        synchronized (this) {
            long jElapsedRealtime = this.c - SystemClock.elapsedRealtime();
            this.b = jElapsedRealtime;
            long j2 = 0;
            if (jElapsedRealtime > 0) {
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                InterfaceC800950VNi interfaceC800950VNi = this.e;
                if (interfaceC800950VNi != null) {
                    interfaceC800950VNi.onTick(this.b);
                }
                long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                long j3 = this.b;
                if (j3 < 1000) {
                    j = j3 - jElapsedRealtime3;
                    if (j < 0) {
                    }
                    WeakHandler weakHandler = this.d;
                    weakHandler.sendMessageDelayed(weakHandler.obtainMessage(1), j2);
                } else {
                    j = 1000 - jElapsedRealtime3;
                    while (j < 0) {
                        j += 1000;
                    }
                }
                j2 = j;
                WeakHandler weakHandler2 = this.d;
                weakHandler2.sendMessageDelayed(weakHandler2.obtainMessage(1), j2);
            } else {
                InterfaceC800950VNi interfaceC800950VNi2 = this.e;
                if (interfaceC800950VNi2 != null) {
                    interfaceC800950VNi2.onFinish();
                }
            }
        }
    }

    public C800940VNh(long j, C800930VNg c800930VNg) {
        this.a = j;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "CountDownTimer_<init>_mHandler");
        this.d = weakHandler;
        this.e = c800930VNg;
    }
}
