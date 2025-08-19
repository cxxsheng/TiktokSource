package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vDV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737900vDV {
    public static final void LIZ() {
        if (!(!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
        } else {
            throw new RuntimeException("not run on main thread");
        }
    }

    public static final void LIZIZ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        C1737860vDR c1737860vDR = InterfaceC1737870vDS.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append("] ");
        sb.append(content);
        c1737860vDR.log("rips/event", StringBuilderCache.release(sb));
    }
}
