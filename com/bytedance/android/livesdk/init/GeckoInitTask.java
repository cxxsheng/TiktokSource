package com.bytedance.android.livesdk.init;

import X.C1540470q54;
import com.bytedance.android.annie.resource.AnnieGeckoAppRegister;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractSourceManager;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.launch.AbsTask;
import com.bytedance.android.live.core.launch.Task;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.gecko.ILiveGeckoClient;
import com.bytedance.android.livesdk.gecko.LiveGeckoClientImpl;
import com.bytedance.android.livesdk.gecko.LiveResourcesDistribution;
import com.bytedance.android.livesdk.gecko.TC21GeckoClientImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;

@Task(businessInfo = "WTO_GeckoInitTask", value = 6)
/* loaded from: classes26.dex */
public final class GeckoInitTask extends AbsTask {
    public static final C1540470q54 Companion = new Object() { // from class: X.0q54
    };

    private final void initBackPacketGecko() {
        GeckoGlobalManager.inst().registerGecko(new AnnieGeckoAppRegister());
    }

    public final void initGeckoClient() {
        LiveResourcesDistribution.INSTANCE.init(initInstance(), AFLambdaS389S0000000_31.get$arr$(17));
    }

    @Override // com.bytedance.android.live.core.launch.AbsTask
    public void run() {
        initGeckoClient();
        initBackPacketGecko();
        ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).initRedirectProcessor();
        ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).initPrefetch();
    }

    private final ILiveGeckoClient initInstance() {
        LiveGeckoClientImpl value;
        if (new SSettingKey<Boolean>() { // from class: X.17rU
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            value = LiveGeckoClientImpl.LJFF.getValue();
        } else {
            value = ILiveGeckoClient.DummyImpl.INSTANCE;
        }
        try {
            IInteractSourceManager iInteractSourceManager = (IInteractSourceManager) ServiceManager.getService(IInteractSourceManager.class);
            if (iInteractSourceManager != null) {
                iInteractSourceManager.setTC21GeckoClient(new TC21GeckoClientImpl());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ini.gec23", "inins1", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.i("GeckoInitTask", "setGeckoClient fail");
        }
        ALogger.i("GeckoInitTask", "initInstance, client = " + (value instanceof LiveGeckoClientImpl));
        return value;
    }
}
