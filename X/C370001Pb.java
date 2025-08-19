package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.bug.EventbusLoggerSetting;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Pb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C370001Pb {
    @JvmStatic
    public static final void LIZ(Function0 logger) {
        String str;
        Intrinsics.checkNotNullParameter(logger, "logger");
        if (((Boolean) EventbusLoggerSetting.LIZ.getValue()).booleanValue()) {
            try {
                str = (String) logger.invoke();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.bug2.eve25", "l", "java/lang/Throwable", ProfileManager.VERSION);
                str = "error:" + th;
            }
            CrashlyticsWrapper.log(4, "EventbusIssueLogger", str);
        }
    }
}
