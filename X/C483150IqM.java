package X;

import android.os.Bundle;
import com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfo;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.tt.miniapp.debug.devtool.TechType;
import com.tt.miniapp.process.manager.base.LaunchBindInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IqM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C483150IqM implements TechType {
    @Override // com.tt.miniapp.debug.devtool.TechType
    public final void sendToWebviewDebuggerMessage(String uniqueId, String message) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.tt.miniapp.debug.devtool.TechType
    public final List<LaunchBindInfo> getUsingLaunchBindInfoList() {
        Object obj = MiniGameLaunchInfoPool.LIZ;
        ArrayList arrayList = new ArrayList();
        synchronized (MiniGameLaunchInfoPool.LIZ) {
            for (MiniGameLaunchInfo miniGameLaunchInfo : MiniGameLaunchInfoPool.LJIIIZ) {
                LaunchBindInfo curBindInfo = miniGameLaunchInfo.getCurBindInfo();
                if (curBindInfo != null) {
                    arrayList.add(curBindInfo);
                }
            }
        }
        return arrayList;
    }

    @Override // com.tt.miniapp.debug.devtool.TechType
    public final Bundle getDebugInfo(String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        MiniAppInnerIpcProvider miniAppInnerIpcProviderLIZ = LIZ(uniqueId);
        if (miniAppInnerIpcProviderLIZ != null) {
            return miniAppInnerIpcProviderLIZ.getDebugInfo(uniqueId);
        }
        return null;
    }

    public final MiniAppInnerIpcProvider LIZ(String str) {
        LaunchBindInfo next;
        Iterator<LaunchBindInfo> it = getUsingLaunchBindInfoList().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.uniqueId, str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        LaunchBindInfo launchBindInfo = next;
        if (launchBindInfo == null) {
            return null;
        }
        return (MiniAppInnerIpcProvider) launchBindInfo.launchInfo.getProcessMonitor().getBdpIpc().create(MiniAppInnerIpcProvider.class);
    }

    @Override // com.tt.miniapp.debug.devtool.TechType
    public final void sendToV8DebuggerMessage(String uniqueId, String message) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(message, "message");
        MiniAppInnerIpcProvider miniAppInnerIpcProviderLIZ = LIZ(uniqueId);
        if (miniAppInnerIpcProviderLIZ != null) {
            miniAppInnerIpcProviderLIZ.sendToV8DebuggerMessage(uniqueId, message);
        }
    }
}
