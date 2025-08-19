package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfo;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Iqd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C483320Iqd {
    public static void LIZ(String str, final String str2, final String str3, final IpcBaseCallback<String> ipcBaseCallback) {
        final MiniGameLaunchInfo miniGameLaunchInfoLJIIJ = MiniGameLaunchInfoPool.LJIIJ(str);
        if (miniGameLaunchInfoLJIIJ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("processInfo is null! ");
            sb.append(str);
            DebugUtil.logOrThrow("InnerMiniAppProcessBridge", StringBuilderCache.release(sb));
            return;
        }
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0IqP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((MiniAppInnerIpcProvider) miniGameLaunchInfoLJIIJ.getProcessMonitor().getBdpIpc().create(MiniAppInnerIpcProvider.class)).getSnapShot(str2, str3, ipcBaseCallback);
            }
        });
    }
}
