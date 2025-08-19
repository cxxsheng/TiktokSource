package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("aweme_analytics_expired_time")
/* renamed from: X.02EA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02EA {
    public static final /* synthetic */ int LIZ = 0;

    public static final int LIZIZ() {
        int intValue = 30;
        try {
            intValue = SettingsManager.getInstance().getIntValue("aweme_analytics_expired_time", 30);
            return intValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.sha120", "gviana4exp1day1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "ShareVideoAnalyticsExpiredSettings", "videoAnalyticsExpiredDays -> error. " + e.getStackTrace());
            return intValue;
        }
    }

    public static boolean LIZ(Aweme aweme) {
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
        if (serverTime <= 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = serverTime * 1000;
        }
        if ((jCurrentTimeMillis - (aweme.getCreateTime() * 1000)) / 86400000 <= LIZIZ()) {
            return true;
        }
        return false;
    }
}
