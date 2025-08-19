package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08HO, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08HO {
    public final void LIZ(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, map, "com.ss.android.ugc.aweme.update.AwemeOuterTestLogger", "com.ss.android.ugc.aweme.update.AwemeOuterTestLogger", "sendAppLog", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    public final void LIZIZ(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        try {
            CrashlyticsWrapper.log(4, "OuterTestHelper", "eventname(" + eventName + ")，map(" + map + ')');
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.upd.awe128", "sendel", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
