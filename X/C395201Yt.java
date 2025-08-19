package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

@NoCache
@ABKey("push_dislike_bar_show_configuration")
/* renamed from: X.01Yt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C395201Yt {
    public static JSONObject LIZ() {
        try {
            return new JSONObject(ABManager.getInstance().getStringValue(false, "push_dislike_bar_show_configuration", 31744, "{\"no_click_max_show_count\": 5, \"no_click_dismiss_interval_time\": 2592000000}"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.awe58.set1.pus43", "gconjson", "java/lang/Throwable", ProfileManager.VERSION);
            return new JSONObject();
        }
    }
}
