package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.process.manager.base.ProcessStatusListener;
import com.tt.miniapp.process.manager.base.ProcessType;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Iqk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C483390Iqk {
    public static volatile boolean LIZIZ;
    public static final ConcurrentHashMap<String, C483380Iqj> LIZ = new ConcurrentHashMap<>();
    public static final C483370Iqi LIZJ = new ProcessStatusListener() { // from class: X.0Iqi
        @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
        public final void onAlive(ProcessMonitor monitor) {
            Intrinsics.checkNotNullParameter(monitor, "monitor");
        }

        @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
        public final void onDied(List<String> lastAppIds, ProcessMonitor monitor) {
            ProcessType processType;
            Intrinsics.checkNotNullParameter(lastAppIds, "lastAppIds");
            Intrinsics.checkNotNullParameter(monitor, "monitor");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDied, lastAppIds=");
            sb.append(lastAppIds.size());
            BdpLogger.i("MiniAppEventDispatcherManager", StringBuilderCache.release(sb));
            for (String str : lastAppIds) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onDied remove appId:");
                sb2.append(str);
                BdpLogger.i("MiniAppEventDispatcherManager", StringBuilderCache.release(sb2));
                ConcurrentHashMap<String, C483380Iqj> concurrentHashMap = C483390Iqk.LIZ;
                C483380Iqj c483380Iqj = concurrentHashMap.get(str);
                if (c483380Iqj != null) {
                    c483380Iqj.LIZ("app_exit", null);
                }
                concurrentHashMap.remove(str);
            }
            if (lastAppIds.isEmpty()) {
                for (Map.Entry<String, C483380Iqj> entry : C483390Iqk.LIZ.entrySet()) {
                    String key = entry.getKey();
                    C483380Iqj value = entry.getValue();
                    LaunchInfo bindLaunchInfo = MiniAppLaunchInfoPool.getBindLaunchInfo(key);
                    if (bindLaunchInfo != null) {
                        processType = bindLaunchInfo.getProcessType();
                    } else {
                        processType = null;
                    }
                    if (processType != ProcessType.Host) {
                        value.LIZ("app_exit", null);
                    }
                }
            }
        }
    };
}
