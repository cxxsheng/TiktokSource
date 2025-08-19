package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.06rX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1781206rX {
    @JvmStatic
    public static final void LIZ(Activity activity, String str) {
        int iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation;
        if (activity != null) {
            iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation = 1;
        }
        if (!OrientationUtils.LJIIJJI(iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation) && ((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class)).canShowPushPermissionGuide().booleanValue() && str != null && C280530AsK.LIZIZ(str)) {
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("int64_features", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("event_author_id", UserIdCompat.Companion.toUserIdCompatibleType(str))));
                jSONObject.put("enter_from", "live_follow");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.liv622", "lfolsu", "org/json/JSONException", ProfileManager.VERSION);
                ALogger.e("LivePushPermissionHelper", e);
            }
            map.put("__need_pass_other_fields__", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            MiddlewareLiveLogger.inst().sendLog("livesdk_after_live_follow", map, new Object[0]);
        }
    }
}
