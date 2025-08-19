package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.0dE2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046310dE2 {
    @JvmStatic
    public static void LIZ(int i, String str, long j, String str2, String str3, String str4) {
        try {
            HashMap map = new HashMap();
            map.put("unexpectedType", String.valueOf(i));
            HashMap map2 = new HashMap();
            if (str != null && str.length() != 0) {
                map2.put("MethodName", str);
            }
            if (str2 != null && str2.length() != 0) {
                map2.put("GroupId", str2);
            }
            map2.put("expectedCount", String.valueOf(j));
            if (str3.length() > 0) {
                map2.put("errorType", str3);
            }
            if (str4.length() > 0) {
                map2.put("errorDescription", str4);
            }
            ApmAgent.monitorEvent("aweme_comment_list_unexpected", new JSONObject(map), null, new JSONObject(map2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.sta1.com219", "upune1e", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
