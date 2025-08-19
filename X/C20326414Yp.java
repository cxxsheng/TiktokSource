package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Yp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20326414Yp {
    public static final AtomicInteger LIZ = new AtomicInteger(0);

    public static final void LIZ(Object obj) {
        if (Thread.holdsLock(obj)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Thread ");
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" must hold lock on ");
        sb.append(obj);
        throw new AssertionError(StringBuilderCache.release(sb));
    }
}
