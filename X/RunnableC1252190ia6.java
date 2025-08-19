package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxy;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ia6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1252190ia6 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1196910h8w a;
    public final /* synthetic */ ExecutorService b;

    public RunnableC1252190ia6(C1196910h8w c1196910h8w, ExecutorService executorService) {
        this.a = c1196910h8w;
        this.b = executorService;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.0ia7, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException {
        ThreadPoolExecutor threadPoolExecutor;
        Object obj;
        ReentrantLock reentrantLock;
        Object obj2;
        Collection collection;
        Object obj3;
        Thread attachThread;
        if (this.a.LIZ) {
            return;
        }
        ExecutorService executorService = this.b;
        if ((executorService instanceof ThreadPoolExecutor) && (threadPoolExecutor = (ThreadPoolExecutor) executorService) != null) {
            final boolean zIsShutdown = threadPoolExecutor.isShutdown();
            final int poolSize = threadPoolExecutor.getPoolSize();
            final int activeCount = threadPoolExecutor.getActiveCount();
            final int size = threadPoolExecutor.getQueue().size();
            ?? r6 = new Object(zIsShutdown, poolSize, activeCount, size) { // from class: X.0ia7

                @SerializedName("isShutdown")
                public final boolean LIZ;

                @SerializedName("poolSize")
                public final int LIZIZ;

                @SerializedName("activeCount")
                public final int LIZJ;

                @SerializedName("queueTasks")
                public final int LIZLLL;

                @SerializedName("stacktrace")
                public final List<String> LJ = new ArrayList();

                public final List<String> LIZ() {
                    return this.LJ;
                }

                {
                    this.LIZ = zIsShutdown;
                    this.LIZIZ = poolSize;
                    this.LIZJ = activeCount;
                    this.LIZLLL = size;
                }
            };
            if (C1252210ia8.LIZ == null) {
                C1252210ia8.LIZ = C704002iB.LIZ(threadPoolExecutor, "workers");
            }
            if (C1252210ia8.LIZJ == null) {
                C1252210ia8.LIZJ = C704002iB.LIZ(threadPoolExecutor, "mainLock");
            }
            Field field = C1252210ia8.LIZJ;
            if (field != null) {
                obj = field.get(this.b);
            } else {
                obj = null;
            }
            if ((obj instanceof ReentrantLock) && (reentrantLock = (ReentrantLock) obj) != null) {
                Field field2 = C1252210ia8.LIZ;
                if (field2 != null) {
                    obj2 = field2.get(threadPoolExecutor);
                } else {
                    obj2 = null;
                }
                reentrantLock.lock();
                try {
                    try {
                        if ((obj2 instanceof Collection) && (collection = (Collection) obj2) != null) {
                            for (Object obj4 : collection) {
                                if (obj4 != null) {
                                    if (C1252210ia8.LIZIZ == null) {
                                        C1252210ia8.LIZIZ = C704002iB.LIZ(obj4, "thread");
                                    }
                                    Field field3 = C1252210ia8.LIZIZ;
                                    if (field3 != null) {
                                        obj3 = field3.get(obj4);
                                    } else {
                                        obj3 = null;
                                    }
                                    if (obj3 instanceof IThreadProxy) {
                                        attachThread = ((IThreadProxy) obj3).getAttachThread();
                                    } else if (obj3 instanceof Thread) {
                                        attachThread = (Thread) obj3;
                                    }
                                    if (attachThread != null && ThreadMethodProxy.isAlive(attachThread)) {
                                        StringBuilder sb = new StringBuilder();
                                        StackTraceElement[] stackTrace = attachThread.getStackTrace();
                                        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                                        for (StackTraceElement stackTraceElement : stackTrace) {
                                            sb.append(stackTraceElement);
                                            sb.append("\n");
                                        }
                                        if (sb.length() > 0) {
                                            List<String> listLIZ = r6.LIZ();
                                            String string = sb.toString();
                                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                            listLIZ.add(string);
                                        }
                                    }
                                }
                            }
                        }
                        Function1<? super C1252200ia7, Unit> function1 = this.a.LIZJ;
                        if (function1 != null) {
                            function1.invoke(r6);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.ba.SearchThreadPoolMonitor$watch$runnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } finally {
                    reentrantLock.unlock();
                }
            }
        }
    }
}
