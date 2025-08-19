package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jjE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1296290jjE {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ() {
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        boolean zAreEqual = Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【isMainThread=");
        sb.append(zAreEqual);
        sb.append("-threadName=");
        sb.append(threadCurrentThread.getName());
        sb.append("-threadId=");
        sb.append(threadCurrentThread.getId());
        sb.append((char) 12305);
        return StringBuilderCache.release(sb);
    }

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(msg);
        sb.append("---");
        sb.append(LIZIZ());
        GameCPLogger.LIZ("DownloadComponent", StringBuilderCache.release(sb));
    }
}
