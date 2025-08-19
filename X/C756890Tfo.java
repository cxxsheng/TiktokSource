package X;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.google.common.base.Preconditions;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.port.in.IAVInitialIzerConfigProviderService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0Tfo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756890Tfo {
    public static InterfaceC697670RIc LIZ;

    public static final InterfaceC697670RIc LIZ() {
        InterfaceC697670RIc iStickPointService;
        if (LIZ == null) {
            synchronized (InterfaceC697670RIc.class) {
                if (LIZ == null) {
                    ServiceManager serviceManager = ServiceManager.get();
                    Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                    IAVInitialIzerConfigProviderService iAVInitialIzerConfigProviderService = (IAVInitialIzerConfigProviderService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IAVInitialIzerConfigProviderService.class));
                    if (iAVInitialIzerConfigProviderService != null) {
                        iStickPointService = iAVInitialIzerConfigProviderService.getIStickPointService();
                    } else {
                        iStickPointService = null;
                    }
                    LIZ = iStickPointService;
                }
            }
        }
        Preconditions.checkNotNull(LIZ, "call initStickPointService first", new Object[0]);
        InterfaceC697670RIc interfaceC697670RIc = LIZ;
        Intrinsics.checkNotNull(interfaceC697670RIc);
        return interfaceC697670RIc;
    }
}
