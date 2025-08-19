package X;

import android.app.Activity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.TechType;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfo;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.process.manager.base.ILaunchPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.process.manager.base.ProcessStatusListener;
import com.tt.miniapp.process.manager.base.ProcessType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Iqe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C483330Iqe implements ILaunchPool {
    @Override // com.tt.miniapp.process.manager.base.ILaunchPool
    public final void finishAllApp() {
        MiniGameLaunchInfoPool.LJI();
    }

    @Override // com.tt.miniapp.process.manager.base.ILaunchPool
    public final boolean hasSubProcessExist() {
        for (MiniGameLaunchInfo miniGameLaunchInfo : MiniGameLaunchInfoPool.LJIIIZ) {
            if (miniGameLaunchInfo.LIZ().isProcessExist()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tt.miniapp.process.manager.base.ILaunchPool
    public final void finishAllAppAndKillProcess() {
        synchronized (MiniGameLaunchInfoPool.LIZ) {
            for (MiniGameLaunchInfo miniGameLaunchInfo : MiniGameLaunchInfoPool.LJIIIZ) {
                miniGameLaunchInfo.forceReleaseAndKillBindProcess();
            }
        }
        BdpLogger.i("MiniGameLaunchInfoPool", "finishAllGameAndKillProcess");
    }

    @Override // com.tt.miniapp.process.manager.base.ILaunchPool
    public final Integer[] supportTechType() {
        return new Integer[]{Integer.valueOf(TechType.MINI_GAME.toInt()), Integer.valueOf(TechType.UC_GAME.toInt()), Integer.valueOf(TechType.INTERACTION_GAME.toInt()), Integer.valueOf(TechType.PLAYABLE_GAME.toInt())};
    }

    @Override // com.tt.miniapp.process.manager.base.ILaunchPool
    public final void addStatusListener(ProcessStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        MiniGameLaunchInfoPool.LIZ(listener);
    }

    @Override // com.tt.miniapp.process.manager.base.ILaunchPool
    public final LaunchInfo getBindLaunchInfo(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        return MiniGameLaunchInfoPool.LJIIIIZZ(appId);
    }

    @Override // com.tt.miniapp.process.manager.base.ILaunchPool
    public final void removeStatusListener(ProcessStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Object obj = MiniGameLaunchInfoPool.LIZ;
        MiniGameLaunchInfoPool.LJI.remove(listener);
    }

    @Override // com.tt.miniapp.process.manager.base.ILaunchPool
    public final ProcessMonitor getProcessMonitorWithProcessIdentify(String processIdentify) {
        Intrinsics.checkNotNullParameter(processIdentify, "processIdentify");
        MiniGameLaunchInfo miniGameLaunchInfoLJIIJ = MiniGameLaunchInfoPool.LJIIJ(processIdentify);
        if (miniGameLaunchInfoLJIIJ != null) {
            return miniGameLaunchInfoLJIIJ.LIZ();
        }
        return null;
    }

    @Override // com.tt.miniapp.process.manager.base.ILaunchPool
    public final ProcessMonitor getProcessMonitorWithProcessName(String processName) {
        Intrinsics.checkNotNullParameter(processName, "processName");
        MiniGameLaunchInfo miniGameLaunchInfoLJIIJJI = MiniGameLaunchInfoPool.LJIIJJI(processName);
        if (miniGameLaunchInfoLJIIJJI != null) {
            return miniGameLaunchInfoLJIIJJI.LIZ();
        }
        return null;
    }

    @Override // com.tt.miniapp.process.manager.base.ILaunchPool
    public final LaunchInfo bindLaunchInfo(ProcessType processType, MiniAppLaunchConfig launchConfig, SchemaInfo schema) {
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        Intrinsics.checkNotNullParameter(schema, "schema");
        return MiniGameLaunchInfoPool.LIZJ(processType, launchConfig, schema);
    }

    @Override // com.tt.miniapp.process.manager.base.ILaunchPool
    public final LaunchInfo bindLaunchInfoByActivity(Class<? extends Activity> activity, ProcessType processType, MiniAppLaunchConfig launchConfig, SchemaInfo schema) {
        String bindAppId;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Object obj = MiniGameLaunchInfoPool.LIZ;
        C485280Itn c485280Itn = null;
        if (processType == ProcessType.Host) {
            synchronized (MiniGameLaunchInfoPool.LIZ) {
                for (C485280Itn c485280Itn2 : MiniGameLaunchInfoPool.LJIIIIZZ) {
                    if (Intrinsics.areEqual(c485280Itn2.getBindAppId(), schema.getAppId()) || (bindAppId = c485280Itn2.getBindAppId()) == null || bindAppId.length() == 0) {
                        c485280Itn = c485280Itn2;
                        c485280Itn.bindSchema(launchConfig, schema);
                        break;
                    }
                }
            }
            return c485280Itn;
        }
        if (processType == ProcessType.MiniGame) {
            String name = activity.getName();
            Intrinsics.checkNotNullExpressionValue(name, "activity.name");
            int iLJIIIZ = MiniGameLaunchInfoPool.LJIIIZ(name);
            synchronized (MiniGameLaunchInfoPool.LIZ) {
                MiniGameLaunchInfo[] miniGameLaunchInfoArr = MiniGameLaunchInfoPool.LJIIIZ;
                if (iLJIIIZ < 0 || iLJIIIZ >= miniGameLaunchInfoArr.length) {
                    return null;
                }
                MiniGameLaunchInfo miniGameLaunchInfo = miniGameLaunchInfoArr[iLJIIIZ];
                String bindAppId2 = miniGameLaunchInfo.getBindAppId();
                if (bindAppId2 != null && !Intrinsics.areEqual(bindAppId2, schema.getAppId())) {
                    return null;
                }
                miniGameLaunchInfo.bindSchema(launchConfig, schema);
                return miniGameLaunchInfo;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("minigame can not support processType:");
        sb.append(processType);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
