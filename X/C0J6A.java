package X;

import com.bytedance.bdp.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.bdp.app.miniapp.business.security.ImageDetectionService;
import com.bytedance.bdp.app.miniapp.business.security.censor.InfoCensorService;
import com.bytedance.bdp.app.miniapp.se.security.censor.InfoCensorServiceImpl;
import com.bytedance.bdp.app.miniapp.se.security.image.ImageDetectionServiceImpl;
import com.bytedance.bdp.app.miniapp.temp.ReverseDepsContextService;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceService;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadService;
import com.miniapp.business.download.DownloadServiceImpl;
import com.tt.miniapp.about.AboutService;
import com.tt.miniapp.business.device.DeviceServiceImpl;
import com.tt.miniapp.event.ApiInvokeInfoService;
import com.tt.miniapp.event.origin.OriginHelper;
import com.tt.miniapp.game.DiversionTool;
import com.tt.miniapp.monitor.DeviceMonitorService;
import com.tt.miniapp.net.NetBus;
import com.tt.miniapp.secrecy.MiniAppSecrecyService;
import com.tt.miniapp.secrecy.ui.SecrecyUIHelper;
import com.tt.miniapp.websocket.mgr.SocketManager;
import java.util.HashMap;

/* renamed from: X.0J6A, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J6A extends AbsContextServiceFetcher {
    public static final /* synthetic */ int LIZ = 0;

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final HashMap getContextServiceImplClassMap() {
        HashMap map = new HashMap();
        map.put(InfoCensorService.class, InfoCensorServiceImpl.class);
        map.put(ImageDetectionService.class, ImageDetectionServiceImpl.class);
        map.put(ReverseDepsContextService.class, ReverseDepsContextService.class);
        map.put(DeviceService.class, DeviceServiceImpl.class);
        map.put(ApiInvokeInfoService.class, ApiInvokeInfoService.class);
        map.put(DeviceMonitorService.class, DeviceMonitorService.class);
        map.put(MiniAppSecrecyService.class, MiniAppSecrecyService.class);
        map.put(DownloadService.class, DownloadServiceImpl.class);
        map.put(SwitchManager.class, SwitchManager.class);
        map.put(NetBus.class, NetBus.class);
        map.put(AboutService.class, AboutService.class);
        map.put(SecrecyUIHelper.class, SecrecyUIHelper.class);
        map.put(DiversionTool.class, DiversionTool.class);
        map.put(SocketManager.class, SocketManager.class);
        map.put(OriginHelper.class, OriginHelper.class);
        return map;
    }

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final Class getContextServiceImplClass(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -1936614024:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.device.DeviceService")) {
                    return null;
                }
                return DeviceServiceImpl.class;
            case -1743424285:
                if (!str.equals("com.tt.miniapp.event.origin.OriginHelper")) {
                    return null;
                }
                return OriginHelper.class;
            case -1697620517:
                if (!str.equals("com.tt.miniapp.secrecy.ui.SecrecyUIHelper")) {
                    return null;
                }
                return SecrecyUIHelper.class;
            case -1375179190:
                if (!str.equals("com.bytedance.bdp.app.miniapp.business.security.ImageDetectionService")) {
                    return null;
                }
                return ImageDetectionServiceImpl.class;
            case -945149356:
                if (!str.equals("com.tt.miniapp.game.DiversionTool")) {
                    return null;
                }
                return DiversionTool.class;
            case -338515862:
                if (!str.equals("com.tt.miniapp.monitor.DeviceMonitorService")) {
                    return null;
                }
                return DeviceMonitorService.class;
            case -147270471:
                if (!str.equals("com.tt.miniapp.net.NetBus")) {
                    return null;
                }
                return NetBus.class;
            case 22512654:
                if (!str.equals("com.tt.miniapp.event.ApiInvokeInfoService")) {
                    return null;
                }
                return ApiInvokeInfoService.class;
            case 146063352:
                if (!str.equals("com.tt.miniapp.websocket.mgr.SocketManager")) {
                    return null;
                }
                return SocketManager.class;
            case 172411788:
                if (!str.equals("com.tt.miniapp.secrecy.MiniAppSecrecyService")) {
                    return null;
                }
                return MiniAppSecrecyService.class;
            case 652317843:
                if (!str.equals("com.bytedance.bdp.app.miniapp.temp.ReverseDepsContextService")) {
                    return null;
                }
                return ReverseDepsContextService.class;
            case 889965240:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.download.DownloadService")) {
                    return null;
                }
                return DownloadServiceImpl.class;
            case 1126209882:
                if (!str.equals("com.bytedance.bdp.app.miniapp.business.security.censor.InfoCensorService")) {
                    return null;
                }
                return InfoCensorServiceImpl.class;
            case 1585508814:
                if (!str.equals("com.tt.miniapp.about.AboutService")) {
                    return null;
                }
                return AboutService.class;
            case 2034159065:
                if (!str.equals("com.bytedance.bdp.app.miniapp.business.debug.contextservice.SwitchManager")) {
                    return null;
                }
                return SwitchManager.class;
            default:
                return null;
        }
    }
}
