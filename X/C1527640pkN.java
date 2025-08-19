package X;

import android.content.MutableContextWrapper;
import com.bytedance.android.anniex.engine.AnnieXLynxEngine;
import com.bytedance.android.monitorV2.lynx.jsb.LynxViewProvider;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.service.base.settings.CommonConfig;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBDXBridge;
import com.lynx.tasm.LynxEngineBuilder;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pkN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1527640pkN {
    public LynxBDXBridge LIZ = null;
    public LynxViewProvider LIZIZ = null;
    public C1527660pkP LIZJ = null;

    public C1527640pkN(int i) {
    }

    public final AnnieXLynxEngine LIZ(String bid, MutableContextWrapper contextWrapper, LynxEngineBuilder builder, String sessionId) {
        CommonConfig commonConfig;
        long jLLJJLIIIJLLLLLLLZ;
        int iLLJJL;
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(contextWrapper, "contextWrapper");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        AnnieXLynxEngine annieXLynxEngine = new AnnieXLynxEngine(bid, contextWrapper, builder, sessionId);
        LynxBDXBridge lynxBDXBridge = this.LIZ;
        if (lynxBDXBridge != null) {
            annieXLynxEngine.LIZJ = lynxBDXBridge;
        }
        LynxViewProvider lynxViewProvider = this.LIZIZ;
        if (lynxViewProvider != null) {
            annieXLynxEngine.LIZLLL = lynxViewProvider;
        }
        C1527660pkP c1527660pkP = this.LIZJ;
        if (c1527660pkP != null) {
            annieXLynxEngine.LJ = c1527660pkP;
        }
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null) {
            commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class);
        } else {
            commonConfig = null;
        }
        if (commonConfig != null) {
            jLLJJLIIIJLLLLLLLZ = commonConfig.LLJJLIIIJLLLLLLLZ();
        } else {
            jLLJJLIIIJLLLLLLLZ = 15000;
        }
        annieXLynxEngine.LJIIIIZZ = jLLJJLIIIJLLLLLLLZ;
        if (jLLJJLIIIJLLLLLLLZ < 0 || jLLJJLIIIJLLLLLLLZ > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            HybridLogger.INSTANCE.e("AnnieXLynxEngine", "expireTime is invalid, use default value 15000", null, null);
            annieXLynxEngine.LJIIIIZZ = 15000L;
        }
        if (commonConfig != null) {
            iLLJJL = commonConfig.LLJJL();
        } else {
            iLLJJL = 5;
        }
        annieXLynxEngine.LJII = iLLJJL;
        if (iLLJJL < 0 || iLLJJL > 50) {
            HybridLogger.INSTANCE.e("AnnieXLynxEngine", "cacheNumber is invalid, use default value 5", null, null);
            annieXLynxEngine.LJII = 5;
        }
        return annieXLynxEngine;
    }
}
