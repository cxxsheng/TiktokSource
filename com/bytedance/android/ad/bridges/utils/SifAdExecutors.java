package com.bytedance.android.ad.bridges.utils;

import X.C1544500qBZ;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.base.runtime.depend.IThreadPoolExecutorDepend;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class SifAdExecutors {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(5));

    static {
        new Executor() { // from class: X.02D5
            public final TransmitHandler a;

            {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "SifAdExecutors$MainExecutor_<init>_mainHandler");
                this.a = transmitHandler;
            }

            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                if (runnable != null) {
                    if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                        runnable.run();
                    } else {
                        this.a.postDelayed(runnable, Math.max(-1L, 0L));
                    }
                }
            }
        };
    }

    public static Executor LIZ() {
        ExecutorService normalThreadExecutor;
        IThreadPoolExecutorDepend iThreadPoolExecutorDepend = C1544500qBZ.LJFF;
        if (iThreadPoolExecutorDepend != null && (normalThreadExecutor = iThreadPoolExecutorDepend.getNormalThreadExecutor()) != null) {
            return normalThreadExecutor;
        }
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-fallbackBackgroundExecutor>(...)");
        return (Executor) value;
    }

    public static Executor LIZIZ() {
        ExecutorService iOThreadExecutor;
        IThreadPoolExecutorDepend iThreadPoolExecutorDepend = C1544500qBZ.LJFF;
        if (iThreadPoolExecutorDepend != null && (iOThreadExecutor = iThreadPoolExecutorDepend.getIOThreadExecutor()) != null) {
            return iOThreadExecutor;
        }
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-fallbackBackgroundExecutor>(...)");
        return (Executor) value;
    }
}
