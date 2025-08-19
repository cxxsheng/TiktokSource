package com.bytedance.android.ad.rewarded.utils;

import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class BDARExecutors {
    public static final BDARExecutors INSTANCE = new BDARExecutors();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(13));
    public static final MainExecutor LIZIZ = new MainExecutor();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(14));

    public final MainExecutor main() {
        return LIZIZ;
    }

    public final Executor background() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-backgroundExecutor>(...)");
        return (Executor) value;
    }

    public final boolean getEnableThreadOpt() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static final class MainExecutor implements Executor {
        public final TransmitHandler a;

        public MainExecutor() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "BDARExecutors$MainExecutor_<init>_mainHandler");
            this.a = transmitHandler;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (runnable != null) {
                if (ExtensionsKt.isMainThread()) {
                    runnable.run();
                } else {
                    this.a.postDelayed(runnable, Math.max(-1L, 0L));
                }
            }
        }
    }
}
