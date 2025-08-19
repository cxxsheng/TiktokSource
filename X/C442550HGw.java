package X;

import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0HGw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442550HGw {
    public static final Map<String, Executor> LIZ = new ConcurrentHashMap(4);
    public static final Map<String, ExecutorService> LIZIZ = new ConcurrentHashMap(4);
    public static final Map<String, Looper> LIZJ = new ConcurrentHashMap(4);
    public static final Map<String, Handler> LIZLLL = new ConcurrentHashMap(4);
    public static final C442490HGq LJ = new AbstractC442510HGs<Executor>() { // from class: X.0HGq
        @Override // X.AbstractC442510HGs
        public final Executor LIZ(Object[] objArr) {
            return new TransmitThreadPoolExecutor(0, UserPublishActiveness.INVALID_VALUE, 10L, TimeUnit.SECONDS, new SynchronousQueue());
        }
    };
    public static final C442500HGr LJFF = new AbstractC442510HGs<ExecutorService>() { // from class: X.0HGr
        @Override // X.AbstractC442510HGs
        public final ExecutorService LIZ(Object[] objArr) {
            return new TransmitThreadPoolExecutor(0, UserPublishActiveness.INVALID_VALUE, 5L, TimeUnit.SECONDS, new SynchronousQueue());
        }
    };
    public static final C442540HGv LJI = new AbstractC442510HGs<Looper>() { // from class: X.0HGv
        @Override // X.AbstractC442510HGs
        public final Looper LIZ(Object[] objArr) {
            try {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("bd_install");
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                return pthreadHandlerThreadV2.getLooper();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdinstall.ExecutorUtil$3", "c", "java/lang/Exception", ProfileManager.VERSION);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            }
        }
    };
    public static final C442560HGx LJII = new AbstractC442510HGs<Handler>() { // from class: X.0HGx
        @Override // X.AbstractC442510HGs
        public final Handler LIZ(Object[] objArr) {
            TransmitHandler transmitHandler = new TransmitHandler(C442550HGw.LJI.LIZIZ(new Object[0]));
            QmiHandler.setName2(transmitHandler, "ExecutorUtil$4_create");
            return transmitHandler;
        }
    };

    public static String LIZ(Map map) {
        Set setKeySet;
        if (map == null || map.size() == 0 || (setKeySet = map.keySet()) == null || setKeySet.size() <= 0) {
            return null;
        }
        return (String) setKeySet.iterator().next();
    }

    public static Handler LIZIZ(String str) {
        if (str == null) {
            return LJII.LIZIZ(new Object[0]);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZLLL;
        Handler handler = (Handler) concurrentHashMap.get(str);
        if (handler == null) {
            Looper looperLIZLLL = LIZLLL(str);
            if (looperLIZLLL != null) {
                TransmitHandler transmitHandler = new TransmitHandler(looperLIZLLL);
                QmiHandler.setName2(transmitHandler, "ExecutorUtil_getHandler_handler");
                concurrentHashMap.put(str, transmitHandler);
                return transmitHandler;
            }
            C0I9Q.LIZIZ("getLooper return null");
            return handler;
        }
        return handler;
    }

    public static ExecutorService LIZJ(String str) {
        if (str == null) {
            return LJFF.LIZIZ(new Object[0]);
        }
        ExecutorService executorService = (ExecutorService) ((ConcurrentHashMap) LIZIZ).get(str);
        if (executorService != null) {
            return executorService;
        }
        return LJFF.LIZIZ(new Object[0]);
    }

    public static Looper LIZLLL(String str) {
        if (str == null) {
            return LJI.LIZIZ(new Object[0]);
        }
        Looper looper = (Looper) ((ConcurrentHashMap) LIZJ).get(str);
        if (looper != null) {
            return looper;
        }
        return LJI.LIZIZ(new Object[0]);
    }

    public static void LJ(Runnable runnable, String str) {
        if (Looper.myLooper() == LIZLLL(str)) {
            runnable.run();
            return;
        }
        Handler handlerLIZIZ = LIZIZ(str);
        if (handlerLIZIZ == null) {
            handlerLIZIZ = LJII.LIZIZ(new Object[0]);
        }
        handlerLIZIZ.post(runnable);
    }

    public static void LJFF(Runnable runnable, String str) {
        Executor executorLIZIZ;
        if (str == null) {
            executorLIZIZ = LJ.LIZIZ(new Object[0]);
        } else {
            executorLIZIZ = (Executor) ((ConcurrentHashMap) LIZ).get(str);
            if (executorLIZIZ == null) {
                executorLIZIZ = LJ.LIZIZ(new Object[0]);
            }
        }
        executorLIZIZ.execute(runnable);
    }
}
