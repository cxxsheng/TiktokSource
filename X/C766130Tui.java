package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766130Tui {
    public static void LIZ(String str) {
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("must be called on main thread msg:");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("must be called on main thread msg:");
            sb2.append(str);
            C1G59.LJIIIIZZ(infiniFramework, strRelease, new IllegalAccessException(StringBuilderCache.release(sb2)));
        }
    }
}
