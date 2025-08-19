package X;

import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.request.contextservice.CpDownloadService;
import com.bytedance.bdp.appbase.request.contextservice.CpUploadService;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import java.util.HashMap;

/* renamed from: X.0JHJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JHJ extends AbsContextServiceFetcher {
    public static final /* synthetic */ int LIZ = 0;

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final HashMap getContextServiceImplClassMap() {
        HashMap map = new HashMap();
        map.put(ExitReasonService.class, ExitReasonService.class);
        map.put(CpDownloadService.class, CpDownloadService.class);
        map.put(CpUploadService.class, CpUploadService.class);
        map.put(HostInfoService.class, HostInfoService.class);
        return map;
    }

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final Class getContextServiceImplClass(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -1270560433:
                if (!str.equals("com.bytedance.bdp.appbase.exit.ExitReasonService")) {
                    return null;
                }
                return ExitReasonService.class;
            case 441797706:
                if (!str.equals("com.bytedance.bdp.appbase.request.contextservice.CpUploadService")) {
                    return null;
                }
                return CpUploadService.class;
            case 1294966371:
                if (!str.equals("com.bytedance.bdp.appbase.request.contextservice.CpDownloadService")) {
                    return null;
                }
                return CpDownloadService.class;
            case 2011537066:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.host.HostInfoService")) {
                    return null;
                }
                return HostInfoService.class;
            default:
                return null;
        }
    }
}
