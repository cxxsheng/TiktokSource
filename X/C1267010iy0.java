package X;

import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.bugreport.BugReportCrashUtil;
import com.ss.android.ugc.aweme.bugreport.BugReportRuntimeIssue;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0iy0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267010iy0 {
    public static final void LIZ() {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("should use FeedRequestParams");
        try {
            String stackTraceString = Log.getStackTraceString(new BugReportRuntimeIssue("NOT A CRASH !!!", illegalArgumentException));
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            BugReportCrashUtil.LIZ(stackTraceString);
            String stackTraceString2 = Log.getStackTraceString(illegalArgumentException);
            Intrinsics.checkNotNullExpressionValue(stackTraceString2, "getStackTraceString(...)");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error_stack", stackTraceString2);
            jSONObject.put("errorType", "recommend_use_old_error");
            TerminalMonitor.monitorCommonLog("aweme_error_find_bug", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre.rec146", "lollog3", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
        CrashlyticsWrapper.catchException(illegalArgumentException);
    }
}
