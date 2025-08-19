package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.frameworks.baselib.network.dispatcher.IRequest;
import com.bytedance.frameworks.baselib.network.dispatcher.RequestQueue;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.SsRunnable;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.13wX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20215013wX implements WeakHandler.IHandler {
    public static final AtomicInteger g = new AtomicInteger();
    public static final C20215013wX h = new C20215013wX();
    public final WeakHandler a;
    public ThreadPoolExecutor b;
    public TransmitThreadPoolExecutor c;
    public TransmitThreadPoolExecutor d;
    public TransmitThreadPoolExecutor e;
    public TransmitThreadPoolExecutor f;

    public C20215013wX() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "NetThreadPoolManager_<init>_mHandler");
        this.a = weakHandler;
    }

    public final synchronized ExecutorService LIZLLL() {
        if (this.b == null) {
            ThreadPoolExecutor threadPoolExecutor = RequestQueue.getThreadPoolConfig().LIZ;
            this.b = threadPoolExecutor;
            if (threadPoolExecutor == null) {
                RequestQueue.getThreadPoolConfig().getClass();
                this.b = new TransmitThreadPoolExecutor(0, UserPublishActiveness.INVALID_VALUE, RequestQueue.getThreadPoolConfig().LJFF, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC436350Gx4("NetImmediate"));
            }
        }
        return this.b;
    }

    public final synchronized ExecutorService LIZJ() {
        if (this.c == null) {
            RequestQueue.getThreadPoolConfig().getClass();
            this.c = null;
            TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(RequestQueue.getThreadPoolConfig().LIZIZ, RequestQueue.getThreadPoolConfig().LIZLLL, RequestQueue.getThreadPoolConfig().LJI, TimeUnit.SECONDS, new PriorityBlockingQueue(), new ThreadFactoryC436350Gx4("NetNormal"));
            this.c = transmitThreadPoolExecutor;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, RequestQueue.getThreadPoolConfig().LJIIIIZZ);
        }
        return this.c;
    }

    public final synchronized ExecutorService LJ() {
        if (this.e == null) {
            RequestQueue.getThreadPoolConfig().getClass();
            this.e = null;
            RequestQueue.getThreadPoolConfig().getClass();
            RequestQueue.getThreadPoolConfig().getClass();
            RequestQueue.getThreadPoolConfig().getClass();
            TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, new PriorityBlockingQueue(), new ThreadFactoryC436350Gx4("NetLowest"));
            this.e = transmitThreadPoolExecutor;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
        }
        return this.e;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof Runnable) {
                try {
                    int i = message.what;
                    if (i != 0) {
                        if (i == 1) {
                            LJFF(this.d, (AbstractRunnableC20215113wY) obj);
                            LIZLLL().execute((Runnable) message.obj);
                            return;
                        }
                        return;
                    }
                    LJFF(this.c, (AbstractRunnableC20215113wY) obj);
                    LIZJ().execute((Runnable) message.obj);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.dis7.NetThreadPoolManager", "hms", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }

    public final void LIZ(final AbstractRunnableC20215113wY abstractRunnableC20215113wY) {
        TransmitThreadPoolExecutor transmitThreadPoolExecutor;
        if (abstractRunnableC20215113wY != null && !abstractRunnableC20215113wY.isCanceled()) {
            abstractRunnableC20215113wY.setSequence(g.incrementAndGet());
            if (abstractRunnableC20215113wY.needTryLocal()) {
                synchronized (this) {
                    if (this.f == null) {
                        RequestQueue.getThreadPoolConfig().getClass();
                        this.f = null;
                        this.f = new TransmitThreadPoolExecutor(1, 1, RequestQueue.getThreadPoolConfig().LJFF, TimeUnit.SECONDS, new PriorityBlockingQueue(), new ThreadFactoryC436350Gx4("NetLocal"));
                    }
                    transmitThreadPoolExecutor = this.f;
                }
                transmitThreadPoolExecutor.execute(new AbstractRunnableC20215413wb(abstractRunnableC20215113wY) { // from class: X.13wa
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!abstractRunnableC20215113wY.run4Local()) {
                            if (abstractRunnableC20215113wY.getPriority() == IRequest.Priority.IMMEDIATE) {
                                this.d.LIZLLL().execute(abstractRunnableC20215113wY);
                            } else {
                                this.d.LIZJ().execute(abstractRunnableC20215113wY);
                            }
                        }
                    }

                    @Override // java.lang.Comparable
                    public final int compareTo(AbstractRunnableC20215413wb abstractRunnableC20215413wb) {
                        AbstractRunnableC20215413wb abstractRunnableC20215413wb2 = abstractRunnableC20215413wb;
                        AbstractRunnableC20215113wY abstractRunnableC20215113wY2 = abstractRunnableC20215113wY;
                        if (abstractRunnableC20215113wY2 != null) {
                            return abstractRunnableC20215113wY2.compareTo(abstractRunnableC20215413wb2.a);
                        }
                        return 0;
                    }
                });
                return;
            }
            if (abstractRunnableC20215113wY.getPriority() == IRequest.Priority.IMMEDIATE) {
                LIZLLL().execute(abstractRunnableC20215113wY);
                return;
            }
            if (abstractRunnableC20215113wY.getPriority() == IRequest.Priority.LOWEST) {
                LJ().execute(abstractRunnableC20215113wY);
                return;
            }
            long delayTime = abstractRunnableC20215113wY.getDelayTime();
            if (delayTime > 0) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 0;
                messageObtain.obj = abstractRunnableC20215113wY;
                this.a.sendMessageDelayed(messageObtain, delayTime);
                return;
            }
            LJFF(this.c, abstractRunnableC20215113wY);
            LIZJ().execute(abstractRunnableC20215113wY);
        }
    }

    public final void LIZIZ(AbstractRunnableC20215113wY abstractRunnableC20215113wY) {
        TransmitThreadPoolExecutor transmitThreadPoolExecutor;
        if (abstractRunnableC20215113wY != null && !abstractRunnableC20215113wY.isCanceled()) {
            abstractRunnableC20215113wY.setSequence(g.incrementAndGet());
            if (abstractRunnableC20215113wY.getPriority() == IRequest.Priority.IMMEDIATE) {
                LIZLLL().execute(abstractRunnableC20215113wY);
                return;
            }
            if (abstractRunnableC20215113wY.getPriority() == IRequest.Priority.LOWEST) {
                LJ().execute(abstractRunnableC20215113wY);
                return;
            }
            long delayTime = abstractRunnableC20215113wY.getDelayTime();
            if (delayTime > 0) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = abstractRunnableC20215113wY;
                this.a.sendMessageDelayed(messageObtain, delayTime);
                return;
            }
            LJFF(this.d, abstractRunnableC20215113wY);
            synchronized (this) {
                if (this.d == null) {
                    RequestQueue.getThreadPoolConfig().getClass();
                    this.d = null;
                    TransmitThreadPoolExecutor transmitThreadPoolExecutor2 = new TransmitThreadPoolExecutor(RequestQueue.getThreadPoolConfig().LIZJ, RequestQueue.getThreadPoolConfig().LJ, RequestQueue.getThreadPoolConfig().LJII, TimeUnit.SECONDS, new PriorityBlockingQueue(), new ThreadFactoryC436350Gx4("NetDownload"));
                    this.d = transmitThreadPoolExecutor2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor2, RequestQueue.getThreadPoolConfig().LJIIIIZZ);
                }
                transmitThreadPoolExecutor = this.d;
            }
            transmitThreadPoolExecutor.execute(abstractRunnableC20215113wY);
        }
    }

    public static void LJFF(TransmitThreadPoolExecutor transmitThreadPoolExecutor, AbstractRunnableC20215113wY abstractRunnableC20215113wY) {
        RetrofitMetrics retrofitMetrics;
        if (transmitThreadPoolExecutor != null && (abstractRunnableC20215113wY instanceof C20215213wZ)) {
            int size = transmitThreadPoolExecutor.getQueue().size();
            Runnable runnable = ((C20215213wZ) abstractRunnableC20215113wY).a;
            if ((runnable instanceof SsRunnable) && (retrofitMetrics = ((SsRunnable) runnable).getRetrofitMetrics()) != null) {
                retrofitMetrics.setBlockingQueueSize(size);
            }
        }
    }
}
