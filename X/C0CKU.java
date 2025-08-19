package X;

import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0CKU, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CKU {
    public static void LIZ(JSONObject extra) {
        String currentUserIdStr;
        long j;
        String string;
        Intrinsics.checkNotNullParameter(extra, "extra");
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        BaseMonitor.LJIILJJIL(extra, "channel_id", String.valueOf(c0c58LJIIL.getChannelId()));
        BaseMonitor.LJIILJJIL(extra, "rtc_owner_user_id", c0c58LJIIL.LJ);
        IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
        if (iMiddlewareUserCenterUser == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "";
        }
        BaseMonitor.LJIILJJIL(extra, "rtc_current_user_id", currentUserIdStr);
        if (c0c58LJIIL.LJJIZ) {
            j = 1;
        } else {
            j = 0;
        }
        BaseMonitor.LJIILIIL(extra, "is_client_mixstream", j);
        BaseMonitor.LJIILJJIL(extra, "rtc_extra_info", c0c58LJIIL.LJIIJ);
        IMultiRtcInfoBridge iMultiRtcInfoBridge = c0c58LJIIL.LJIILIIL;
        if (iMultiRtcInfoBridge != null) {
            string = iMultiRtcInfoBridge.toString();
        } else {
            string = null;
        }
        BaseMonitor.LJIILJJIL(extra, "rtc_multi_extra_info", string);
        BaseMonitor.LJIILJJIL(extra, "linker_session_id", c0c58LJIIL.LJJ);
        BaseMonitor.LJIILJJIL(extra, "remote_linker_session_id", c0c58LJIIL.LJJI);
        BaseMonitor.LJIIL(extra, "linker_media_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoShowMode());
    }
}
