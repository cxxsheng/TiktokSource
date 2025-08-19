package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0BBj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C288240BBj extends AbstractC212611182c {
    public static C288240BBj LIZ;

    public static synchronized C288240BBj LJIIZILJ() {
        if (LIZ == null) {
            LIZ = new C288240BBj();
        }
        return LIZ;
    }

    @Override // X.AbstractC212611182c
    public final JSONObject LJIIIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("user_id", LiveFeedContext.hostService().user().getCurUserId());
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.f.log.fee117", "gcomp", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }
}
