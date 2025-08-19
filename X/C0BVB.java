package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;

/* renamed from: X.0BVB, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BVB {
    public static boolean LIZ() {
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null && interfaceC314510CEkDynamicService.n5("adventure")) {
            return true;
        }
        return false;
    }
}
