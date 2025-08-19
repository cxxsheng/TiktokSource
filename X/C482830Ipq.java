package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.process.manager.base.ProcessStatusListener;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ipq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C482830Ipq {
    public static volatile boolean LIZIZ;
    public static final ConcurrentHashMap<String, BdpAppStatusListener> LIZ = new ConcurrentHashMap<>();
    public static final C482840Ipr LIZJ = new ProcessStatusListener() { // from class: X.0Ipr
        @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
        public final void onAlive(ProcessMonitor monitor) {
            Intrinsics.checkNotNullParameter(monitor, "monitor");
        }

        @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
        public final void onDied(List<String> lastAppIds, ProcessMonitor monitor) {
            Intrinsics.checkNotNullParameter(lastAppIds, "lastAppIds");
            Intrinsics.checkNotNullParameter(monitor, "monitor");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDied processName:");
            sb.append(monitor.processName);
            BdpLogger.i("MiniAppStatusListenerManager", StringBuilderCache.release(sb));
            for (String str : lastAppIds) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onDied remove appId:");
                sb2.append(str);
                BdpLogger.i("MiniAppStatusListenerManager", StringBuilderCache.release(sb2));
                C482830Ipq.LIZ.remove(str);
            }
        }
    };

    public static BdpAppStatusListener LIZ(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (!LIZIZ) {
            LIZIZ = true;
            MiniAppLaunchInfoPool.getAppXProcessMonitor().addStatusListener(LIZJ);
        }
        return LIZ.get(appId);
    }
}
