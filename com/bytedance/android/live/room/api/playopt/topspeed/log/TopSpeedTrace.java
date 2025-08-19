package com.bytedance.android.live.room.api.playopt.topspeed.log;

import X.C1903807Qz;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.api.playopt.topspeed.TopSpeedModeUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class TopSpeedTrace {
    public static final TopSpeedTrace LIZ = new TopSpeedTrace();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(33));

    public static StringBuffer LIZIZ() {
        return (StringBuffer) LIZIZ.getValue();
    }

    @JvmStatic
    public static final void LIZJ(C1903807Qz args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Throwable th = args.LIZIZ;
        if (th != null) {
            ALogger.e("LiveTopSpeedLog", args.LIZ, th);
        } else {
            ALogger.i("LiveTopSpeedLog", args.LIZ);
        }
    }

    public final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (TopSpeedModeUtils.LIZIZ()) {
            ALogger.w("LiveTopSpeedLog", msg);
            StringBuffer stringBufferLIZIZ = LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(msg);
            sb.append('\n');
            stringBufferLIZIZ.append(StringBuilderCache.release(sb));
        }
    }
}
