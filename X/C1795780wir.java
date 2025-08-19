package X;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.closefriends.impls.MomentInternalApiImpl;
import com.ss.android.ugc.aweme.closefriends.runtime.service.IMomentInternalApiProviderService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0wir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1795780wir {
    public static volatile InterfaceC1771920w6N LIZ;

    public static InterfaceC1771920w6N LIZ() {
        MomentInternalApiImpl momentInternalApiImplLIZ;
        if (LIZ == null) {
            synchronized (InterfaceC1771920w6N.class) {
                if (LIZ == null) {
                    ServiceManager serviceManager = ServiceManager.get();
                    Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                    IMomentInternalApiProviderService iMomentInternalApiProviderService = (IMomentInternalApiProviderService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IMomentInternalApiProviderService.class));
                    if (iMomentInternalApiProviderService != null) {
                        momentInternalApiImplLIZ = iMomentInternalApiProviderService.LIZ();
                    } else {
                        momentInternalApiImplLIZ = null;
                    }
                    LIZ = momentInternalApiImplLIZ;
                }
            }
        }
        InterfaceC1771920w6N interfaceC1771920w6N = LIZ;
        if (interfaceC1771920w6N != null) {
            return interfaceC1771920w6N;
        }
        "MomentCameraClient::getApi called before init".toString();
        throw new IllegalArgumentException("MomentCameraClient::getApi called before init");
    }
}
