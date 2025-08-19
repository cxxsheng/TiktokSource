package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YFS, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YFS {
    public static final JSONObject LIZ(String searchParams) throws JSONException {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        JSONObject jSONObject = new JSONObject();
        try {
            new LinkedHashMap().put("search_params", searchParams);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("search_params", searchParams);
            jSONObject.put("event_params", jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ut.pro110", "generatePersonalEventJsonMap", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public static final JSONObject LIZIZ(String previousPage) throws JSONException {
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("previous_page", previousPage);
            jSONObject.put("search_jump", 1);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ut.pro110", "generatePersonalSilentParams", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }
}
