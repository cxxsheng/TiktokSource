package X;

import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.BdpPluginService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.service.plug.map.model.BdpMap;
import com.bytedance.bdp.service.plug.map.model.MapSettings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider;

/* renamed from: X.0wj4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1795910wj4 extends C1780740wKb {
    @Override // com.bytedance.bdp.serviceapi.defaults.map.BdpMapService
    public final BdpMap createMapInstance(MapSettings mapSettings) {
        if (!use3DMap()) {
            return new C1A1C();
        }
        try {
            BdpPluginService bdpPluginService = (BdpPluginService) BdpManager.getInst().getService(BdpPluginService.class);
            if (bdpPluginService.isPluginInstalled("com.bytedance.aweme.map.plugin")) {
                Class clsLoadClass = bdpPluginService.loadClass("com.bytedance.bdp.service.plug.map3d", "com.bytedance.bdp.service.plug.map3d.TmaMapInstance");
                if (clsLoadClass != null) {
                    return (BdpMap) clsLoadClass.getDeclaredConstructor(MapSettings.class).newInstance(mapSettings);
                }
            } else {
                ((AwemeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeIpcProvider.class)).tryInstallMapPlugin();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.map.bdp57", "cmains1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BdpMapServiceImpl_PLUG", e);
        }
        return new C1A1C();
    }
}
