package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.SpecialImageStruct;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.03Vn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C896403Vn {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme) {
        SpecialImageStruct specialImageStruct;
        String str;
        JSONObject jSONObjectLIZIZ;
        if (aweme != null && (specialImageStruct = aweme.specialImageInfo) != null && (str = specialImageStruct.extraInfo) != null && (jSONObjectLIZIZ = LIZIZ(str)) != null) {
            return jSONObjectLIZIZ.optBoolean("show_navigator");
        }
        return false;
    }

    public static JSONObject LIZIZ(String str) {
        try {
            if (str.length() > 0) {
                return new JSONObject(str);
            }
            return null;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.ecs107", "tjsonobornu", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere("json_format_error");
            return null;
        }
    }
}
