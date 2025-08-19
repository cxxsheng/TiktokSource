package X;

import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cMu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013370cMu {
    public static void LIZ(final String str, final String str2, final String str3, final JSONObject jSONObject) {
        final String strLIZIZ = Feed0VVManagerUtils.LIZIZ();
        final String strLIZJ = Feed0VVManagerUtils.LIZJ();
        Task.call(new Callable() { // from class: X.0cMD
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                JSONObject jSONObject2;
                JSONObject jSONObject3 = jSONObject;
                String str4 = strLIZIZ;
                String str5 = strLIZJ;
                String str6 = str;
                String str7 = str2;
                String str8 = str3;
                if (jSONObject3 != null) {
                    jSONObject2 = jSONObject3;
                } else {
                    try {
                        jSONObject2 = new JSONObject();
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.fee321.fee322", "lamplfai12", "org/json/JSONException", ProfileManager.VERSION);
                        return null;
                    }
                }
                jSONObject2.put("top_activity", str4);
                jSONObject2.put("feed_tab", str5);
                jSONObject2.put("err_code", str6);
                jSONObject2.put("err_msg", str7);
                MobClick mobClickObtain = MobClick.obtain();
                mobClickObtain.setEventName("video_play_failed");
                mobClickObtain.setValue(str8);
                mobClickObtain.setJsonObject(jSONObject3);
                MobClickHelper.onEvent(mobClickObtain);
                return null;
            }
        }, MobClickHelper.getExecutorService());
    }
}
