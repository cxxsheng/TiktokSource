package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0844, reason: invalid class name */
/* loaded from: classes45.dex */
public final /* synthetic */ class AnonymousClass0844 implements AnonymousClass0845 {
    public final /* synthetic */ AnonymousClass0846 LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ long LIZJ;
    public final /* synthetic */ JSONObject LIZLLL;

    public /* synthetic */ AnonymousClass0844(C19A7 c19a7, String str, long j, JSONObject jSONObject) {
        this.LIZ = c19a7;
        this.LIZIZ = str;
        this.LIZJ = j;
        this.LIZLLL = jSONObject;
    }

    public final void LIZ(int i, Exception exc, boolean z) throws JSONException {
        AnonymousClass0846 anonymousClass0846 = this.LIZ;
        String str = this.LIZIZ;
        long j = this.LIZJ;
        JSONObject jSONObject = this.LIZLLL;
        if (anonymousClass0846 != null) {
            anonymousClass0846.LIZ(j, str, String.valueOf(i));
        }
        if (exc != null) {
            CrashlyticsWrapper.catchException(exc);
            try {
                jSONObject.put(PushMessageHelper.ERROR_MESSAGE, exc.getMessage());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.tr.adt", "lam82sintraurl3", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        try {
            jSONObject.put("status_code", i);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.tr.adt", "lam82sintraurl3", "org/json/JSONException", ProfileManager.VERSION);
        }
        C1544500qBZ.LIZJ.monitorStatusRate("aweme_third_party_track_url_succeed_rate", z ? 1 : 0, jSONObject);
    }
}
