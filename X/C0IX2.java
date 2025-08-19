package X;

import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.minigame.merge.appbase.core.IBdpInfraGameService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IX2, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IX2 {
    public static boolean LIZ(MiniAppMetaInfo metaInfo) {
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        if (((IBdpInfraGameService) BdpManager.getInst().getService(IBdpInfraGameService.class)).getMiniGameType(metaInfo.isScGame, metaInfo.appId, metaInfo) == 1) {
            return true;
        }
        return false;
    }
}
