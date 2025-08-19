package X;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.ILiveMiscService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Zkv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912940Zkv {
    public static final C912940Zkv LIZ = new C912940Zkv();

    @JvmStatic
    public static final void LIZ() {
        Lazy lazy = ServiceCache.LIZ;
        if (((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService() == null) {
            C1EWF.LIZIZ(4, "LiveServiceHelper", "TTLiveSDK is not initial");
        }
    }

    public static ILiveService LIZIZ() {
        LIZ();
        Lazy lazy = ServiceCache.LIZ;
        return ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService();
    }

    @JvmStatic
    public static final ILiveMiscService LIZJ() {
        LIZ();
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService();
        if (liveService != null) {
            return liveService.liveMiscService();
        }
        return null;
    }

    @JvmStatic
    public static final <T extends IService> T LIZLLL(Class<T> cls) {
        LIZ();
        Lazy lazy = ServiceCache.LIZ;
        return (T) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(cls);
    }
}
