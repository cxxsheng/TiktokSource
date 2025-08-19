package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0B4p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C286480B4p {
    public static JSONObject LIZ(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.deb1.jso41", "trasj", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
