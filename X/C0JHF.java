package X;

import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.bdp.appbase.service.domains.DomainServiceImpl;
import com.bytedance.bdp.appbase.service.permission.PermissionServiceImpl;
import com.bytedance.bdp.appbase.service.permission.SafeCheckServiceImpl;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceServiceCn;
import com.bytedance.bdp.appbase.service.protocol.domains.DomainService;
import com.bytedance.bdp.appbase.service.protocol.permission.PermissionService;
import com.bytedance.bdp.appbase.service.protocol.permission.SafeCheckService;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import java.util.HashMap;

/* renamed from: X.0JHF, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JHF extends AbsContextServiceFetcher {
    public static final /* synthetic */ int LIZ = 0;

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final HashMap getContextServiceImplClassMap() {
        HashMap map = new HashMap();
        map.put(DomainService.class, DomainServiceImpl.class);
        map.put(PermissionService.class, PermissionServiceImpl.class);
        map.put(SafeCheckService.class, SafeCheckServiceImpl.class);
        map.put(DeviceServiceCn.class, DeviceServiceCn.class);
        map.put(BasicUiService.class, BasicUiService.class);
        return map;
    }

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final Class getContextServiceImplClass(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -1365235709:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.device.DeviceServiceCn")) {
                    return null;
                }
                return DeviceServiceCn.class;
            case -554843624:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.permission.PermissionService")) {
                    return null;
                }
                return PermissionServiceImpl.class;
            case 686168648:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.permission.SafeCheckService")) {
                    return null;
                }
                return SafeCheckServiceImpl.class;
            case 1092140065:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.domains.DomainService")) {
                    return null;
                }
                return DomainServiceImpl.class;
            case 1471304685:
                if (!str.equals("com.bytedance.bdp.appbase.ui.contextservice.BasicUiService")) {
                    return null;
                }
                return BasicUiService.class;
            default:
                return null;
        }
    }
}
