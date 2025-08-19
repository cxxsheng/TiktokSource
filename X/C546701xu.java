package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01xu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C546701xu {
    public static void LIZ(String str, String str2, JSONObject jSONObject) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page", str2);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                if (jSONObject.get(next) instanceof JSONObject) {
                    LIZ(str, str2, (JSONObject) jSONObject.get(next));
                } else {
                    eventMapBuilderNewBuilder.appendParam(next, jSONObject.get(next));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.mon.pan47", "dosinr", "org/json/JSONException", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.monitor.PandaPageLoadReporter", "com.ss.android.ugc.aweme.profile.panda.monitor.PandaPageLoadReporter", "doSingleReport", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
        }
    }
}
