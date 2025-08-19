package X;

import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.bdp.appbase.service.protocol.ad.AdApiService;
import com.tt.miniapp.ad.MiniAppAdManagerService;
import com.tt.miniapp.ad.context.AdContextService;
import com.tt.miniapp.component.nativeview.AdContainerService;
import com.tt.miniapphost.ad.AdContainerServiceImpl;
import com.tt.miniapphost.ad.api.AdApiServiceImpl;
import com.tt.miniapphost.ad.banner.pangle.MiniAppPangleService;
import com.tt.miniapphost.ad.ctrl.contextservice.AdContextServiceImpl;
import com.tt.miniapphost.ad.flow.host.FlowAdService;
import com.tt.miniapphost.ad.manager.impl.MiniAppAdManagerServiceImpl;
import java.util.HashMap;

/* renamed from: X.0JJZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JJZ extends AbsContextServiceFetcher {
    public static final /* synthetic */ int LIZ = 0;

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final HashMap getContextServiceImplClassMap() {
        HashMap map = new HashMap();
        map.put(MiniAppPangleService.class, MiniAppPangleService.class);
        map.put(FlowAdService.class, FlowAdService.class);
        map.put(AdContextService.class, AdContextServiceImpl.class);
        map.put(MiniAppAdManagerService.class, MiniAppAdManagerServiceImpl.class);
        map.put(AdApiService.class, AdApiServiceImpl.class);
        map.put(AdContainerService.class, AdContainerServiceImpl.class);
        return map;
    }

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final Class getContextServiceImplClass(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -407644944:
                if (!str.equals("com.tt.miniapphost.ad.flow.host.FlowAdService")) {
                    return null;
                }
                return FlowAdService.class;
            case -297011848:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.ad.AdApiService")) {
                    return null;
                }
                return AdApiServiceImpl.class;
            case 549401055:
                if (!str.equals("com.tt.miniapphost.ad.banner.pangle.MiniAppPangleService")) {
                    return null;
                }
                return MiniAppPangleService.class;
            case 1486378063:
                if (!str.equals("com.tt.miniapp.ad.MiniAppAdManagerService")) {
                    return null;
                }
                return MiniAppAdManagerServiceImpl.class;
            case 1557452467:
                if (!str.equals("com.tt.miniapp.component.nativeview.AdContainerService")) {
                    return null;
                }
                return AdContainerServiceImpl.class;
            case 1963905550:
                if (!str.equals("com.tt.miniapp.ad.context.AdContextService")) {
                    return null;
                }
                return AdContextServiceImpl.class;
            default:
                return null;
        }
    }
}
