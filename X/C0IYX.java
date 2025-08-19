package X;

import Y.ACallableS12S1300000_11;
import android.app.Application;
import android.text.TextUtils;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractPreloadManager;
import com.bytedance.bdp.app.interactgame.util.InteractStartUpModeHelper;
import com.bytedance.bdp.app.miniapp.bdpservice.StartModeConfig;
import com.bytedance.bdp.app.miniapp.core.MiniAppInitParam;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.BdpApp;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import java.util.Map;
import kotlin.Lazy;

/* renamed from: X.0IYX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IYX implements BdpApp {
    @Override // com.bytedance.bdp.bdpbase.core.BdpApp
    public final int[] getBdpAppTechTypes() {
        return new int[]{16};
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpApp
    public final void open(String str, BdpStartUpParam bdpStartUpParam, BdpAppStatusListener bdpAppStatusListener) {
        BdpPool.directRun("InteractGame open", new ACallableS12S1300000_11(this, str, bdpStartUpParam, bdpAppStatusListener, 0));
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpApp
    public final void preload(BdpAppPreloadEntity bdpAppPreloadEntity, Map<String, String> map, BdpAppPreloadListener bdpAppPreloadListener) {
        StartModeConfig startModeConfigLIZ;
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (bdpAppPreloadEntity != null) {
            if (map != null && map.containsKey("key_start_mode")) {
                String str = map.get("key_start_mode");
                if (TextUtils.isEmpty(str)) {
                    str = "child_shared";
                }
                startModeConfigLIZ = new StartModeConfig();
                startModeConfigLIZ.processMode = str;
            } else {
                Lazy lazy = InteractStartUpModeHelper.LIZ;
                startModeConfigLIZ = InteractStartUpModeHelper.LIZ(bdpAppPreloadEntity.getSchemaInfo());
            }
            if ("host".equalsIgnoreCase(startModeConfigLIZ.processMode)) {
                if (C483160IqN.LIZ.LIZ(new MiniAppInitParam("InteractGame_preload_app", null, bdpAppPreloadEntity.getSchemaInfo()))) {
                    InteractPreloadManager.LIZIZ(hostApplication, bdpAppPreloadEntity, map, bdpAppPreloadListener);
                    return;
                }
                BdpLogger.e("InteractGame", "interactGame init error when preload");
                if (bdpAppPreloadListener == null) {
                    return;
                }
                bdpAppPreloadListener.onPreloadFinish(-101, "initSDK error", null);
                return;
            }
            InteractPreloadManager.LIZJ(hostApplication, bdpAppPreloadEntity, map, bdpAppPreloadListener);
            return;
        }
        InteractPreloadManager.LIZJ(hostApplication, bdpAppPreloadEntity, map, bdpAppPreloadListener);
    }
}
