package X;

import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.nita.INitaConfigService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.NitaConfigServiceImpl;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.lang.reflect.Field;
import java.util.concurrent.Executor;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.1F6P, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F6P {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final C2305531F6e LIZIZ;
    public static PthreadHandlerThreadV2 LIZJ;
    public static final C2305541F6f LIZLLL;
    public static final C1F6P LJ;

    public static Handler LIZ() {
        C2305531F6e c2305531F6e = LIZIZ;
        KProperty[] kPropertyArr = LIZ;
        return (Handler) c2305531F6e.LIZ();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.util.concurrent.ExecutorService] */
    public final synchronized Executor LIZJ() {
        Executor executor;
        C2305541F6f c2305541F6f = LIZLLL;
        KProperty[] kPropertyArr = LIZ;
        if (((Executor) c2305541F6f.LIZ()) == null) {
            c2305541F6f.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(4);
            c2305541F6f.LIZIZ = true;
        }
        executor = (Executor) c2305541F6f.LIZ();
        if (executor == null) {
            Intrinsics.throwNpe();
        }
        return executor;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.1F6e] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1F6f] */
    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(C1F6P.class), "inflateHandler", "getInflateHandler()Landroid/os/Handler;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(C1F6P.class), "workers", "getWorkers()Ljava/util/concurrent/Executor;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        LIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
        LJ = new C1F6P();
        LIZIZ = new C1F6Q<Object, Handler>() { // from class: X.1F6e
            @Override // X.C1F6Q
            public final Handler LIZIZ() {
                INitaConfigService iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin = NitaConfigServiceImpl.createINitaConfigServicebyMonsterPlugin(false);
                if (iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin != null) {
                    return iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin.getInflateHandler();
                }
                return null;
            }
        };
        LIZLLL = new C1F6Q<Object, Executor>() { // from class: X.1F6f
            @Override // X.C1F6Q
            public final Executor LIZIZ() {
                INitaConfigService iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin = NitaConfigServiceImpl.createINitaConfigServicebyMonsterPlugin(false);
                if (iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin != null) {
                    return iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin.getWorkers();
                }
                return null;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.ss.android.ugc.bytex.async.stack.TransmitHandler] */
    public final Handler LIZIZ() {
        if (LIZ() == null) {
            synchronized (this) {
                LJ.getClass();
                if (LIZ() == null) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("NitaMainThread");
                    LIZJ = pthreadHandlerThreadV2;
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    PthreadHandlerThreadV2 pthreadHandlerThreadV22 = LIZJ;
                    if (pthreadHandlerThreadV22 == null) {
                        Intrinsics.throwNpe();
                    }
                    TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV22.getLooper());
                    QmiHandler.setName2(transmitHandler, "NitaExecutor_inflateHandler");
                    C2305531F6e c2305531F6e = LIZIZ;
                    KProperty[] kPropertyArr = LIZ;
                    c2305531F6e.LIZ = transmitHandler;
                    c2305531F6e.LIZIZ = true;
                    Handler handlerLIZ = LIZ();
                    if (handlerLIZ == null) {
                        Intrinsics.throwNpe();
                    }
                    AsyncStackHandler.postAtFrontOfQueue(handlerLIZ, new Runnable() { // from class: X.02h2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                            C1F6P.LJ.getClass();
                            try {
                                Field declaredField = Looper.class.getDeclaredField("sThreadLocal");
                                Intrinsics.checkExpressionValueIsNotNull(declaredField, "Looper::class.java.getDe…aredField(\"sThreadLocal\")");
                                declaredField.setAccessible(true);
                                Object obj = declaredField.get(null);
                                if (obj != null) {
                                    ((ThreadLocal) obj).set(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                    return;
                                }
                                throw new TypeCastException("null cannot be cast to non-null type java.lang.ThreadLocal<android.os.Looper>");
                            } catch (IllegalAccessException e) {
                                CatcherTrace.reportThrowable(e, "c.b.nit.ut.NitaExecutor", "hookThreadLocalToMain", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            } catch (NoSuchFieldException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.nit.ut.NitaExecutor", "hookThreadLocalToMain", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            }
                        }
                    });
                }
            }
        }
        Handler handlerLIZ2 = LIZ();
        if (handlerLIZ2 == null) {
            Intrinsics.throwNpe();
        }
        return handlerLIZ2;
    }
}
