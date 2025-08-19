package X;

import android.view.View;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0De3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348120De3 {
    public static String LIZJ(String str) {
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.ut.StringExtensionsKt", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e, "json_format_error");
            return null;
        }
    }

    public static final JSONObject LJFF(String str) {
        try {
            if (LIZ(str)) {
                return new JSONObject(str);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.ut.StringExtensionsKt", "tjsonobornu", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e, "json_format_error");
            return null;
        }
    }

    public static final long LIZIZ(long j, Long l) {
        if (l != null) {
            return l.longValue();
        }
        return j;
    }

    public static final void LIZLLL(View view, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }
}
