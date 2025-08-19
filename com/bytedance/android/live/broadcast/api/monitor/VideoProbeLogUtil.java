package com.bytedance.android.live.broadcast.api.monitor;

import com.bytedance.android.live.core.log.ALogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class VideoProbeLogUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(90));

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.i("VideoBWProbeTAG", msg);
    }

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.i("ResolutionManagerTAG", msg);
    }

    public static void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.i("StartLiveTAG", msg);
    }
}
