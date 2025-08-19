package X;

import android.os.Handler;
import android.os.Message;
import android.text.format.Time;
import android.util.Log;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/* renamed from: X.0IFS, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IFS extends C0IFV implements Handler.Callback {
    public C0IFX d;
    public FileWriter e;
    public File f;
    public final char[] g;
    public volatile C0IFU h;
    public volatile C0IFU i;
    public volatile C0IFU j;
    public volatile C0IFU k;
    public volatile boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final PthreadHandlerThreadV2 f1603m;
    public final TransmitHandler n;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LIZJ(message);
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0161  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Writer LIZLLL() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0IFS.LIZLLL():java.io.Writer");
    }

    public C0IFS(C0IFX c0ifx) {
        int i = C460320Hud.LIZ;
        this.d = c0ifx;
        this.h = new C0IFU();
        this.i = new C0IFU();
        this.j = this.h;
        this.k = this.i;
        this.g = new char[c0ifx.LIZIZ];
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(c0ifx.LIZ, c0ifx.LIZJ);
        this.f1603m = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        if (ThreadMethodProxy.isAlive(pthreadHandlerThreadV2) && pthreadHandlerThreadV2.getLooper() != null) {
            TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper(), this);
            QmiHandler.setName2(transmitHandler, "a_<init>_k");
            this.n = transmitHandler;
        }
    }

    public final void LIZJ(Message message) {
        if (message.what == 1024 && ThreadMethodProxy.currentThread() == this.f1603m && !this.l) {
            this.l = true;
            synchronized (this) {
                if (this.j == this.h) {
                    this.j = this.i;
                    this.k = this.h;
                } else {
                    this.j = this.h;
                    this.k = this.i;
                }
            }
            try {
                try {
                    this.k.LIZ(LIZLLL(), this.g);
                } catch (IOException e) {
                    C0IFT.LIZLLL("FileTracer", "flushBuffer exception", e);
                }
                C0IFU c0ifu = this.k;
                c0ifu.a.clear();
                c0ifu.b.set(0);
                this.l = false;
            } catch (Throwable th) {
                C0IFU c0ifu2 = this.k;
                c0ifu2.a.clear();
                c0ifu2.b.set(0);
                throw th;
            }
        }
    }

    @Override // X.C0IFV
    public final void LIZIZ(int i, Thread thread, long j, String str, String str2, Throwable th) {
        String str3;
        this.c.getClass();
        long j2 = j % 1000;
        Time time = new Time();
        time.set(j);
        StringBuilder sb = new StringBuilder();
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 8) {
                        if (i != 16) {
                            if (i != 32) {
                                str3 = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
                            } else {
                                str3 = "A";
                            }
                        } else {
                            str3 = "E";
                        }
                    } else {
                        str3 = "W";
                    }
                } else {
                    str3 = "I";
                }
            } else {
                str3 = "D";
            }
        } else {
            str3 = "V";
        }
        sb.append(str3);
        sb.append('/');
        sb.append(time.format("%Y-%m-%d %H:%M:%S"));
        sb.append('.');
        if (j2 < 10) {
            sb.append("00");
        } else if (j2 < 100) {
            sb.append('0');
        }
        sb.append(j2);
        sb.append(" [");
        if (thread == null) {
            sb.append("N/A");
        } else {
            sb.append(thread.getName());
        }
        sb.append("][");
        sb.append(str);
        sb.append("] ");
        sb.append(str2);
        sb.append('\n');
        if (th != null) {
            sb.append("* Exception : \n");
            sb.append(Log.getStackTraceString(th));
            sb.append('\n');
        }
        String string = sb.toString();
        C0IFU c0ifu = this.j;
        c0ifu.getClass();
        int length = string.length();
        c0ifu.a.add(string);
        c0ifu.b.addAndGet(length);
        if (this.j.b.get() >= this.d.LIZIZ) {
            if (QmiHandler.hasMessages2(this.n, 1024)) {
                QmiHandler.removeMessages2(this.n, 1024);
            }
            this.n.sendEmptyMessage(1024);
        }
    }
}
