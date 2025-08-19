package X;

import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import kotlin.Lazy;

/* renamed from: X.0aNk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937010aNk {
    public final boolean LIZ() {
        Lazy lazy = ServiceCache.LIZ;
        if (ServiceCache.LIZIZ(InterfaceC937240aO7.class) == null) {
            return false;
        }
        return ((InterfaceC937240aO7) ServiceCache.LIZIZ(InterfaceC937240aO7.class)).initLive("SCENES_INIT_SERVICE");
    }

    public final boolean LIZIZ() {
        Lazy lazy = ServiceCache.LIZ;
        ServiceCache.LIZJ(ILiveSDKService.class, true);
        return !((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).isLiveValid();
    }
}
