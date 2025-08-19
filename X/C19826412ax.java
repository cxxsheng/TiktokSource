package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12ax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19826412ax {
    @JvmStatic
    public static void LIZ(String msg) {
        ILiveOuterService iLiveOuterService;
        C19826012at c19826012atLJIILIIL;
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_module", "vs");
            jSONObject.put("event_type", "bussiness_api_call");
            jSONObject.put("event_source", "live_platform_client");
            jSONObject.put("msg", msg);
            ServiceManager serviceManager = ServiceManager.get();
            if (serviceManager != null && (iLiveOuterService = (ILiveOuterService) serviceManager.getService(ILiveOuterService.class)) != null && (c19826012atLJIILIIL = iLiveOuterService.LJIILIIL()) != null) {
                c19826012atLJIILIIL.LIZIZ("ttlive_vs_distribution_feed_invalidate_error", null, null, jSONObject);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ut.vsf", "movsfeinv6", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
