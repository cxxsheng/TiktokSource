package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0Gv8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435150Gv8 {
    public static volatile C435150Gv8 LIZ;
    public static final ExecutorService LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(2, new ThreadFactory() { // from class: X.0Gv7
        public final AtomicInteger a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InstallInternalPlugin-");
            sb.append(this.a.getAndIncrement());
            return new TransmitThread(runnable, StringBuilderCache.release(sb));
        }
    });
}
