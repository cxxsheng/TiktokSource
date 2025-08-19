package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0SDZ, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SDZ {
    public static void LIZ() {
        StackTraceElement stackTraceElement = ThreadMethodProxy.currentThread().getStackTrace()[3];
        C719870S5m c719870S5m = C719870S5m.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[warning] nleimage call veimage ");
        sb.append(stackTraceElement);
        c719870S5m.LJ(StringBuilderCache.release(sb));
    }
}
