package X;

import android.os.Message;
import android.os.SystemClock;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tJO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1664670tJO implements WeakHandler.IHandler {
    public static final /* synthetic */ int j = 0;
    public final long a;
    public final WeakHandler b;
    public long c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public InterfaceC1664700tJR i;

    public final synchronized boolean LIZIZ() {
        return this.f;
    }

    public final synchronized boolean LIZJ() {
        return this.h;
    }

    public final synchronized boolean LIZLLL() {
        return this.g;
    }

    public final synchronized void LIZ() {
        this.e = true;
        this.g = false;
        this.h = false;
        QmiHandler.removeMessages2(this.b, 1);
    }

    public final synchronized void LJ() {
        if (!this.g) {
            return;
        }
        this.h = true;
        QmiHandler.removeMessages2(this.b, 1);
        this.d = this.c - SystemClock.elapsedRealtime();
    }

    public final synchronized void LJFF() {
        if (!this.h) {
            return;
        }
        this.h = false;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.d;
        this.c = jElapsedRealtime + j2;
        long j3 = 100 - ((this.a - j2) % 100);
        WeakHandler weakHandler = this.b;
        weakHandler.sendMessageDelayed(weakHandler.obtainMessage(1), j3);
    }

    public final synchronized void LJII() {
        this.h = false;
        this.e = false;
        this.f = false;
        this.g = true;
        if (this.a <= 0) {
            this.f = true;
            this.g = false;
            InterfaceC1664700tJR interfaceC1664700tJR = this.i;
            if (interfaceC1664700tJR != null) {
                interfaceC1664700tJR.onFinish();
            }
            return;
        }
        InterfaceC1664700tJR interfaceC1664700tJR2 = this.i;
        if (interfaceC1664700tJR2 != null) {
            interfaceC1664700tJR2.onStart();
        }
        this.c = SystemClock.elapsedRealtime() + this.a;
        WeakHandler weakHandler = this.b;
        weakHandler.sendMessage(weakHandler.obtainMessage(1));
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        long j2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        synchronized (this) {
            if (!this.e && !this.h) {
                long jElapsedRealtime = this.c - SystemClock.elapsedRealtime();
                long j3 = 0;
                if (jElapsedRealtime <= 0) {
                    if (this.f && !this.g) {
                        return;
                    }
                    this.f = true;
                    this.g = false;
                    InterfaceC1664700tJR interfaceC1664700tJR = this.i;
                    if (interfaceC1664700tJR != null) {
                        interfaceC1664700tJR.onFinish();
                    }
                } else {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    InterfaceC1664700tJR interfaceC1664700tJR2 = this.i;
                    if (interfaceC1664700tJR2 != null) {
                        interfaceC1664700tJR2.LIZ();
                    }
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                    if (jElapsedRealtime < 100) {
                        j2 = jElapsedRealtime - jElapsedRealtime3;
                        if (j2 < 0) {
                        }
                        WeakHandler weakHandler = this.b;
                        weakHandler.sendMessageDelayed(weakHandler.obtainMessage(1), j3);
                    } else {
                        j2 = 100 - jElapsedRealtime3;
                        while (j2 < 0) {
                            j2 += 100;
                        }
                    }
                    j3 = j2;
                    WeakHandler weakHandler2 = this.b;
                    weakHandler2.sendMessageDelayed(weakHandler2.obtainMessage(1), j3);
                }
            }
        }
    }

    public final void LJI(InterfaceC1664700tJR interfaceC1664700tJR, boolean z) {
        this.i = interfaceC1664700tJR;
        if (z && this.f && interfaceC1664700tJR != null) {
            interfaceC1664700tJR.onFinish();
        }
    }

    public C1664670tJO(long j2, InterfaceC1664700tJR interfaceC1664700tJR) {
        this.a = j2;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "CountDownTimer_<init>");
        this.b = weakHandler;
        LJI(interfaceC1664700tJR, false);
    }
}
