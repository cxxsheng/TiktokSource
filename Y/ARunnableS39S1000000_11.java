package Y;

import X.C473470Iak;
import X.C481240InH;
import X.C485620IuL;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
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
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class ARunnableS39S1000000_11 implements Runnable {
    public final int $t;
    public String s0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$2(ARunnableS39S1000000_11 aRunnableS39S1000000_11) {
        C485620IuL.LIZLLL().reportColdBootManually(aRunnableS39S1000000_11.s0);
    }

    public static final void run$0(ARunnableS39S1000000_11 aRunnableS39S1000000_11) {
        String str = aRunnableS39S1000000_11.s0;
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
            ((MiniAppInnerIpcProvider) processMonitor.getBdpIpc().create(MiniAppInnerIpcProvider.class)).exitMiniGame(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.pro3.br.inn9", "lambda$exitMiniGame$3", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("notifyLiveCastCommand throwable: ");
            sb2.append(e.getMessage());
            BdpLogger.i("InnerMiniAppProcessBridge", StringBuilderCache.release(sb2));
        }
    }

    public static final void run$1(ARunnableS39S1000000_11 aRunnableS39S1000000_11) {
        String str = aRunnableS39S1000000_11.s0;
        PackageManager packageManager = C473470Iak.LIZ().getPackageManager();
        if (packageManager != null) {
            try {
                PackageInfo packageArchiveInfo = packageManager.getPackageArchiveInfo(str, 4096);
                if (packageArchiveInfo != null) {
                    ((ConcurrentHashMap) C481240InH.LIZ).put(str, packageArchiveInfo);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("packageInfo preload over ");
                sb.append(str);
                BdpLogger.d("StarkPackageInfoHelper", StringBuilderCache.release(sb));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.min1.ubasicbase.sta.com.ut.sta93", "lam131pacinf14", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("get packageInfo fail, error:");
                sb2.append(th.getMessage());
                BdpLogger.e("StarkPackageInfoHelper", StringBuilderCache.release(sb2));
            }
        }
    }

    public ARunnableS39S1000000_11(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }
}
