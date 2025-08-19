package X;

import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;

/* renamed from: X.0ZvU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C919490ZvU {
    public static C919510ZvW LIZ() {
        C919510ZvW c919510ZvW;
        Boolean bool;
        IMiddlewareLiveService liveService = TTLiveServiceMiddleware.getLiveService();
        if (liveService != null && (bool = (Boolean) liveService.getLiveSettingValue("livesdk_multi_tab_container_config_all", Boolean.TRUE)) != null && !bool.booleanValue()) {
            return C919510ZvW.LJI;
        }
        IMiddlewareLiveService liveService2 = TTLiveServiceMiddleware.getLiveService();
        if (liveService2 == null || (c919510ZvW = (C919510ZvW) liveService2.getLiveSettingValue("livesdk_multi_tab_container_config", C919510ZvW.LJFF)) == null) {
            return C919510ZvW.LJFF;
        }
        return c919510ZvW;
    }
}
