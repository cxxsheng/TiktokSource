package Y;

import android.os.Bundle;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessMonitor;

/* loaded from: classes4.dex */
public class ARunnableS14S2100000_11 implements Runnable {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS14S2100000_11 aRunnableS14S2100000_11) {
        String str = aRunnableS14S2100000_11.s0;
        String str2 = aRunnableS14S2100000_11.s1;
        Bundle bundle = (Bundle) aRunnableS14S2100000_11.l2;
        LaunchInfo launchInfoLJIIIIZZ = MiniGameLaunchInfoPool.LJIIIIZZ(str);
        if (launchInfoLJIIIIZZ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyLiveCastCommand failed, processInfo is null! ");
            sb.append(str);
            BdpLogger.e("InnerMiniAppProcessBridge", StringBuilderCache.release(sb));
            return;
        }
        ProcessMonitor processMonitor = launchInfoLJIIIIZZ.getProcessMonitor();
        if (!ProcessUtil.checkProcessExist(BdpBaseApp.getApplication(), processMonitor.processName)) {
            return;
        }
        try {
            ((MiniAppInnerIpcProvider) processMonitor.getBdpIpc().create(MiniAppInnerIpcProvider.class)).notifyLiveCastCommand(str, str2, bundle);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.pro3.br.inn9", "lam67livcascom52", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("notifyLiveCastCommand throwable: ");
            sb2.append(e.getMessage());
            BdpLogger.i("InnerMiniAppProcessBridge", StringBuilderCache.release(sb2));
        }
    }

    public static final void run$1(ARunnableS14S2100000_11 aRunnableS14S2100000_11) {
        String str = aRunnableS14S2100000_11.s0;
        String str2 = aRunnableS14S2100000_11.s1;
        Bundle bundle = (Bundle) aRunnableS14S2100000_11.l2;
        LaunchInfo launchInfoLJIIIIZZ = MiniGameLaunchInfoPool.LJIIIIZZ(str);
        if (launchInfoLJIIIIZZ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyDirectPlayCommand failed, processInfo is null! ");
            sb.append(str);
            BdpLogger.e("InnerMiniAppProcessBridge", StringBuilderCache.release(sb));
            return;
        }
        ProcessMonitor processMonitor = launchInfoLJIIIIZZ.getProcessMonitor();
        if (!ProcessUtil.checkProcessExist(BdpBaseApp.getApplication(), processMonitor.processName)) {
            return;
        }
        try {
            boolean zNotifyDirectPlayCommand = ((MiniAppInnerIpcProvider) processMonitor.getBdpIpc().create(MiniAppInnerIpcProvider.class)).notifyDirectPlayCommand(str, str2, bundle);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("notifyDirectPlayCommand result: ");
            sb2.append(zNotifyDirectPlayCommand);
            BdpLogger.i("InnerMiniAppProcessBridge", StringBuilderCache.release(sb2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.pro3.br.inn9", "lam67dir1plcom53", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("notifyDirectPlayCommand throwable: ");
            sb3.append(e.getMessage());
            BdpLogger.i("InnerMiniAppProcessBridge", StringBuilderCache.release(sb3));
        }
    }

    public ARunnableS14S2100000_11(String str, String str2, Bundle bundle, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = bundle;
    }
}
