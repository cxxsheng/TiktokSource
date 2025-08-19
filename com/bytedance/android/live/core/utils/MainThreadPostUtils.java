package com.bytedance.android.live.core.utils;

import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MainThreadPostUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS299S0000000_3.get$arr$(28));

    @JvmStatic
    public static final boolean LIZ() {
        return Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }

    @JvmStatic
    public static final void LIZIZ(Runnable runnable) {
        if (runnable != null) {
            ((Handler) LIZ.getValue()).post(runnable);
        }
    }

    @JvmStatic
    public static final void LIZLLL(Runnable runnable) {
        if (runnable != null) {
            QmiHandler.removeCallbacks2((Handler) LIZ.getValue(), runnable);
        }
    }

    @JvmStatic
    public static final void LJ(Runnable runnable) {
        if (LIZ()) {
            runnable.run();
        } else {
            LIZIZ(runnable);
        }
    }

    @JvmStatic
    public static final void LIZJ(Runnable runnable, long j) {
        if (runnable != null) {
            ((Handler) LIZ.getValue()).postDelayed(runnable, j);
        }
    }
}
