package X;

import android.graphics.Rect;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uFq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1700910uFq {
    public static final C1700910uFq LIZ = new C1700910uFq();
    public static final Rect LIZIZ = new Rect();

    public static void LIZ(Function0 logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        LIZIZ(6, logger);
    }

    public static void LIZIZ(int i, Function0 function0) {
        String str;
        if (C701902hq.LIZ()) {
            try {
                str = (String) function0.invoke();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ex.bla10", "l", "java/lang/Throwable", ProfileManager.VERSION);
                str = "error:" + th;
            }
            CrashlyticsWrapper.log(i, "BlackScreenIssueLogger", str);
        }
    }
}
