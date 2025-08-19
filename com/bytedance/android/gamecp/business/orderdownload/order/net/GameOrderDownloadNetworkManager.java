package com.bytedance.android.gamecp.business.orderdownload.order.net;

import X.C11O1;
import X.InterfaceC19543511Rm;
import Y.AConsumerS126S0100000_39;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameOrderDownloadNetworkManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(141));

    public static void LIZ(Map map, C11O1 callback, long j) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            objCreateFailure = Observable.just("autoDownloadCheckByDelay").delay(j, TimeUnit.MILLISECONDS).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(map, (Map<String, ? extends Object>) callback, (InterfaceC19543511Rm<String, Throwable>) 104), 62));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.ord.ne.GameOrderDownloadNetworkManager", "autoDownloadCheckByDelay", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("autoDownloadCheckByDelay error = ");
            sb.append(thM1869exceptionOrNullimpl);
            GameCPLogger.LIZIZ("GameOrderDownloadNetworkManager", StringBuilderCache.release(sb));
        }
    }
}
