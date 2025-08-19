package X;

import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0cjW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027390cjW {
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

    public static final JSONObject LJ(String str) {
        try {
            if (LIZ(str)) {
                return new JSONObject(str);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ext5.StringExtensionsKt", "tjsonobornu", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere("json_format_error");
            return null;
        }
    }

    public static final JSONObject LIZLLL(String str) {
        try {
            if (LIZ(str)) {
                return new JSONObject(str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ext5.StringExtensionsKt", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere("json_format_error");
        }
        return new JSONObject();
    }

    public static final int LIZJ(String str, int i) {
        if (str != null) {
            return Integer.parseInt(str);
        }
        return i;
    }

    public static final long LJFF(long j, String str) {
        if (str != null) {
            return Long.parseLong(str);
        }
        return j;
    }
}
