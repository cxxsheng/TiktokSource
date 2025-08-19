package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0H8w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440470H8w {
    public static ExecutorService LIZ;
    public static final Thread LIZIZ = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());

    public static void LIZIZ(ExecutorService executorService) {
        if (executorService != null) {
            LIZ = executorService;
        } else {
            LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool(new ThreadFactory() { // from class: X.0H8x
                public final AtomicInteger a = new AtomicInteger(1);

                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("jarvis-thread-");
                    sb.append(this.a.getAndIncrement());
                    return new PthreadThreadV2(runnable, StringBuilderCache.release(sb));
                }
            });
        }
        if (C440490H8y.LIZ == null) {
            synchronized (C440490H8y.class) {
                if (C440490H8y.LIZ == null) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("jarvis-handler-thread");
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    C440490H8y.LIZ = pthreadHandlerThreadV2;
                }
            }
        }
        C440490H8y.LIZLLL();
        C440490H8y.LJ();
    }

    public static String LIZ(int i) throws IOException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/proc/self/task/");
        sb.append(i);
        sb.append("/comm");
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File(StringBuilderCache.release(sb)))));
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                return line;
            } finally {
                th = th;
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.com.ThreadUtils", "getThreadName", "java/io/IOException", ProfileManager.VERSION);
            return null;
        }
    }
}
