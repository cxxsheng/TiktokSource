package X;

import android.os.Message;
import android.os.SystemClock;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;

/* renamed from: X.0c3j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001480c3j implements WeakHandler.IHandler {
    public long a;
    public boolean b;
    public final WeakHandler c;
    public final InterfaceC1001500c3l d;

    public final synchronized void LIZ() {
        this.b = true;
        QmiHandler.removeMessages2(this.c, 1);
    }

    public C1001480c3j(C1001510c3m c1001510c3m) {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "CountDownTimer_<init>_mHandler");
        this.c = weakHandler;
        this.d = c1001510c3m;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        long j;
        synchronized (this) {
            if (!this.b) {
                long jElapsedRealtime = this.a - SystemClock.elapsedRealtime();
                long j2 = 0;
                if (jElapsedRealtime <= 0) {
                    InterfaceC1001500c3l interfaceC1001500c3l = this.d;
                    if (interfaceC1001500c3l != null) {
                        interfaceC1001500c3l.onFinish();
                    }
                } else {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    InterfaceC1001500c3l interfaceC1001500c3l2 = this.d;
                    if (interfaceC1001500c3l2 != null) {
                        interfaceC1001500c3l2.LIZ();
                    }
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                    if (jElapsedRealtime < 1000) {
                        j = jElapsedRealtime - jElapsedRealtime3;
                        if (j < 0) {
                        }
                        WeakHandler weakHandler = this.c;
                        weakHandler.sendMessageDelayed(weakHandler.obtainMessage(1), j2);
                    } else {
                        j = 1000 - jElapsedRealtime3;
                        while (j < 0) {
                            j += 1000;
                        }
                    }
                    j2 = j;
                    WeakHandler weakHandler2 = this.c;
                    weakHandler2.sendMessageDelayed(weakHandler2.obtainMessage(1), j2);
                }
            }
        }
    }
}
