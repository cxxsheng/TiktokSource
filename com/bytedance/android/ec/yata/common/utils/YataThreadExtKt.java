package com.bytedance.android.ec.yata.common.utils;

import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.log.IYataLogInterface;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class YataThreadExtKt {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Lazy LIZIZ;

    public static final boolean LIZ() {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        if (ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) == ThreadMethodProxy.currentThread()) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(Reflection.getOrCreateKotlinPackage(YataThreadExtKt.class, "yata-common_release"), "yataMainHandler", "getYataMainHandler()Landroid/os/Handler;");
        Reflection.property0(propertyReference0Impl);
        LIZ = new KProperty[]{propertyReference0Impl};
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(10));
    }

    public static final void LIZIZ(final Function0<Unit> function0) {
        YataSingleThreadPool.LIZLLL.getClass();
        Lazy lazy = YataSingleThreadPool.LIZIZ;
        KProperty[] kPropertyArr = YataSingleThreadPool.LIZ;
        ((ExecutorService) lazy.getValue()).execute(new Runnable() { // from class: X.0E7o
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    function0.invoke();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.y.com.ut.YataThreadExtKt$yataPostOnLogThread$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    YaTaLog yaTaLog = YaTaLog.INSTANCE;
                    if (YaTaLog.LJ) {
                        yaTaLog.getClass();
                        IYataLogInterface iYataLogInterfaceLJFF = YaTaLog.LJFF();
                        if (iYataLogInterfaceLJFF != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("yataPostOnLogThread");
                            sb.append(' ');
                            sb.append("yataPostOnLogThread异常");
                            iYataLogInterfaceLJFF.ensureNotReachHere(e, StringBuilderCache.release(sb));
                            return;
                        }
                        return;
                    }
                    yaTaLog.getClass();
                }
            }
        });
    }

    public static final void LIZJ(final Function0<Unit> function0) {
        if (LIZ()) {
            function0.invoke();
            return;
        }
        Lazy lazy = LIZIZ;
        KProperty[] kPropertyArr = LIZ;
        ((Handler) lazy.getValue()).post(new Runnable() { // from class: X.0lDA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        });
    }

    public static final void LIZLLL(final IYaTaInstance iYaTaInstance, final Function0 function0) {
        if (!iYaTaInstance.LJI) {
            if (LIZ()) {
                function0.invoke();
            } else {
                iYaTaInstance.LJIILIIL().post(new Runnable() { // from class: X.0E3c
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!iYaTaInstance.LIZ()) {
                            function0.invoke();
                        }
                    }
                });
            }
        }
    }
}
