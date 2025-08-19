package X;

import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.JvmStatic;

/* renamed from: X.03AY, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03AY {
    @JvmStatic
    public final synchronized C812702zi LIZ(C1025120cfr c1025120cfr) {
        if (c1025120cfr != null) {
            if (c1025120cfr.isAdded()) {
                try {
                    return (C812702zi) ViewModelProviders.of(c1025120cfr).get(C812702zi.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.fee82.vie1.fee232", "g", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException("获取 FeedExtremeCaseEventViewModel 失败", e);
                    return null;
                }
            }
        }
        return null;
    }
}
