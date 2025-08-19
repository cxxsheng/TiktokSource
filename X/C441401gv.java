package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01gv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C441401gv {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(long j, String str, String str2, boolean z) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("time", j);
            if (str == null) {
                str = "";
            }
            jSONObject.put(Scene.SCENE_SERVICE, str);
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("success", i);
            jSONObject.put("msg", str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.f.ta.mob.GrouponFeedPartlyRefreshMob", "createParams", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject.put("success", 0);
            jSONObject.put("msg", O.C("params error: ", e.getMessage()));
        }
        C1002310c54.LIZLLL("groupon_feed_partly_refresh_event", jSONObject);
    }
}
