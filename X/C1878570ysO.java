package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: X.0ysO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878570ysO {
    static {
        new SimpleDateFormat("HH:mm:ss");
        new SimpleDateFormat("HH:mm:ss SSS");
        new SimpleDateFormat("HH:mm:ss.SSS");
    }

    public static String LIZ(String str, Object... objArr) {
        try {
            return String.format(Locale.US, str, objArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.for39", "for", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }
}
