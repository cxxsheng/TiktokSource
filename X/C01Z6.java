package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.BdpScGameServiceImpl;
import com.ss.android.ugc.aweme.miniapp_impl.abtest.experiment.BdpUnityGameFirstFrameConfig;
import com.ss.android.ugc.aweme.miniapp_impl.abtest.experiment.BdpUnityGameUseKryptonAB;
import com.ss.android.ugc.aweme.minigame_impl.merge.abtest.experiment.BdpScGameMergeAb;
import com.ss.android.ugc.aweme.minigame_impl.merge.abtest.experiment.BdpUnityGameBrotliPreDecompression;
import com.ss.android.ugc.aweme.minigame_impl.merge.abtest.experiment.BdpUnityGamePreloadAb;
import com.ss.android.ugc.aweme.minigame_impl.merge.abtest.experiment.BdpUnityGamePreloadDelayAb;
import com.ss.android.ugc.aweme.minigame_impl.merge.abtest.experiment.BdpUnityGamePreloadWebglBundleAb;
import org.json.JSONObject;

/* renamed from: X.01Z6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01Z6 extends BdpScGameServiceImpl {
    @Override // com.bytedance.minigame.BdpScGameServiceImpl, com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public final boolean canPreloadUnityPackage() {
        return BdpUnityGamePreloadAb.INSTANCE.isUnityGamePackagePreload();
    }

    @Override // com.bytedance.minigame.BdpScGameServiceImpl, com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public final boolean isPreloadUnityWebglBundle() {
        return BdpUnityGamePreloadWebglBundleAb.INSTANCE.preloadWebglBundle();
    }

    @Override // com.bytedance.minigame.BdpScGameServiceImpl, com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public final int predefineUnityJscCountLimit() {
        return BdpUnityGamePreloadWebglBundleAb.INSTANCE.predefineJscCountLimit();
    }

    @Override // com.bytedance.minigame.BdpScGameServiceImpl, com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public final int preloadUnityNewProcessDelayTime() {
        return BdpUnityGamePreloadDelayAb.INSTANCE.unityGamePreloadDelayTs();
    }

    @Override // com.bytedance.minigame.BdpScGameServiceImpl, com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public final boolean useBrotliPreDecompress() {
        return BdpUnityGameBrotliPreDecompression.INSTANCE.useBrotliPreDecompress();
    }

    @Override // com.bytedance.minigame.BdpScGameServiceImpl, com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public final boolean useEngineFirstFrameCallback() {
        return BdpUnityGameFirstFrameConfig.INSTANCE.useEngineFirstFrameCallback();
    }

    @Override // com.bytedance.minigame.BdpScGameServiceImpl, com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public final boolean useKryptonInUnityGame() {
        return BdpUnityGameUseKryptonAB.INSTANCE.useKryptonInUnityGame();
    }

    @Override // com.bytedance.minigame.BdpScGameServiceImpl, com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public final boolean useScMerge() {
        return BdpScGameMergeAb.INSTANCE.isScGameMerge();
    }

    @Override // com.bytedance.minigame.BdpScGameServiceImpl, com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public final int delaySidebarPreloadMs() {
        BdpUnityGamePreloadWebglBundleAb.INSTANCE.getClass();
        return BdpUnityGamePreloadWebglBundleAb.LIZ();
    }

    @Override // com.bytedance.minigame.BdpScGameServiceImpl, com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public final boolean enablePreloadBlock() {
        BdpUnityGamePreloadWebglBundleAb.INSTANCE.getClass();
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("unity_game_preload_webgl_bundle");
        int iOptInt = -1;
        if (settingJson != null) {
            iOptInt = settingJson.optInt("enablePreloadBlock", -1);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enablePreloadBlock: ");
        sb.append(iOptInt);
        sb.append(' ');
        BdpLogger.i("BdpUnityGamePreloadWebglBundleAb", StringBuilderCache.release(sb));
        if (iOptInt == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.minigame.BdpScGameServiceImpl, com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public final boolean enablePreloadFenceDelay() {
        BdpUnityGamePreloadWebglBundleAb.INSTANCE.getClass();
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("unity_game_preload_webgl_bundle");
        int iOptInt = -1;
        if (settingJson != null) {
            iOptInt = settingJson.optInt("enablePreloadFenceDelay", -1);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enablePreloadFenceDelay: ");
        sb.append(iOptInt);
        sb.append(' ');
        BdpLogger.i("BdpUnityGamePreloadWebglBundleAb", StringBuilderCache.release(sb));
        if (iOptInt == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.minigame.BdpScGameServiceImpl, com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public final int preloadFenceDelayMs() {
        int iOptInt;
        BdpUnityGamePreloadWebglBundleAb.INSTANCE.getClass();
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("unity_game_preload_webgl_bundle");
        if (settingJson != null) {
            iOptInt = settingJson.optInt("preloadFenceDelayMs", 0);
        } else {
            iOptInt = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadFenceDelayMs: ");
        sb.append(iOptInt);
        sb.append(' ');
        BdpLogger.i("BdpUnityGamePreloadWebglBundleAb", StringBuilderCache.release(sb));
        return iOptInt;
    }
}
