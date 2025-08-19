package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.JvmStatic;

/* renamed from: X.01UB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01UB {
    @JvmStatic
    public static final void LIZ(String str, String str2) {
        String str3;
        if (str == null) {
            return;
        }
        try {
            if (str2.length() == 0) {
                str3 = "DetailPageLogger: ";
            } else {
                str3 = "DetailPageLogger-" + str2 + ": ";
            }
            CrashlyticsWrapper.log(str3, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.det41.ba.ut.det42", "l", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log("DetailPageLogger", "unexcepted exception = " + th);
        }
    }
}
