package com.bytedance.android.horizon.util;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class HorizonExecutors {
    public static final TransmitHandler LIZ;
    public static final Lazy LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;
    public static final Lazy LJ;
    public static final Executor LJFF;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HorizonExecutors_<clinit>_handler");
        LIZ = transmitHandler;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(17));
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        LIZJ = iAvailableProcessors + 1;
        LIZLLL = (iAvailableProcessors * 2) + 1;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(12));
        LJ = lazy;
        Executor ioExecutor = (Executor) lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(ioExecutor, "ioExecutor");
        LJFF = ioExecutor;
    }
}
