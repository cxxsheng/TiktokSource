package com.bytedance.android.gamecp.host_api;

import com.bytedance.android.gamecp.host_api.service.IHostLogService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes35.dex */
public final class GameCpTargetUtils {
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static final GameCpTargetUtils LIZ = new GameCpTargetUtils();
    public static final List<Integer> LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1128, 2329, 8663, 568863, 561124, 615883});

    public static final boolean isDouyin() {
        LIZ.getClass();
        LIZ();
        return LIZIZ;
    }

    public static final boolean isDouyinOrDylite() {
        LIZ.getClass();
        LIZ();
        return LIZIZ;
    }

    public static final boolean isDouyinOrDyliteOrHuoshanOrLegouOrJingxuan() {
        LIZ.getClass();
        LIZ();
        return LIZIZ;
    }

    public static final boolean isDouyinOrHuoshan() {
        LIZ.getClass();
        LIZ();
        return LIZIZ;
    }

    public static final boolean isDylite() {
        LIZ.getClass();
        LIZ();
        return false;
    }

    public static final boolean isHuoshan() {
        LIZ.getClass();
        LIZ();
        return false;
    }

    public static final boolean isNovel() {
        if (LIZIZ() == 1967) {
            return true;
        }
        return false;
    }

    public static final boolean isSaaS() {
        LIZ.getClass();
        LIZ();
        return LIZJ;
    }

    public static final boolean isToutiao() {
        if (LIZIZ() == 13) {
            return true;
        }
        return false;
    }

    public static final boolean isXg() {
        if (LIZIZ() == 32) {
            return true;
        }
        return false;
    }

    public static final boolean isXT() {
        if (LIZIZ() != 32 && LIZIZ() != 13) {
            return false;
        }
        return true;
    }

    public static void LIZ() {
        LIZIZ = false;
        LIZJ = false;
        HostProxy.getHostService().getHostContext().LJIIZILJ();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult();
        LIZIZ = true;
        HostProxy.getHostService().getLogService().LJLLJ("isDouyin");
    }

    public static final int LIZIZ() {
        int iHostAppId = HostProxy.getHostService().getHostContext().hostAppId();
        IHostLogService logService = HostProxy.getHostService().getLogService();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appId: ");
        sb.append(iHostAppId);
        logService.LJLLJ(StringBuilderCache.release(sb));
        return iHostAppId;
    }
}
