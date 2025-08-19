package X;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02ej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C682602ej {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("playermanager_background_check_new", 0);

    public static boolean LIZ(String str) throws JSONException {
        int i = LIZ;
        if (i == 1) {
            if (TextUtils.equals("resumePlay", str)) {
                CrashlyticsWrapper.log(4, "PlayerManagerLegacyHelper", Log.getStackTraceString(new Throwable("resumePlay")));
            }
        } else if (i != 1) {
            return false;
        }
        if (AppMonitor.INSTANCE.isAppBackground()) {
            String stackTraceString = Log.getStackTraceString(new Throwable("PlayVideoInAppBackground"));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("errorMsg", stackTraceString);
                ApmAgent.monitorEvent("play_video_in_app_background", null, null, jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.leg.pla141", "moplinappba", "java/lang/Exception", ProfileManager.VERSION);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Try play video when app is in background, trace is ");
            sb.append(stackTraceString);
            CrashlyticsWrapper.log(4, "PlayerManagerLegacyHelper", StringBuilderCache.release(sb));
            return true;
        }
        return false;
    }
}
