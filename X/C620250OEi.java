package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0OEi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C620250OEi {
    public static String LIZIZ(String str) {
        if (str == null) {
            return "";
        }
        return str;
    }

    public static final boolean LIZ(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public static final JSONObject LIZJ(String str) {
        try {
            if (LIZ(str)) {
                return new JSONObject(str);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pla14.mai.exp28", "tjsonobornu", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere("json_format_error");
            return null;
        }
    }
}
