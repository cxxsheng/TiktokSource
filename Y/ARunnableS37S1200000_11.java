package Y;

import X.C0IZ9;
import X.C473260IaP;
import X.C492510JDa;
import android.os.Bundle;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.nativegame.decompress.DecompressHandler;
import com.bytedance.minigame.nativegame.decompress.OnFlushCompleteListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import java.nio.MappedByteBuffer;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ARunnableS37S1200000_11 implements Runnable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    public static final void run$0(ARunnableS37S1200000_11 aRunnableS37S1200000_11) {
        DecompressHandler.lambda$flush$0((MappedByteBuffer) aRunnableS37S1200000_11.l1, aRunnableS37S1200000_11.s0, (OnFlushCompleteListener) aRunnableS37S1200000_11.l2);
    }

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

    public static final void run$2(ARunnableS37S1200000_11 aRunnableS37S1200000_11) {
        C492510JDa c492510JDa = (C492510JDa) aRunnableS37S1200000_11.l1;
        String str = aRunnableS37S1200000_11.s0;
        JSONObject jSONObject = (JSONObject) aRunnableS37S1200000_11.l2;
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ(str, c492510JDa.LIZJ.f, null, null);
        c473260IaPLIZ.LIZ.addKVJsonObject(jSONObject);
        c473260IaPLIZ.LIZ();
    }

    public static final void run$1(ARunnableS37S1200000_11 aRunnableS37S1200000_11) {
        String str = aRunnableS37S1200000_11.s0;
        Bundle bundle = (Bundle) aRunnableS37S1200000_11.l1;
        IpcBaseCallback<String> ipcBaseCallback = (IpcBaseCallback) aRunnableS37S1200000_11.l2;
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
            ((MiniAppInnerIpcProvider) processMonitor.getBdpIpc().create(MiniAppInnerIpcProvider.class)).subscribeFeedGame(str, bundle, ipcBaseCallback);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.pro3.br.inn9", "lam108fegam1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("subscribeFeedGame throwable: ");
            sb2.append(e.getMessage());
            BdpLogger.i("InnerMiniAppProcessBridge", StringBuilderCache.release(sb2));
        }
    }

    public ARunnableS37S1200000_11(String str, Object obj, Object obj2, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = obj;
        this.l2 = obj2;
    }
}
