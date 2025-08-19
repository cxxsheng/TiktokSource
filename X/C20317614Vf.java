package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.exception.ReaderInterruptException;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Vf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20317614Vf {
    public static final void LIZ(String str) throws ReaderInterruptException {
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
        if (!threadCurrentThread.isInterrupted()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("线程已经中断--");
        sb.append(str);
        throw new ReaderInterruptException(StringBuilderCache.release(sb));
    }
}
