package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("desktop_guide_data_cache_time")
/* renamed from: X.00jA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C200500jA {
    public static Long LIZ() {
        try {
            long longValue = SettingsManager.getInstance().getLongValue("desktop_guide_data_cache_time", -1L);
            if (longValue >= 0) {
                return Long.valueOf(longValue);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.api.ex.des25", "gdcati", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
