package X;

import com.bytedance.bdp.appbase.address.conetextservice.AddressService;
import com.bytedance.bdp.appbase.adsite.contextservice.AdSiteService;
import com.bytedance.bdp.appbase.approute.contextservice.AppRouterService;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.impl.CpApiServiceImpl;
import com.bytedance.bdp.appbase.launchoption.contextservice.LaunchInfoService;
import com.bytedance.bdp.appbase.route.contextservice.RouterService;
import java.util.HashMap;

/* renamed from: X.0JHG, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JHG extends AbsContextServiceFetcher {
    public static final /* synthetic */ int LIZ = 0;

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final HashMap getContextServiceImplClassMap() {
        HashMap map = new HashMap();
        map.put(AddressService.class, AddressService.class);
        map.put(AdSiteService.class, AdSiteService.class);
        map.put(AppRouterService.class, AppRouterService.class);
        map.put(CpApiService.class, CpApiServiceImpl.class);
        map.put(LaunchInfoService.class, LaunchInfoService.class);
        map.put(RouterService.class, RouterService.class);
        return map;
    }

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final Class getContextServiceImplClass(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -1786627738:
                if (!str.equals("com.bytedance.bdp.appbase.launchoption.contextservice.LaunchInfoService")) {
                    return null;
                }
                return LaunchInfoService.class;
            case -1514887111:
                if (!str.equals("com.bytedance.bdp.appbase.approute.contextservice.AppRouterService")) {
                    return null;
                }
                return AppRouterService.class;
            case -756426373:
                if (!str.equals("com.bytedance.bdp.appbase.adsite.contextservice.AdSiteService")) {
                    return null;
                }
                return AdSiteService.class;
            case -354559965:
                if (!str.equals("com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService")) {
                    return null;
                }
                return CpApiServiceImpl.class;
            case -221358155:
                if (!str.equals("com.bytedance.bdp.appbase.route.contextservice.RouterService")) {
                    return null;
                }
                return RouterService.class;
            case 1310287760:
                if (!str.equals("com.bytedance.bdp.appbase.address.conetextservice.AddressService")) {
                    return null;
                }
                return AddressService.class;
            default:
                return null;
        }
    }
}
