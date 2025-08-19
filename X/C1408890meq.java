package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.android.livehostapi.business.depend.livead.IMiddlewareLiveMiniAppService;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0meq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1408890meq {
    @JvmStatic
    public static final boolean LIZ() {
        boolean miniAppActivityState;
        Integer numLIZ = LivePluginProperties.COMMERCE_GOODS_PAGE_STATUS.LIZ();
        IMiddlewareLiveMiniAppService iMiddlewareLiveMiniAppService = (IMiddlewareLiveMiniAppService) ServiceManager.getService(ILiveMiniAppService.class);
        if (iMiddlewareLiveMiniAppService != null) {
            miniAppActivityState = iMiddlewareLiveMiniAppService.getMiniAppActivityState();
        } else {
            miniAppActivityState = false;
        }
        if ((numLIZ != null && (numLIZ.intValue() == 1 || numLIZ.intValue() == 2)) || miniAppActivityState) {
            return false;
        }
        return true;
    }
}
