package X;

import android.os.Handler;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.HandlerMethodProxy;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1560250qay {
    public static int LIZIZ;
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final boolean LIZJ = true;

    public static boolean LIZ() {
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
        if (geckoGlobalManagerInst.isGeckoEnable() && LIZIZ > 0 && LIZJ) {
            return true;
        }
        return false;
    }

    public static void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loop stop: ");
        sb.append(LIZIZ);
        GeckoLogger.LIZ(StringBuilderCache.release(sb));
        LIZ.set(false);
        Handler handler = C1560830qbu.LIZ.LIZ.LIZ;
        if (handler != null) {
            HandlerMethodProxy.removeMessages(handler, 3);
        }
    }
}
