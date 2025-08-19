package X;

import android.app.Application;
import com.byted.mgl.merge.service.api.platform.IHostPreloadMiniAppService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.ss.android.ugc.aweme.miniapp_api.MiniAppLaunchSpUtil;
import com.ss.android.ugc.aweme.miniapp_api.experiment.BdpInMpPreloadAB;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x6k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1810590x6k implements IHostPreloadMiniAppService {
    public boolean a;

    @Override // com.byted.mgl.merge.service.api.platform.IHostPreloadMiniAppService
    public final boolean disablePreloadWhenAnrComing() {
        return this.a;
    }

    @Override // com.byted.mgl.merge.service.api.platform.IHostPreloadMiniAppService
    public final void setDisablePreloadWhenAnrComing(boolean z) {
        this.a = z;
    }

    @Override // com.byted.mgl.merge.service.api.platform.IHostPreloadMiniAppService
    public final void hostPreloadMiniApp(String appId, String host, int i) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(host, "host");
        if (Intrinsics.areEqual("microgame", host)) {
            MiniGameServiceProxy.inst().getService().preloadMiniApp(appId, i);
        } else if (Intrinsics.areEqual("microapp", host)) {
            MiniAppServiceProxy.inst().getService().preloadMiniApp(appId, i);
        }
    }

    @Override // com.byted.mgl.merge.service.api.platform.IHostPreloadMiniAppService
    public final void hostPreloadBoxMiniApp(String appId, String host, int i) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(host, "host");
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        BdpInMpPreloadAB bdpInMpPreloadAB = BdpInMpPreloadAB.INSTANCE;
        if (bdpInMpPreloadAB.isEnable()) {
            if (bdpInMpPreloadAB.getBoxMiniAppDayUsed() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Intrinsics.checkNotNull(hostApplication);
                if (jCurrentTimeMillis - MiniAppLaunchSpUtil.getLastBoxMiniAppLaunchTime(hostApplication) >= TimeUnit.DAYS.toMillis(bdpInMpPreloadAB.getBoxMiniAppDayUsed())) {
                    return;
                }
            }
            if (Intrinsics.areEqual("microgame", host)) {
                MiniGameServiceProxy.inst().getService().preloadMiniApp(appId, i);
            } else if (Intrinsics.areEqual("microapp", host)) {
                MiniAppServiceProxy.inst().getService().preloadMiniApp(appId, i);
            }
        }
    }
}
