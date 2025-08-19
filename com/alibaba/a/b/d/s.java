package com.alibaba.a.b.d;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public class s {
    public static s a = null;
    public static ThreadPoolExecutor b = null;
    public static int c = 1;
    public static int d = 2;
    public static int e = 10;
    public static int f = 60;
    public static final AtomicInteger i = new AtomicInteger();
    public HandlerThread g;
    public Handler h;

    public static class a implements ThreadFactory {
        public int a;

        public a(int i) {
            this.a = i;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            int andIncrement = s.i.getAndIncrement();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AppMonitor:");
            sb.append(andIncrement);
            TransmitThread transmitThread = new TransmitThread(runnable, StringBuilderCache.release(sb));
            ThreadMethodProxy.setPriority(transmitThread, this.a);
            return transmitThread;
        }
    }

    public s() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("AppMonitor");
        this.g = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(this.g.getLooper()) { // from class: com.alibaba.a.b.d.s.1
            public void com_alibaba_a_b_d_s$1_fork_by_async_handleMessage(Message message) {
                super.handleMessage(message);
                try {
                    Object obj = message.obj;
                    if (obj == null || !(obj instanceof Runnable)) {
                        return;
                    }
                    s.d().submit((Runnable) message.obj);
                } catch (Throwable unused) {
                }
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_alibaba_a_b_d_s$1_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "s_<init>_h");
        this.h = transmitHandler;
    }

    public static synchronized s a() {
        if (a == null) {
            a = new s();
        }
        return a;
    }

    public static ThreadPoolExecutor a(int i2, int i3, int i4, int i5, int i6) {
        return new TransmitThreadPoolExecutor(i3, i4, i5, TimeUnit.SECONDS, i6 > 0 ? new LinkedBlockingQueue(i6) : new LinkedBlockingQueue(), new a(i2), new ThreadPoolExecutor.DiscardOldestPolicy());
    }

    public static synchronized ThreadPoolExecutor d() {
        if (b == null) {
            b = a(c, d, e, f, LivePhotoEditExperiments.DEFAULT);
        }
        return b;
    }

    public final void a(int i2) {
        QmiHandler.removeMessages2(this.h, i2);
    }

    public final void a(int i2, Runnable runnable, long j) {
        try {
            Message messageObtain = Message.obtain(this.h, i2);
            messageObtain.obj = runnable;
            this.h.sendMessageDelayed(messageObtain, j);
        } catch (Exception e2) {
            com.alibaba.a.a.b.b.a(e2);
        }
    }

    public void a(Runnable runnable) {
        try {
            d().submit(runnable);
        } catch (Throwable unused) {
        }
    }

    public final boolean b(int i2) {
        return QmiHandler.hasMessages2(this.h, i2);
    }
}
