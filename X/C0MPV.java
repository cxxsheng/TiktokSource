package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MPV, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MPV {
    public static final <T> T LIZ(String tag, String info, Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(block, "block");
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        T tInvoke = block.invoke();
        long jElapsedRealtimeNanos2 = (SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos) / 1000;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("thread = ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(", use time = ");
        sb.append(jElapsedRealtimeNanos2);
        sb.append(", ");
        sb.append(info);
        IMLog.LIZIZ(tag, StringBuilderCache.release(sb));
        return tInvoke;
    }
}
