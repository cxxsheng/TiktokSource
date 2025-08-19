package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ResourceMaterial;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FQB, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FQB {
    public static long LIZ(ResourceMaterial rm) {
        Intrinsics.checkNotNullParameter(rm, "rm");
        if (rm.hasCountdown()) {
            long longValue = 300;
            try {
                longValue = SettingsManager.getInstance().getLongValue("feed_pendant_time_limited_task_countdown_duration", 300L);
                return longValue;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.ex.cou27", "gcou7ti", "java/lang/Exception", ProfileManager.VERSION);
                return longValue;
            }
        }
        return 0L;
    }
}
