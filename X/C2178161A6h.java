package X;

import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.StrictMode;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1A6h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2178161A6h {
    public final C2178221A6n LIZ;
    public final AtomicInteger LIZIZ = new AtomicInteger();
    public final HandlerC2178281A6t LIZJ;
    public long LIZLLL;

    public C2178161A6h(C2178221A6n c2178221A6n) {
        this.LIZ = c2178221A6n;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("ParseThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        final Looper looper = pthreadHandlerThreadV2.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.1A6t
            public final void LJI() {
                long j;
                C2178291A6u c2178291A6u;
                C2178301A6v c2178301A6vLIZ = C2178301A6v.LIZ();
                int iMyUid = Process.myUid();
                c2178301A6vLIZ.getClass();
                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                try {
                    FileInputStream fileInputStream = new FileInputStream("/proc/net/xt_qtaguid/stats");
                    C2178311A6w c2178311A6w = C2178301A6v.LIZJ;
                    c2178311A6w.LIZIZ = fileInputStream;
                    c2178311A6w.LIZLLL = 0;
                    c2178311A6w.LIZJ = 0;
                    byte[] bArr = C2178301A6v.LIZ.get();
                    try {
                        c2178311A6w.LIZIZ();
                        long jLIZIZ = 0;
                        while (true) {
                            int iLIZ = C2178301A6v.LIZJ.LIZ(bArr);
                            if (iLIZ != -1) {
                                try {
                                    c2178291A6u = C2178301A6v.LIZLLL;
                                    c2178291A6u.LIZ = bArr;
                                    c2178291A6u.LIZIZ = 0;
                                    c2178291A6u.LIZJ = iLIZ;
                                    c2178291A6u.LJ = false;
                                    c2178291A6u.LIZLLL();
                                    c2178291A6u.LIZLLL = ' ';
                                    c2178291A6u.LJ = true;
                                    c2178291A6u.LIZLLL();
                                } catch (NumberFormatException | NoSuchElementException unused) {
                                }
                                if (c2178291A6u.LJ) {
                                    c2178291A6u.LIZ();
                                    if (c2178291A6u.LIZJ()) {
                                        continue;
                                    } else {
                                        c2178291A6u.LIZLLL();
                                        if (c2178291A6u.LJ) {
                                            c2178291A6u.LIZ();
                                            if (c2178291A6u.LIZIZ() == iMyUid) {
                                                c2178291A6u.LIZLLL();
                                                if (c2178291A6u.LJ) {
                                                    c2178291A6u.LIZ();
                                                    jLIZIZ += c2178291A6u.LIZIZ();
                                                } else {
                                                    throw new IllegalStateException("Must call useDelimiter first");
                                                }
                                            } else {
                                                continue;
                                            }
                                        } else {
                                            throw new IllegalStateException("Must call useDelimiter first");
                                        }
                                    }
                                } else {
                                    throw new IllegalStateException("Must call useDelimiter first");
                                }
                            } else {
                                fileInputStream.close();
                                long j2 = C2178301A6v.LIZIZ;
                                if (j2 == -1) {
                                    C2178301A6v.LIZIZ = jLIZIZ;
                                } else {
                                    j = jLIZIZ - j2;
                                    C2178301A6v.LIZIZ = jLIZIZ;
                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        fileInputStream.close();
                        throw th;
                    }
                } catch (IOException unused2) {
                } catch (Throwable th2) {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    throw th2;
                }
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                j = -1;
                synchronized (this) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (j != -1) {
                        C2178161A6h c2178161A6h = this.r;
                        c2178161A6h.LIZ.LIZ(j, jElapsedRealtime - c2178161A6h.LIZLLL);
                    }
                    this.r.LIZLLL = jElapsedRealtime;
                }
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    int i = message.what;
                    if (i != 1) {
                        if (i == 2) {
                            LJI();
                            QmiHandler.removeMessages2(this, 1);
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Unknown what=");
                            sb.append(message.what);
                            throw new IllegalArgumentException(StringBuilderCache.release(sb));
                        }
                    } else {
                        LJI();
                        sendEmptyMessageDelayed(1, 1000L);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "DeviceBandwidthSampler_<init>_mHandler");
        this.LIZJ = (HandlerC2178281A6t) transmitHandler;
    }
}
