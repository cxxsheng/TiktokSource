package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0842, reason: invalid class name */
/* loaded from: classes45.dex */
public final /* synthetic */ class AnonymousClass0842 implements AnonymousClass0843 {
    public final /* synthetic */ JSONObject LIZ;

    public /* synthetic */ AnonymousClass0842(String str, long j, JSONObject jSONObject) {
        this.LIZ = jSONObject;
    }

    public final void LIZ(int i, Exception exc, boolean z) throws JSONException {
        JSONObject jSONObject = this.LIZ;
        if (exc != null) {
            CrashlyticsWrapper.catchException(exc);
            try {
                jSONObject.put(PushMessageHelper.ERROR_MESSAGE, exc.getMessage());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.adt", "lam82sintraurl3", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        try {
            jSONObject.put("status_code", i);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.log.adt", "lam82sintraurl3", "org/json/JSONException", ProfileManager.VERSION);
        }
        TerminalMonitor.monitorStatusRate("aweme_third_party_track_url_succeed_rate", z ? 1 : 0, jSONObject);
    }
}
