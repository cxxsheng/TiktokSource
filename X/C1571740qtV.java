package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.thread.IAdThreadExecutorDepend;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qtV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1571740qtV implements IAdThreadExecutorDepend {
    @Override // com.bytedance.android.ad.sdk.api.thread.IAdThreadExecutorDepend
    public final ExecutorService getCPUThreadExecutor() {
        ExecutorService cPUThreadPool = TTExecutors.getCPUThreadPool();
        Intrinsics.checkNotNullExpressionValue(cPUThreadPool, "getCPUThreadPool()");
        return cPUThreadPool;
    }

    @Override // com.bytedance.android.ad.sdk.api.thread.IAdThreadExecutorDepend
    public ExecutorService getIOThreadExecutor() {
        ExecutorService iOThreadPool = TTExecutors.getIOThreadPool();
        Intrinsics.checkNotNullExpressionValue(iOThreadPool, "getIOThreadPool()");
        return iOThreadPool;
    }

    @Override // com.bytedance.android.ad.sdk.api.thread.IAdThreadExecutorDepend
    public ExecutorService getNormalThreadExecutor() {
        ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
        Intrinsics.checkNotNullExpressionValue(normalExecutor, "getNormalExecutor()");
        return normalExecutor;
    }

    @Override // com.bytedance.android.ad.sdk.api.thread.IAdThreadExecutorDepend
    public final TransmitHandler LIZ() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AdThreadExecutorDepend_getMainThreadHandler");
        return transmitHandler;
    }
}
